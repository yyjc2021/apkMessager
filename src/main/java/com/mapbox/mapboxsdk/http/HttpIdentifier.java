package com.mapbox.mapboxsdk.http;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.mapbox.mapboxsdk.MapStrictMode;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public class HttpIdentifier {
    public static String getIdentifier(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return String.format("%s/%s (%s)", context.getPackageName(), packageInfo.versionName, Integer.valueOf(packageInfo.versionCode));
        } catch (Exception e) {
            MapStrictMode.strictModeViolation(e);
            return "";
        }
    }

    public static String getIdentifier() {
        return getIdentifier(AbstractC50865Og0.A0M());
    }
}
