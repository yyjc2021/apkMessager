package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: X.2Jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50312Jl {
    public static String A00 = "Unknown";
    public static int A01;
    public static volatile boolean A02;

    public static final void A00(Context context) {
        if (A02) {
            return;
        }
        synchronized (C50312Jl.class) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    A01 = packageInfo.versionCode;
                    String str = packageInfo.versionName;
                    if (str == null) {
                        str = "";
                    }
                    A00 = str;
                    A02 = true;
                } else {
                    C18960nH.A0P("ApplicationManifestHelper", "Package info for %s is null", context.getPackageName());
                }
            } catch (PackageManager.NameNotFoundException e) {
                C18960nH.A0K("ApplicationManifestHelper", "Failed to get package info for %s", e, context.getPackageName());
            }
        }
    }
}
