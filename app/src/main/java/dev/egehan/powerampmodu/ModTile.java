package dev.egehan.powerampmodu;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;
import android.widget.Toast;

import java.lang.reflect.Method;

import rikka.shizuku.Shizuku;

public class ModTile extends TileService {
    static final String POWERAMP = "com.maxmpz.audioplayer";
    static final String[] GOOGLE = {"com.google.android.gms", "com.google.android.gsf", "com.android.vending"};
    // Apps that must survive the force-stop sweep: the player, Shizuku and this app.
    static final String KEEP = "|" + POWERAMP + "|moe.shizuku.privileged.api|dev.egehan.powerampmodu|";

    // Screen-off wake gestures keep the touch panel and sensors powered.
    static final String[] GESTURES = {"secure double_tap_to_wake", "secure wake_gesture_enabled",
            "global ambient_tilt_to_wake", "global ambient_touch_to_wake"};

    static final String TAG = "PowerampModu";

    private final Handler main = new Handler(Looper.getMainLooper());

    @Override
    public void onStartListening() {
        refresh();
    }

    @Override
    public void onClick() {
        if (!Shizuku.pingBinder()) {
            toast("Shizuku çalışmıyor, önce onu başlat");
            return;
        }
        if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            Shizuku.requestPermission(1);
            toast("Shizuku iznini ver, sonra tekrar bas");
            return;
        }
        boolean turnOn = !isOn();
        Log.d(TAG, "click turnOn=" + turnOn);
        getQsTile().setState(Tile.STATE_UNAVAILABLE);
        getQsTile().updateTile();
        new Thread(() -> {
            String err = turnOn ? enable() : disable();
            Log.d(TAG, "done turnOn=" + turnOn + " err=" + err);
            main.post(() -> {
                refresh();
                if (err != null) toast(err);
                else if (turnOn) {
                    Intent i = getPackageManager().getLaunchIntentForPackage(POWERAMP);
                    if (i != null) {
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivityAndCollapse(i);
                    }
                }
            });
        }).start();
    }

    private String enable() {
        StringBuilder sb = new StringBuilder();
        for (String p : GOOGLE) sb.append("pm disable-user --user 0 ").append(p).append(" ; ");
        for (String g : GESTURES) sb.append("settings put ").append(g).append(" 0 ; ");
        // FiiO ships with Doze off; turn it on but keep the player exempt so playback never stops.
        sb.append("dumpsys deviceidle whitelist +").append(POWERAMP).append(" ; dumpsys deviceidle enable all ; ");
        sb.append("svc wifi disable ; am force-stop com.fiio.music ; ");
        sb.append("for p in $(pm list packages -3 | cut -d: -f2); do case '").append(KEEP)
          .append("' in *\"|$p|\"*) ;; *) am force-stop $p ;; esac; done");
        return sh(sb.toString());
    }

    private String disable() {
        StringBuilder sb = new StringBuilder();
        for (String p : GOOGLE) sb.append("pm enable ").append(p).append(" ; ");
        // shortcut: gestures go back to 1 (JM21 default), not to whatever they were before; store old values if that matters.
        for (String g : GESTURES) sb.append("settings put ").append(g).append(" 1 ; ");
        sb.append("dumpsys deviceidle disable all ; svc wifi enable");
        return sh(sb.toString());
    }

    /** On = Google Play services disabled; no state of our own to drift out of sync. */
    private boolean isOn() {
        try {
            boolean on = !getPackageManager().getApplicationInfo(GOOGLE[0], PackageManager.MATCH_DISABLED_COMPONENTS).enabled;
            Log.d(TAG, "isOn=" + on);
            return on;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "isOn: " + e);
            return false;
        }
    }

    private void refresh() {
        Tile t = getQsTile();
        if (t == null) return;
        t.setState(isOn() ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        t.updateTile();
    }

    private void toast(String s) {
        Toast.makeText(this, s, Toast.LENGTH_LONG).show();
    }

    // shortcut: Shizuku.newProcess is private since API 13.1; reflection works on 13.x, switch to a UserService if it breaks.
    private static String sh(String cmd) {
        try {
            Method m = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            m.setAccessible(true);
            Process p = (Process) m.invoke(null, new String[]{"sh", "-c", cmd}, null, null);
            int code = p.waitFor();
            return code == 0 ? null : "Komut hata verdi (" + code + ")";
        } catch (Exception e) {
            return "Hata: " + e;
        }
    }
}
