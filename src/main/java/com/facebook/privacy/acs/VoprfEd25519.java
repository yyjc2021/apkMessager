package com.facebook.privacy.acs;

import p000X.C20050pB;
import p000X.UAY;

/* loaded from: classes3.dex */
public class VoprfEd25519 implements UAY {
    static {
        C20050pB.loadLibrary("voprf-ed25519");
        if (sodiumInit() == -1) {
            System.err.println("sodiumInit() failed.");
        }
    }

    public static native int sodiumInit();

    @Override // p000X.UAY
    public native int blind(byte[] bArr, byte[] bArr2, byte[] bArr3);

    @Override // p000X.UAY
    public native int computeSharedSecret(byte[] bArr, byte[] bArr2, byte[] bArr3);

    @Override // p000X.UAY
    public native int getCurveBytes();

    public native int getCurveScalarBytes();

    @Override // p000X.UAY
    public native int unblind(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, byte[] bArr5, byte[] bArr6, byte[] bArr7);

    public native int verify(byte[] bArr, byte[] bArr2, byte[] bArr3);
}
