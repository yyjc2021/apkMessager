package com.facebook.imagepipeline.nativecode;

import p000X.C2Da;
import p000X.C2E0;
import p000X.C93894aT;
import p000X.InterfaceC76353f8;
import p000X.InterfaceC872143w;

/* loaded from: classes2.dex */
public class NativeJpegTranscoderFactory implements InterfaceC872143w {
    public final int A00;
    public final boolean A01;
    public final boolean A02;

    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.A00 = i;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // p000X.InterfaceC872143w
    public InterfaceC76353f8 createImageTranscoder(C2Da c2Da, boolean z) {
        if (c2Da != C2E0.A07) {
            return null;
        }
        int i = this.A00;
        boolean z2 = this.A02;
        boolean z3 = this.A01;
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.mResizingEnabled = z;
        nativeJpegTranscoder.mMaxBitmapSize = i;
        nativeJpegTranscoder.mUseDownsamplingRatio = z2;
        if (!z3) {
            return nativeJpegTranscoder;
        }
        C93894aT.A00();
        return nativeJpegTranscoder;
    }
}
