package com.facebook.vesta;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000X.C20050pB;
import p000X.C56852SYu;
import p000X.C57145Sgx;
import p000X.Sfe;
import p000X.Sff;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class VestaClient {
    public static final VestaClient $redex_init_class = null;

    static {
        C20050pB.loadLibrary("vesta_client_jni");
    }

    public static Sfe beginLogin(byte[] bArr) {
        byte[] bArr2 = new byte[4096];
        int iBeginLoginNative = beginLoginNative(bArr, bArr2);
        if (iBeginLoginNative != 0) {
            throw new C56852SYu(iBeginLoginNative);
        }
        byte[][] nativeResults = parseNativeResults(bArr2);
        byte[] bArr3 = nativeResults[0];
        byte[] bArr4 = nativeResults[1];
        Sfe sfe = new Sfe();
        sfe.A01 = bArr3;
        sfe.A00 = bArr4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfe;
    }

    public static native int beginLoginNative(byte[] bArr, byte[] bArr2);

    public static Sff beginRegister(byte[] bArr) throws C56852SYu {
        byte[] bArr2 = new byte[4096];
        int iBeginRegisterNative = beginRegisterNative(bArr, bArr2);
        if (iBeginRegisterNative != 0) {
            throw new C56852SYu(iBeginRegisterNative);
        }
        byte[][] nativeResults = parseNativeResults(bArr2);
        byte[] bArr3 = nativeResults[0];
        byte[] bArr4 = nativeResults[1];
        Sff sff = new Sff();
        sff.A01 = bArr3;
        sff.A00 = bArr4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sff;
    }

    public static native int beginRegisterNative(byte[] bArr, byte[] bArr2);

    public static C57145Sgx finishLogin(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws C56852SYu {
        byte[] bArr5 = new byte[4096];
        int iFinishLoginNative = finishLoginNative(bArr, bArr2, bArr3, bArr4, bArr5);
        if (iFinishLoginNative != 0) {
            throw new C56852SYu(iFinishLoginNative);
        }
        byte[][] nativeResults = parseNativeResults(bArr5);
        byte[] bArr6 = nativeResults[0];
        byte[] bArr7 = nativeResults[1];
        byte[] bArr8 = nativeResults[2];
        C57145Sgx c57145Sgx = new C57145Sgx();
        c57145Sgx.A01 = bArr6;
        c57145Sgx.A02 = bArr7;
        c57145Sgx.A00 = bArr8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57145Sgx;
    }

    public static native int finishLoginNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    public static native int finishRegisterNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte b, byte[] bArr9);

    public static native int finishRegisterProtoNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte b, byte[] bArr9);

    public static native int getApiVersionNative();

    public static byte[][] parseNativeResults(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        int i = byteBufferWrap.get();
        byte[][] bArr2 = new byte[i][];
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr3 = new byte[byteBufferWrap.getInt()];
            bArr2[i2] = bArr3;
            byteBufferWrap.get(bArr3);
        }
        return bArr2;
    }

    public static native int unpackLoginPayloadNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native int unpackLoginPayloadProtoNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static boolean validateHsmKey(byte[] bArr, byte[] bArr2) throws C56852SYu {
        byte[] bArr3 = new byte[4096];
        int iValidateHsmKeyNative = validateHsmKeyNative(bArr, bArr2, bArr3);
        if (iValidateHsmKeyNative == 0) {
            return parseNativeResults(bArr3)[0][0] != 0;
        }
        throw new C56852SYu(iValidateHsmKeyNative);
    }

    public static native int validateHsmKeyNative(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native int validateHsmKeysWithOtaBundleNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte b, byte[] bArr7, byte[] bArr8, byte[] bArr9, byte[] bArr10, byte[] bArr11);

    public static native int verifyRestoreHistoryNative(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8);
}
