package com.facebook.privacy.aptcrypto;

import p000X.C20050pB;
import p000X.MGS;
import p000X.MHG;
import p000X.OK4;

/* loaded from: classes9.dex */
public class SymmKeyEncryption {
    static {
        C20050pB.loadLibrary("symmkeycrypto");
        if (sodiumInit() == -1) {
            System.err.println("sodiumInit() failed.");
        }
    }

    public static native int cryptoSecretBoxDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native int cryptoSecretBoxEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native int generateCryptoSecretBoxKey(byte[] bArr);

    public static byte[] generateSymmKeyEncryptionKey(MHG mhg) {
        if (mhg.ordinal() != 0) {
            throw new OK4("VERSION_NOT_SUPPORTED");
        }
        byte[] bArr = new byte[32];
        int iGenerateCryptoSecretBoxKey = generateCryptoSecretBoxKey(bArr);
        if (iGenerateCryptoSecretBoxKey == 0) {
            return bArr;
        }
        throw new OK4(MGS.values()[iGenerateCryptoSecretBoxKey].name());
    }

    public static native int sodiumInit();
}
