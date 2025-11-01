package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52047PTv;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class LinkMonitorPong extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final LinkMonitorPong DEFAULT_INSTANCE;
    public static final int DEST_CLOCK_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int REQUEST_NONCE_FIELD_NUMBER = 1;
    public static final int SOURCE_CLOCK_FIELD_NUMBER = 2;
    public int bitField0_;
    public long destClock_;
    public int requestNonce_;
    public long sourceClock_;

    static {
        LinkMonitorPong linkMonitorPong = new LinkMonitorPong();
        DEFAULT_INSTANCE = linkMonitorPong;
        AbstractC51181Om7.A08(linkMonitorPong, LinkMonitorPong.class);
    }

    public static C52047PTv newBuilder() {
        return (C52047PTv) DEFAULT_INSTANCE.A0A();
    }

    public static LinkMonitorPong parseFrom(ByteBuffer byteBuffer) {
        return (LinkMonitorPong) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u1003\u0000\u0003\u1003\u0001", new Object[]{"bitField0_", "requestNonce_", "sourceClock_", "destClock_"});
            case NEW_MUTABLE_INSTANCE:
                return new LinkMonitorPong();
            case NEW_BUILDER:
                return new C52047PTv();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (LinkMonitorPong.class) {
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
