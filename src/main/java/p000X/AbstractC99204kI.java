package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.orca.R;

/* renamed from: X.4kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC99204kI {
    public static Boolean A00;

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean A00(Object obj) {
        boolean z;
        Context context = (Context) obj;
        boolean z2 = false;
        Boolean bool = false;
        if (Build.VERSION.SDK_INT >= 29) {
            Boolean boolValueOf = A00;
            if (boolValueOf == null) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager != null && packageManager.hasSystemFeature("com.microsoft.device.display.displaymask")) {
                        z2 = true;
                    }
                    boolValueOf = Boolean.valueOf(z2);
                    A00 = boolValueOf;
                    bool = boolValueOf;
                } catch (Throwable unused) {
                }
            } else {
                bool = boolValueOf;
            }
        }
        if (!bool.booleanValue()) {
            z = context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
        }
        return Boolean.valueOf(z);
    }
}
