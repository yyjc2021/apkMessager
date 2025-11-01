package com.facebook.privacy.aptcrypto;

import java.util.Arrays;
import p000X.AbstractC36436HSr;
import p000X.AbstractC44814L6t;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C46848MSs;
import p000X.MGS;
import p000X.MHF;
import p000X.MLX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PublicKeyEncryption {
    public static final PublicKeyEncryption INSTANCE = new PublicKeyEncryption();

    static {
        C20050pB.loadLibrary("publickeycrypto");
        if (sodiumInit() == -1) {
            System.err.println("sodiumInit() failed.");
        }
    }

    public static final native int cryptoBoxDecrypt(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static final native int cryptoBoxEncrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    public static final native int generateCryptoBoxKeypair(byte[] bArr, byte[] bArr2);

    /* JADX WARN: Multi-variable type inference failed */
    public static final C46848MSs generatePKEKeypair(MHF mhf) throws MLX {
        if (AbstractC36436HSr.A0D(mhf, 0) != 0) {
            throw new MLX("VERSION_NOT_SUPPORTED");
        }
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        int iGenerateCryptoBoxKeypair = generateCryptoBoxKeypair(bArr, bArr2);
        if (iGenerateCryptoBoxKeypair != 0) {
            throw new MLX(((MGS) MGS.A00.get(iGenerateCryptoBoxKeypair)).name());
        }
        C46848MSs c46848MSs = new C46848MSs();
        c46848MSs.A00 = mhf;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        C24750yX.A0C(bArrCopyOf);
        c46848MSs.A01 = bArrCopyOf;
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, 32);
        C24750yX.A0C(bArrCopyOf2);
        c46848MSs.A02 = bArrCopyOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46848MSs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final byte[] publicKeyDecrypt(MHF mhf, byte[] bArr, byte[] bArr2) throws MLX {
        if (AbstractC36436HSr.A0D(mhf, 0) != 0) {
            throw new MLX("VERSION_NOT_SUPPORTED");
        }
        int length = bArr.length - 72;
        if (length < 0) {
            throw new MLX("INPUT_SIZE_ERROR");
        }
        byte[] bArr3 = new byte[length];
        int iCryptoBoxDecrypt = cryptoBoxDecrypt(bArr, bArr3, bArr2);
        if (iCryptoBoxDecrypt == 0) {
            return bArr3;
        }
        throw new MLX(((MGS) MGS.A00.get(iCryptoBoxDecrypt)).name());
    }

    public static final byte[] publicKeyEncrypt(MHF mhf, byte[] bArr, byte[] bArr2) throws MLX {
        C24750yX.A0G(mhf, 0);
        C46848MSs c46848MSsGeneratePKEKeypair = generatePKEKeypair(mhf);
        return publicKeyEncrypt(mhf, bArr, bArr2, AbstractC44814L6t.A1a(c46848MSsGeneratePKEKeypair.A01), AbstractC44814L6t.A1a(c46848MSsGeneratePKEKeypair.A02));
    }

    public static final native int sodiumInit();

    /* JADX WARN: Multi-variable type inference failed */
    public static final byte[] publicKeyEncrypt(MHF mhf, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws MLX {
        if (mhf.ordinal() == 0) {
            byte[] bArr5 = new byte[bArr.length + 72];
            int iCryptoBoxEncrypt = cryptoBoxEncrypt(bArr5, bArr, bArr2, bArr3, bArr4);
            if (iCryptoBoxEncrypt == 0) {
                return bArr5;
            }
            throw new MLX(((MGS) MGS.A00.get(iCryptoBoxEncrypt)).name());
        }
        throw new MLX("VERSION_NOT_SUPPORTED");
    }
}
