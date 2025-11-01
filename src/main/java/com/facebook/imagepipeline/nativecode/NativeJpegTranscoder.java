package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p000X.AbstractC54562bx;
import p000X.AbstractC93904aU;
import p000X.C08060Dl;
import p000X.C0CO;
import p000X.C0RU;
import p000X.C113735Vf;
import p000X.C18N;
import p000X.C18O;
import p000X.C2CF;
import p000X.C2Da;
import p000X.C2E0;
import p000X.C49272Fd;
import p000X.C4FW;
import p000X.C78303kQ;
import p000X.C93894aT;
import p000X.InterfaceC76353f8;

/* loaded from: classes4.dex */
public class NativeJpegTranscoder implements InterfaceC76353f8 {
    public int mMaxBitmapSize;
    public boolean mResizingEnabled;
    public boolean mUseDownsamplingRatio;

    public static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    public static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    @Override // p000X.InterfaceC76353f8
    public boolean canResize(C2CF c2cf, C49272Fd c49272Fd, C78303kQ c78303kQ) {
        return AbstractC93904aU.A00(c78303kQ, c49272Fd, c2cf, this.mResizingEnabled) < 8;
    }

    @Override // p000X.InterfaceC76353f8
    public boolean canTranscode(C2Da c2Da) {
        return c2Da == C2E0.A07;
    }

    @Override // p000X.InterfaceC76353f8
    public String getIdentifier() {
        return "NativeJpegTranscoder";
    }

    @Override // p000X.InterfaceC76353f8
    public C113735Vf transcode(C2CF c2cf, OutputStream outputStream, C49272Fd c49272Fd, C78303kQ c78303kQ, C2Da c2Da, Integer num, ColorSpace colorSpace) throws IOException {
        if (c49272Fd == null) {
            c49272Fd = C49272Fd.A02;
        }
        int iA00 = AbstractC54562bx.A00(c78303kQ, c49272Fd, c2cf, this.mMaxBitmapSize);
        try {
            int iA002 = AbstractC93904aU.A00(c78303kQ, c49272Fd, c2cf, this.mResizingEnabled);
            int iMax = Math.max(1, 8 / iA00);
            if (this.mUseDownsamplingRatio) {
                iA002 = iMax;
            }
            InputStream inputStreamA06 = c2cf.A06();
            C08060Dl c08060Dl = AbstractC93904aU.A00;
            C2CF.A03(c2cf);
            if (!c08060Dl.contains(Integer.valueOf(c2cf.A00))) {
                int iA02 = AbstractC93904aU.A02(c49272Fd, c2cf);
                if (inputStreamA06 != null) {
                    C93894aT.A00();
                    C0CO.A01(Boolean.valueOf(iA002 >= 1));
                    C0CO.A01(Boolean.valueOf(iA002 <= 16));
                    C0CO.A01(Boolean.valueOf(iA02 >= 0 && iA02 <= 270 && iA02 % 90 == 0));
                    boolean z = (iA002 == 8 && iA02 == 0) ? false : true;
                    if (z) {
                        nativeTranscodeJpeg(inputStreamA06, outputStream, iA02, iA002, 85);
                    } else {
                        C0CO.A05(z, "no transformation requested");
                    }
                } else {
                    C0CO.A03(inputStreamA06, "Cannot transcode from null input stream!");
                }
                throw C0RU.createAndThrow();
            }
            int iA01 = AbstractC93904aU.A01(c49272Fd, c2cf);
            C0CO.A03(inputStreamA06, "Cannot transcode from null input stream!");
            C93894aT.A00();
            C18N.A1T(C18O.A1U(iA002, 1));
            C18N.A1T(iA002 <= 16);
            boolean z2 = true;
            switch (iA01) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    z2 = false;
                    break;
            }
            C18N.A1T(z2);
            C0CO.A05((iA002 == 8 && iA01 == 1) ? false : true, "no transformation requested");
            C0CO.A02(inputStreamA06);
            C0CO.A02(outputStream);
            nativeTranscodeJpegWithExifOrientation(inputStreamA06, outputStream, iA01, iA002, 85);
            C4FW.A00(inputStreamA06);
            return new C113735Vf(C2E0.A07, iA00 != 1 ? 0 : 1);
        } catch (Throwable th) {
            C4FW.A00(null);
            throw th;
        }
    }
}
