package org.webrtc;

import p000X.AbstractC55150Rb9;

/* loaded from: classes10.dex */
public class LibvpxVp9Decoder extends AbstractC55150Rb9 {
    public static native long nativeCreateDecoder();

    public static native boolean nativeIsSupported();

    @Override // org.webrtc.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder();
    }
}
