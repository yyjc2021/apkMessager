package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52049PTx;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class MediaReceiverReport extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int AVG_BITRATE_BPS_FIELD_NUMBER = 1;
    public static final MediaReceiverReport DEFAULT_INSTANCE;
    public static final int LAST_RECEIVED_AT_FIELD_NUMBER = 3;
    public static final int LAST_RECEIVED_RTP_SEQ_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PKT_LOST_FIELD_NUMBER = 4;
    public int avgBitrateBps_;
    public int bitField0_;
    public int lastReceivedAt_;
    public int lastReceivedRtpSeq_;
    public int pktLost_;

    static {
        MediaReceiverReport mediaReceiverReport = new MediaReceiverReport();
        DEFAULT_INSTANCE = mediaReceiverReport;
        AbstractC51181Om7.A08(mediaReceiverReport, MediaReceiverReport.class);
    }

    public static C52049PTx newBuilder() {
        return (C52049PTx) DEFAULT_INSTANCE.A0A();
    }

    public static MediaReceiverReport parseFrom(ByteBuffer byteBuffer) {
        return (MediaReceiverReport) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u100b\u0000\u0002\u100b\u0001\u0003\u100b\u0002\u0004\u100b\u0003", new Object[]{"bitField0_", "avgBitrateBps_", "lastReceivedRtpSeq_", "lastReceivedAt_", "pktLost_"});
            case NEW_MUTABLE_INSTANCE:
                return new MediaReceiverReport();
            case NEW_BUILDER:
                return new C52049PTx();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (MediaReceiverReport.class) {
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
