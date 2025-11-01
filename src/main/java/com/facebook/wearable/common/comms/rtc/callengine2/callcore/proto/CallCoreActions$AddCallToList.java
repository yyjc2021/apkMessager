package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C51304Opy;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallCoreActions$AddCallToList extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_FIELD_NUMBER = 1;
    public static final CallCoreActions$AddCallToList DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER;
    public Call call_;

    static {
        CallCoreActions$AddCallToList callCoreActions$AddCallToList = new CallCoreActions$AddCallToList();
        DEFAULT_INSTANCE = callCoreActions$AddCallToList;
        AbstractC51181Om7.A08(callCoreActions$AddCallToList, CallCoreActions$AddCallToList.class);
    }

    public static C51304Opy newBuilder() {
        return (C51304Opy) DEFAULT_INSTANCE.A0A();
    }

    public static CallCoreActions$AddCallToList parseFrom(ByteBuffer byteBuffer) {
        return (CallCoreActions$AddCallToList) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"call_"});
            case NEW_MUTABLE_INSTANCE:
                return new CallCoreActions$AddCallToList();
            case NEW_BUILDER:
                return new C51304Opy();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallCoreActions$AddCallToList.class) {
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
