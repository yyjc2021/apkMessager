package com.facebook.privacy.hpke;

import p000X.AbstractC10760Rg;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.MRC;
import p000X.MRD;
import p000X.N6K;

/* loaded from: classes9.dex */
public final class SodiumBasedHpke {
    public static final N6K Companion = new N6K();

    static {
        C20050pB.loadLibrary("sodiumhpke");
    }

    public static final MRD generateKeyPair() {
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        MRD mrd = new MRD();
        mrd.A00 = bArr;
        mrd.A01 = bArr2;
        try {
            generateKeyPairNative(bArr, bArr2);
            return mrd;
        } catch (Exception e) {
            String strA1C = AbstractC10760Rg.A1C("Failed to generate key pair: ", e);
            C24750yX.A0G(strA1C, 1);
            throw new HpkeException(strA1C);
        }
    }

    public static final native void generateKeyPairNative(byte[] bArr, byte[] bArr2);

    public static final byte[] openSingleShot(MRC mrc, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C24750yX.A0G(mrc, 0);
        C18Q.A0W(bArr, bArr2, bArr3);
        try {
            return openSingleShotNative(mrc.A01, bArr, bArr2, bArr3, mrc.A00);
        } catch (Exception e) {
            String strA1C = AbstractC10760Rg.A1C("Failed to open single shot: ", e);
            C24750yX.A0G(strA1C, 1);
            throw new HpkeException(strA1C);
        }
    }

    public static final native byte[] openSingleShotNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    public static final MRC sealSingleShot(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return N6K.A00(bArr, bArr2, bArr3, bArr4);
    }

    public static final native byte[] sealSingleShotNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);
}
