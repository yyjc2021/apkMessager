package org.webrtc;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.C55501RjB;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class DefaultVideoDecoderFactory implements VideoDecoderFactory {
    public final VideoDecoderFactory hardwareVideoDecoderFactory;
    public final VideoDecoderFactory platformSoftwareVideoDecoderFactory;
    public final VideoDecoderFactory softwareVideoDecoderFactory;

    public DefaultVideoDecoderFactory(EglBase$Context eglBase$Context) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = new HardwareVideoDecoderFactory(eglBase$Context);
        this.platformSoftwareVideoDecoderFactory = new C55501RjB(eglBase$Context, C55501RjB.A00);
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        VideoDecoderFactory videoDecoderFactory;
        VideoDecoder videoDecoderCreateDecoder = this.softwareVideoDecoderFactory.createDecoder(videoCodecInfo);
        VideoDecoder videoDecoderCreateDecoder2 = this.hardwareVideoDecoderFactory.createDecoder(videoCodecInfo);
        if (videoDecoderCreateDecoder == null && (videoDecoderFactory = this.platformSoftwareVideoDecoderFactory) != null) {
            videoDecoderCreateDecoder = videoDecoderFactory.createDecoder(videoCodecInfo);
        }
        if (videoDecoderCreateDecoder2 == null) {
            return videoDecoderCreateDecoder;
        }
        if (videoDecoderCreateDecoder == null) {
            return videoDecoderCreateDecoder2;
        }
        VideoDecoderFallback videoDecoderFallback = new VideoDecoderFallback();
        videoDecoderFallback.A00 = videoDecoderCreateDecoder;
        videoDecoderFallback.A01 = videoDecoderCreateDecoder2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return videoDecoderFallback;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        linkedHashSetA1B.addAll(Arrays.asList(this.softwareVideoDecoderFactory.getSupportedCodecs()));
        linkedHashSetA1B.addAll(Arrays.asList(this.hardwareVideoDecoderFactory.getSupportedCodecs()));
        VideoDecoderFactory videoDecoderFactory = this.platformSoftwareVideoDecoderFactory;
        if (videoDecoderFactory != null) {
            linkedHashSetA1B.addAll(Arrays.asList(videoDecoderFactory.getSupportedCodecs()));
        }
        return (VideoCodecInfo[]) linkedHashSetA1B.toArray(new VideoCodecInfo[linkedHashSetA1B.size()]);
    }

    public DefaultVideoDecoderFactory(EglBase$Context eglBase$Context, boolean z) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = new HardwareVideoDecoderFactory(eglBase$Context, z);
        this.platformSoftwareVideoDecoderFactory = new C55501RjB(eglBase$Context, C55501RjB.A00);
    }

    public DefaultVideoDecoderFactory(EglBase$Context eglBase$Context, Map map) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = new HardwareVideoDecoderFactory(eglBase$Context, map);
        this.platformSoftwareVideoDecoderFactory = new C55501RjB(eglBase$Context, C55501RjB.A00);
    }

    public DefaultVideoDecoderFactory(VideoDecoderFactory videoDecoderFactory) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = videoDecoderFactory;
        this.platformSoftwareVideoDecoderFactory = null;
    }
}
