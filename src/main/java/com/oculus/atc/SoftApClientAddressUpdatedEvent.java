package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52113PWj;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class SoftApClientAddressUpdatedEvent extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ADDRESSES_FIELD_NUMBER = 1;
    public static final SoftApClientAddressUpdatedEvent DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER;
    public InterfaceC56206RyA addresses_ = C51191OmJ.A02;

    static {
        SoftApClientAddressUpdatedEvent softApClientAddressUpdatedEvent = new SoftApClientAddressUpdatedEvent();
        DEFAULT_INSTANCE = softApClientAddressUpdatedEvent;
        AbstractC51181Om7.A08(softApClientAddressUpdatedEvent, SoftApClientAddressUpdatedEvent.class);
    }

    public static C52113PWj newBuilder() {
        return (C52113PWj) DEFAULT_INSTANCE.A0A();
    }

    public static SoftApClientAddressUpdatedEvent parseFrom(ByteBuffer byteBuffer) {
        return (SoftApClientAddressUpdatedEvent) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"addresses_", NetworkAddress.class});
            case NEW_MUTABLE_INSTANCE:
                return new SoftApClientAddressUpdatedEvent();
            case NEW_BUILDER:
                return new C52113PWj();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (SoftApClientAddressUpdatedEvent.class) {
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
