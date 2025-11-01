package org.webrtc;

import p000X.AbstractC55150Rb9;

/* loaded from: classes10.dex */
public class VideoDecoderFallback extends AbstractC55150Rb9 {
    public VideoDecoder A00;
    public VideoDecoder A01;

    public static native long nativeCreate(long j, VideoDecoder videoDecoder, VideoDecoder videoDecoder2);

    @Override // org.webrtc.VideoDecoder
    public long createNative(long j) {
        return nativeCreate(j, this.A00, this.A01);
    }
}
