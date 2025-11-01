package p000X;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;

/* renamed from: X.4TB, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TB {
    public static FingerprintManager A00(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }
}
