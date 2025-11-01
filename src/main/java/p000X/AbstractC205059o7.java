package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* renamed from: X.9o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC205059o7 {
    public static Boolean A00;
    public static boolean A01;

    public static boolean A00(Context context, boolean z) {
        if ((z || A01) && Boolean.TRUE.equals(A00)) {
            throw AnonymousClass001.A0T("it looks you are in a test that needs camera 1 but camera 2 was already initialized.");
        }
        boolean z2 = false;
        if (z) {
            A01 = true;
            A00 = false;
        }
        Boolean boolValueOf = A00;
        if (boolValueOf == null) {
            if (Build.VERSION.SDK_INT > 29) {
                boolValueOf = true;
            } else {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && packageManager.hasSystemFeature("android.hardware.camera.level.full")) {
                    z2 = true;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            A00 = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
