package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PU5;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class VideoCapability extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final VideoCapability DEFAULT_INSTANCE;
    public static final int MAX_BITRATE_FIELD_NUMBER = 3;
    public static final int MAX_PIXELS_FIELD_NUMBER = 2;
    public static final int MIME_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER;
    public int bitField0_;
    public int maxBitrate_;
    public int maxPixels_;
    public String mime_ = "";

    static {
        VideoCapability videoCapability = new VideoCapability();
        DEFAULT_INSTANCE = videoCapability;
        AbstractC51181Om7.A08(videoCapability, VideoCapability.class);
    }

    public static PU5 newBuilder() {
        return (PU5) DEFAULT_INSTANCE.A0A();
    }

    public static VideoCapability parseFrom(ByteBuffer byteBuffer) {
        return (VideoCapability) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU pdU, Object obj, Object obj2) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (pdU) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\u100b\u0000\u0003\u100b\u0001", new Object[]{"bitField0_", "mime_", "maxPixels_", "maxBitrate_"});
            case NEW_MUTABLE_INSTANCE:
                return new VideoCapability();
            case NEW_BUILDER:
                return new PU5();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (VideoCapability.class) {
                    interfaceC55763Ro7A00 = PARSER;
                    if (interfaceC55763Ro7A00 == null) {
                        C51185OmD c51185OmD = C51249OoU.A01;
                        interfaceC55763Ro7A00 = AbstractC51180Om6.A00(DEFAULT_INSTANCE);
                        PARSER = interfaceC55763Ro7A00;
                    }
                }
                return interfaceC55763Ro7A00;
            default:
                throw AnonymousClass001.A0p();
        }
    }
}
