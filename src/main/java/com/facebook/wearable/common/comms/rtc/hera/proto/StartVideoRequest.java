package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PU4;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class StartVideoRequest extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CAPABILITIES_FIELD_NUMBER = 6;
    public static final StartVideoRequest DEFAULT_INSTANCE;
    public static final int MAX_BITRATE_BPS_FIELD_NUMBER = 12;
    public static final int MAX_FPS_FIELD_NUMBER = 13;
    public static final int MAX_HEIGHT_FIELD_NUMBER = 11;
    public static final int MAX_WIDTH_FIELD_NUMBER = 10;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PREFERRED_FPS_FIELD_NUMBER = 4;
    public static final int PREFERRED_HEIGHT_FIELD_NUMBER = 2;
    public static final int PREFERRED_INIT_BITRATE_FIELD_NUMBER = 3;
    public static final int PREFERRED_I_FRAME_INTERVAL_FIELD_NUMBER = 5;
    public static final int PREFERRED_WIDTH_FIELD_NUMBER = 1;
    public static final int PROTOCOL_VERSION_FIELD_NUMBER = 7;
    public static final int REQUEST_NONCE_FIELD_NUMBER = 8;
    public static final int RTP_FIELD_NUMBER = 9;
    public int bitField0_;
    public InterfaceC56206RyA capabilities_ = C51191OmJ.A02;
    public int maxBitrateBps_;
    public int maxFps_;
    public int maxHeight_;
    public int maxWidth_;
    public int preferredFps_;
    public int preferredHeight_;
    public int preferredIFrameInterval_;
    public int preferredInitBitrate_;
    public int preferredWidth_;
    public int protocolVersion_;
    public int requestNonce_;
    public RtpConfig rtp_;

    static {
        StartVideoRequest startVideoRequest = new StartVideoRequest();
        DEFAULT_INSTANCE = startVideoRequest;
        AbstractC51181Om7.A08(startVideoRequest, StartVideoRequest.class);
    }

    public static PU4 newBuilder() {
        return (PU4) DEFAULT_INSTANCE.A0A();
    }

    public static StartVideoRequest parseFrom(ByteBuffer byteBuffer) {
        return (StartVideoRequest) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u100b\u0000\u0004\u100b\u0001\u0005\u100b\u0002\u0006\u001b\u0007\u000b\b\u000b\t\t\n\u100b\u0003\u000b\u100b\u0004\f\u100b\u0005\r\u100b\u0006", new Object[]{"bitField0_", "preferredWidth_", "preferredHeight_", "preferredInitBitrate_", "preferredFps_", "preferredIFrameInterval_", "capabilities_", VideoCapability.class, "protocolVersion_", "requestNonce_", "rtp_", "maxWidth_", "maxHeight_", "maxBitrateBps_", "maxFps_"});
            case NEW_MUTABLE_INSTANCE:
                return new StartVideoRequest();
            case NEW_BUILDER:
                return new PU4();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (StartVideoRequest.class) {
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
