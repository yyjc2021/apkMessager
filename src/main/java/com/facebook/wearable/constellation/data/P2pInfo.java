package com.facebook.wearable.constellation.data;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PUU;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class P2pInfo extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final P2pInfo DEFAULT_INSTANCE;
    public static final int LE_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER;
    public LeL2CapDescriptor le_;

    static {
        P2pInfo p2pInfo = new P2pInfo();
        DEFAULT_INSTANCE = p2pInfo;
        AbstractC51181Om7.A08(p2pInfo, P2pInfo.class);
    }

    public static PUU newBuilder() {
        return (PUU) DEFAULT_INSTANCE.A0A();
    }

    public static P2pInfo parseFrom(ByteBuffer byteBuffer) {
        return (P2pInfo) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"le_"});
            case NEW_MUTABLE_INSTANCE:
                return new P2pInfo();
            case NEW_BUILDER:
                return new PUU();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (P2pInfo.class) {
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
