package com.facebook.wearable.constellation.data;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PUT;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class LeL2CapDescriptor extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final LeL2CapDescriptor DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PSM_FIELD_NUMBER = 1;
    public int psm_;

    static {
        LeL2CapDescriptor leL2CapDescriptor = new LeL2CapDescriptor();
        DEFAULT_INSTANCE = leL2CapDescriptor;
        AbstractC51181Om7.A08(leL2CapDescriptor, LeL2CapDescriptor.class);
    }

    public static PUT newBuilder() {
        return (PUT) DEFAULT_INSTANCE.A0A();
    }

    public static LeL2CapDescriptor parseFrom(ByteBuffer byteBuffer) {
        return (LeL2CapDescriptor) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"psm_"});
            case NEW_MUTABLE_INSTANCE:
                return new LeL2CapDescriptor();
            case NEW_BUILDER:
                return new PUT();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (LeL2CapDescriptor.class) {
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
