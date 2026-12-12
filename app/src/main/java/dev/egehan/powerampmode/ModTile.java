package dev.egehan.powerampmode;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

import rikka.shizuku.Shizuku;

public class ModTile extends TileService {
    static final String POWERAMP = "com.maxmpz.audioplayer";
    static final String SHIZUKU = "moe.shizuku.privileged.api";
    static final String[] GOOGLE = {"com.google.android.gms", "com.google.android.gsf", "com.android.vending"};
    // Apps that must survive the force-stop sweep: the player, Shizuku and this app.
    static final String KEEP = "|" + POWERAMP + "|" + SHIZUKU + "|dev.egehan.powerampmode|";

    // Screen-off wake gestures keep the touch panel and sensors powered.
    static final String[] GESTURES = {"secure double_tap_to_wake", "secure wake_gesture_enabled",
            "global ambient_tilt_to_wake", "global ambient_touch_to_wake"};

    // What a reboot undoes: the JM21 firmware re-enables Google services and Doze starts off again.
    static final String REAPPLY;
    static {
        StringBuilder sb = new StringBuilder();
        for (String p : GOOGLE) sb.append("pm disable-user --user 0 ").append(p).append(" ; ");
        REAPPLY = sb.append("dumpsys deviceidle enable all").toString();
    }

    static final String TAG = "PowerampMode";

    /** Last command error, shown under the tile label. */
    private String error;

    private final Handler main = new Handler(Looper.getMainLooper());

    @Override
    public void onStartListening() {
        refresh();
        reapplyAfterReboot();
    }

    /** Redoes what a reboot undid, once per boot while the mode is on, as soon as Shizuku is up. */
    private void reapplyAfterReboot() {
        int boot = boot();
        if (prefs().getInt("boot", -1) == boot || !isOn() || !Shizuku.pingBinder()
                || Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) return;
        new Thread(() -> {
            String err = sh(REAPPLY, null);
            Log.d(TAG, "reapply boot=" + boot + " err=" + err);
            if (err == null) prefs().edit().putInt("boot", boot).apply();
        }).start();
    }

    private int boot() {
        return Settings.Global.getInt(getContentResolver(), Settings.Global.BOOT_COUNT, 0);
    }

    private SharedPreferences prefs() {
        return getSharedPreferences("state", MODE_PRIVATE);
    }

    @Override
    public void onClick() {
        // Toasts are hidden (no notification permission) and dialogs open behind the panel,
        // so collapse it by opening the Shizuku app, which shows whether Shizuku is running.
        boolean running = Shizuku.pingBinder();
        if (!running || Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            Intent shizuku = getPackageManager().getLaunchIntentForPackage(SHIZUKU);
            if (shizuku != null) {
                shizuku.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivityAndCollapse(shizuku);
            }
            // shortcut: fixed delay so the permission dialog lands on top of the Shizuku app; use an own activity if it ever loses the race.
            if (running) main.postDelayed(() -> Shizuku.requestPermission(1), 1000);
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
                error = err;
                refresh();
                if (err == null && turnOn) {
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
        for (String g : GESTURES) sb.append("settings get ").append(g).append(" ; ");
        StringBuilder old = new StringBuilder();
        String err = sh(sb.toString(), old);
        if (err != null) return err;
        prefs().edit().putBoolean("on", true).putString("gestures", old.toString()).putInt("boot", boot()).apply();

        sb.setLength(0);
        for (String g : GESTURES) sb.append("settings put ").append(g).append(" 0 ; ");
        // FiiO ships with Doze off; turn it on but keep the player exempt so playback never stops.
        sb.append("dumpsys deviceidle whitelist +").append(POWERAMP).append(" ; ").append(REAPPLY).append(" ; ");
        sb.append("svc wifi disable ; am force-stop com.fiio.music ; ");
        sb.append("for p in $(pm list packages -3 | cut -d: -f2); do case '").append(KEEP)
          .append("' in *\"|$p|\"*) ;; *) am force-stop $p ;; esac; done");
        return sh(sb.toString(), null);
    }

    private String disable() {
        prefs().edit().putBoolean("on", false).apply();
        StringBuilder sb = new StringBuilder();
        for (String p : GOOGLE) sb.append("pm enable ").append(p).append(" ; ");
        String[] old = prefs().getString("gestures", "").split("\n");
        for (int i = 0; i < GESTURES.length; i++) {
            String v = i < old.length ? old[i].trim() : "";
            // "null" = the key was never set, so delete it again; anything unexpected falls back to 1 (JM21 default).
            if (v.equals("null")) sb.append("settings delete ").append(GESTURES[i]).append(" ; ");
            else sb.append("settings put ").append(GESTURES[i]).append(v.matches("-?\\d+") ? " " + v : " 1").append(" ; ");
        }
        sb.append("dumpsys deviceidle disable all ; svc wifi enable");
        return sh(sb.toString(), null);
    }

    /** Own flag, since the firmware re-enables Google on boot; 1.0.0 had none, so fall back to Google's state. */
    private boolean isOn() {
        SharedPreferences prefs = prefs();
        if (prefs.contains("on")) return prefs.getBoolean("on", false);
        try {
            return !getPackageManager().getApplicationInfo(GOOGLE[0], PackageManager.MATCH_DISABLED_COMPONENTS).enabled;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "isOn: " + e);
            return false;
        }
    }

    private void refresh() {
        Tile t = getQsTile();
        if (t == null) return;
        t.setState(isOn() ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        t.setSubtitle(error);
        t.updateTile();
    }

    // shortcut: Shizuku.newProcess is private since API 13.1; reflection works on 13.x, switch to a UserService if it breaks.
    /** Runs cmd as the shell user; appends stdout to out if given. Returns an error or null. */
    private String sh(String cmd, StringBuilder out) {
        try {
            Method m = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            m.setAccessible(true);
            Process p = (Process) m.invoke(null, new String[]{"sh", "-c", cmd}, null, null);
            try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                for (String line; (line = r.readLine()) != null; ) if (out != null) out.append(line).append('\n');
            }
            int code = p.waitFor();
            return code == 0 ? null : getString(R.string.command_failed, code);
        } catch (Exception e) {
            return e.toString();
        }
    }
}
