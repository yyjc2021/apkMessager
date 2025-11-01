package com.facebook.ocean.qrcodeencoder;

import p000X.C20050pB;

/* loaded from: classes8.dex */
public final class QRCodeEncoder {
    public static final QRCodeEncoder INSTANCE = new QRCodeEncoder();

    static {
        C20050pB.loadLibrary("oceanqrcodeencoderjni");
    }

    public static final native byte[] encodeBytesToQRCodeWithErrorCorrectionCapacity(byte[] bArr, int i, int i2, int i3);

    public static final native byte[] encodeTextToQRCodeWithErrorCorrectionCapacity(String str, int i, int i2, int i3);
}
