package p000X;

import android.hardware.biometrics.BiometricManager;

/* renamed from: X.4T8, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4T8 {
    public static int A00(BiometricManager biometricManager, int i) {
        return biometricManager.canAuthenticate(i);
    }
}
