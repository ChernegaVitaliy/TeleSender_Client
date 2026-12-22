package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.PowerManager;

public final class WakeLockManager {

    private static final String PREFS_NAME = "power_management";
    private static final String KEY_ENABLED = "keep_cpu_awake";
    private static final String WAKE_LOCK_TAG = "Telegram:GlobalWakeLock";

    private static PowerManager.WakeLock wakeLock;
    private static SharedPreferences preferences;

    private WakeLockManager() {
    }

    public static void initialize(Context context) {
        Context appContext = context.getApplicationContext();

        preferences = appContext.getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
        );

        PowerManager powerManager =
                (PowerManager) appContext.getSystemService(Context.POWER_SERVICE);

        if (powerManager == null) {
            return;
        }

        wakeLock = powerManager.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                WAKE_LOCK_TAG
        );

        wakeLock.setReferenceCounted(false);

        if (isEnabled()) {
            acquire();
        }
    }

    public static boolean isEnabled() {
        return preferences != null
                && preferences.getBoolean(KEY_ENABLED, false);
    }

    public static void setEnabled(boolean enabled) {
        if (preferences == null) {
            return;
        }

        preferences.edit()
                .putBoolean(KEY_ENABLED, enabled)
                .apply();

        if (enabled) {
            acquire();
        } else {
            release();
        }
    }

    private static void acquire() {
        if (wakeLock == null) {
            return;
        }

        try {
            if (!wakeLock.isHeld()) {
                wakeLock.acquire();
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private static void release() {
        if (wakeLock == null) {
            return;
        }

        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }
}
