package com.facebook.ocean.qrcodedetector;

import android.graphics.Bitmap;
import p000X.C20050pB;

/* loaded from: classes8.dex */
public final class QRCodeDetector {
    public static final QRCodeDetector INSTANCE = new QRCodeDetector();

    static {
        C20050pB.loadLibrary("oceanqrcodedetectorjni");
    }

    public static final native String[] detectQRCodes(Bitmap bitmap);

    public static final native String[] detectQRCodesY8(byte[] bArr, int i, int i2, int i3);
}
