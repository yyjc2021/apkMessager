package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;

/* renamed from: X.8FL, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8FL {
    public static int A00;

    public static final int A00(Context context) {
        C24750yX.A0G(context, 0);
        int i = A00;
        if (i == 0) {
            i = -1;
            if (BuildConstants.A03()) {
                try {
                    int i2 = context.getPackageManager().getPackageInfo("com.google.ar.core", 128).versionCode;
                    A00 = i2;
                    return i2;
                } catch (Throwable th) {
                    AbstractC19000nL.A04("ARCoreUtil", "Failed to get ARCore package info", th);
                    A00 = -1;
                    return -1;
                }
            }
            A00 = -1;
        }
        return i;
    }
}
