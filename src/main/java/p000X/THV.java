package p000X;

import android.hardware.biometrics.BiometricPrompt;

/* loaded from: classes11.dex */
public abstract class THV {
    public static void A00(BiometricPrompt.Builder builder, boolean z) {
        builder.setConfirmationRequired(z);
    }

    public static void A01(BiometricPrompt.Builder builder, boolean z) {
        builder.setDeviceCredentialAllowed(z);
    }
}
