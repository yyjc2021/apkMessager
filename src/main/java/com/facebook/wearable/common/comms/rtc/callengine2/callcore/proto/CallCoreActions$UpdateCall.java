package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C51298Opo;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallCoreActions$UpdateCall extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ARBITRARY_CALL_ID_FIELD_NUMBER = 2;
    public static final CallCoreActions$UpdateCall DEFAULT_INSTANCE;
    public static final int DELTA_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANT_ID_FIELD_NUMBER = 3;
    public int bitField0_;
    public CallCoreActions$CallDelta delta_;
    public String arbitraryCallId_ = "";
    public String participantId_ = "";

    static {
        CallCoreActions$UpdateCall callCoreActions$UpdateCall = new CallCoreActions$UpdateCall();
        DEFAULT_INSTANCE = callCoreActions$UpdateCall;
        AbstractC51181Om7.A08(callCoreActions$UpdateCall, CallCoreActions$UpdateCall.class);
    }

    @NeverInline
    public static C51298Opo newBuilder() {
        return (C51298Opo) DEFAULT_INSTANCE.A0A();
    }

    public static CallCoreActions$UpdateCall parseFrom(ByteBuffer byteBuffer) {
        return (CallCoreActions$UpdateCall) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u1208\u0000\u0003\u1208\u0001", new Object[]{"bitField0_", "delta_", "arbitraryCallId_", "participantId_"});
            case NEW_MUTABLE_INSTANCE:
                return new CallCoreActions$UpdateCall();
            case NEW_BUILDER:
                return new C51298Opo();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallCoreActions$UpdateCall.class) {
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
