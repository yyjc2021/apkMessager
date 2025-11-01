package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC50865Og0;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52115PWl;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class SoftApClientDisconnectedEvent extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final SoftApClientDisconnectedEvent DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER;

    static {
        SoftApClientDisconnectedEvent softApClientDisconnectedEvent = new SoftApClientDisconnectedEvent();
        DEFAULT_INSTANCE = softApClientDisconnectedEvent;
        AbstractC51181Om7.A08(softApClientDisconnectedEvent, SoftApClientDisconnectedEvent.class);
    }

    public static C52115PWl newBuilder() {
        return (C52115PWl) DEFAULT_INSTANCE.A0A();
    }

    public static SoftApClientDisconnectedEvent parseFrom(ByteBuffer byteBuffer) {
        return (SoftApClientDisconnectedEvent) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // p000X.AbstractC51181Om7
    public final Object dynamicMethod(PdU pdU, Object obj, Object obj2) {
        InterfaceC55763Ro7 interfaceC55763Ro7A00;
        switch (pdU) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return AbstractC50865Og0.A0g();
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case NEW_MUTABLE_INSTANCE:
                return new SoftApClientDisconnectedEvent();
            case NEW_BUILDER:
                return new C52115PWl();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (SoftApClientDisconnectedEvent.class) {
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
