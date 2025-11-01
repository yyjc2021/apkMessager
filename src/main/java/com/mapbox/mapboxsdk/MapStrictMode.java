package com.mapbox.mapboxsdk;

/* loaded from: classes10.dex */
public class MapStrictMode {
    public static volatile boolean strictModeEnabled;

    public static synchronized void setStrictModeEnabled(boolean z) {
        strictModeEnabled = z;
    }

    public static void strictModeViolation(Throwable th) {
        if (strictModeEnabled) {
            throw new MapStrictModeException(String.format("%s", th));
        }
    }

    public static void strictModeViolation(String str, Throwable th) {
        if (!strictModeEnabled) {
        } else {
            throw new MapStrictModeException(String.format("%s - %s", str, th));
        }
    }

    public static void strictModeViolation(String str) {
        if (!strictModeEnabled) {
        } else {
            throw new MapStrictModeException(str);
        }
    }
}
