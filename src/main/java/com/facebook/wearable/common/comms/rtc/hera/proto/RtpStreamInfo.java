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
import p000X.PU2;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class RtpStreamInfo extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CLOCKRATE_HZ_FIELD_NUMBER = 2;
    public static final RtpStreamInfo DEFAULT_INSTANCE;
    public static final int EXTENSIONS_FIELD_NUMBER = 4;
    public static final int MIME_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int RECEIVER_REPORT_INTERVAL_MS_FIELD_NUMBER = 3;
    public int bitField0_;
    public int clockrateHz_;
    public int receiverReportIntervalMs_;
    public String mime_ = "";
    public InterfaceC56206RyA extensions_ = C51191OmJ.A02;

    static {
        RtpStreamInfo rtpStreamInfo = new RtpStreamInfo();
        DEFAULT_INSTANCE = rtpStreamInfo;
        AbstractC51181Om7.A08(rtpStreamInfo, RtpStreamInfo.class);
    }

    public static PU2 newBuilder() {
        return (PU2) DEFAULT_INSTANCE.A0A();
    }

    public static RtpStreamInfo parseFrom(ByteBuffer byteBuffer) {
        return (RtpStreamInfo) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0208\u0002\u000b\u0003\u100b\u0000\u0004\u001b", new Object[]{"bitField0_", "mime_", "clockrateHz_", "receiverReportIntervalMs_", "extensions_", RtpExtensionConfig.class});
            case NEW_MUTABLE_INSTANCE:
                return new RtpStreamInfo();
            case NEW_BUILDER:
                return new PU2();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (RtpStreamInfo.class) {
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
