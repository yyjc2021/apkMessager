package com.mapbox.mapboxsdk.http;

import com.mapbox.mapboxsdk.log.Logger;

/* loaded from: classes10.dex */
public class HttpLogger {
    public static final String TAG = "Mbgl-HttpRequest";
    public static boolean logEnabled = true;
    public static boolean logRequestUrl;

    public static void log(int i, String str) {
        if (logEnabled) {
            Logger.log(i, TAG, str);
        }
    }

    public static void logFailure(int i, String str, String str2) {
        int i2;
        String str3;
        if (i == 1) {
            i2 = 3;
            str3 = "temporary";
        } else {
            i2 = 5;
            if (i == 0) {
                i2 = 4;
                str3 = "connection";
            } else {
                str3 = "permanent";
            }
        }
        if (!logRequestUrl) {
            str2 = "";
        }
        log(i2, String.format("Request failed due to a %s error: %s %s", str3, str, str2));
    }
}
