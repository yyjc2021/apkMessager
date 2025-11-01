package org.webrtc;

import java.util.Map;
import p000X.AbstractC51263Oou;
import p000X.C51256Oog;
import p000X.C51264Oow;
import p000X.InterfaceC55780RpG;

/* loaded from: classes10.dex */
public class HardwareVideoDecoderFactory extends AbstractC51263Oou {
    public static final String TAG = "HardwareVideoDecoderFactory";
    public static final InterfaceC55780RpG defaultAllowedPredicate = new C51256Oog(0);

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context) {
        this(eglBase$Context, null, null);
    }

    public static InterfaceC55780RpG getCombinedCodecAllowedPredicate(Map map, InterfaceC55780RpG interfaceC55780RpG) {
        InterfaceC55780RpG c51264Oow = defaultAllowedPredicate;
        InterfaceC55780RpG interfaceC55780RpGSocAllowedPredicate = socAllowedPredicate(map);
        if (interfaceC55780RpGSocAllowedPredicate != null) {
            c51264Oow = new C51264Oow(interfaceC55780RpGSocAllowedPredicate, c51264Oow);
        }
        return interfaceC55780RpG != null ? new C51264Oow(interfaceC55780RpG, c51264Oow) : c51264Oow;
    }

    public static InterfaceC55780RpG socAllowedPredicate(Map map) {
        if (map == null) {
            return null;
        }
        Integer num = 1;
        if (num.equals(map.get("fb-enable-qcom-soc-targeting"))) {
            return new C51256Oog(1);
        }
        return null;
    }

    @Override // p000X.AbstractC51263Oou, org.webrtc.VideoDecoderFactory
    public /* bridge */ /* synthetic */ VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        return super.createDecoder(videoCodecInfo);
    }

    @Override // p000X.AbstractC51263Oou, org.webrtc.VideoDecoderFactory
    public /* bridge */ /* synthetic */ VideoCodecInfo[] getSupportedCodecs() {
        return super.getSupportedCodecs();
    }

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, InterfaceC55780RpG interfaceC55780RpG, Map map) {
        super(eglBase$Context, getCombinedCodecAllowedPredicate(map, interfaceC55780RpG), map);
    }

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, boolean z) {
        this(eglBase$Context, z, (InterfaceC55780RpG) null, (Map) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, InterfaceC55780RpG interfaceC55780RpG) {
        InterfaceC55780RpG c51264Oow;
        if (interfaceC55780RpG == null) {
            c51264Oow = defaultAllowedPredicate;
        } else {
            c51264Oow = new C51264Oow(interfaceC55780RpG, defaultAllowedPredicate);
        }
        super(eglBase$Context, c51264Oow);
    }

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, Map map) {
        this(eglBase$Context, null, map);
    }

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, InterfaceC55780RpG interfaceC55780RpG, Map map, boolean z) {
        super(eglBase$Context, getCombinedCodecAllowedPredicate(map, interfaceC55780RpG), map);
    }

    public HardwareVideoDecoderFactory(EglBase$Context eglBase$Context, boolean z, InterfaceC55780RpG interfaceC55780RpG, Map map) {
        super(eglBase$Context, z, getCombinedCodecAllowedPredicate(map, interfaceC55780RpG), map);
    }

    @Deprecated
    public HardwareVideoDecoderFactory() {
        this(null);
    }
}
