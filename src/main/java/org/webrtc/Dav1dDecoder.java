package org.webrtc;

import p000X.AbstractC55150Rb9;

/* loaded from: classes10.dex */
public class Dav1dDecoder extends AbstractC55150Rb9 {
    public static native long nativeCreateDecoder();

    @Override // org.webrtc.VideoDecoder
    public long createNative(long j) {
        return nativeCreateDecoder();
    }
}
