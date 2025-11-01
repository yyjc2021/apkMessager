package org.webrtc;

import p000X.AbstractC55150Rb9;

/* loaded from: classes10.dex */
public class LibvpxVp8Decoder extends AbstractC55150Rb9 {
    public static native long nativeCreateDecoder(long j);

    @Override // org.webrtc.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder(j);
    }
}
