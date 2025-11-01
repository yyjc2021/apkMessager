package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51197OmS;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallEventMessage extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_EVENT_FIELD_NUMBER = 2;
    public static final int CALL_EVENT_NAME_FIELD_NUMBER = 8;
    public static final int CALL_EVENT_REASON_FIELD_NUMBER = 3;
    public static final int CALL_EVENT_SUBREASON_FIELD_NUMBER = 4;
    public static final int CALL_ID_FIELD_NUMBER = 7;
    public static final CallEventMessage DEFAULT_INSTANCE;
    public static final int IMMUTABLE_DEVICE_INFO_FIELD_NUMBER = 6;
    public static final int LOG_SEQUENCE_FIELD_NUMBER = 1;
    public static final int MUTABLE_DEVICE_INFO_FIELD_NUMBER = 5;
    public static volatile InterfaceC55763Ro7 PARSER;
    public int bitField0_;
    public int callEvent_;
    public ImmutableDeviceInfoMessage immutableDeviceInfo_;
    public int logSequence_;
    public MutableDeviceInfoMessage mutableDeviceInfo_;
    public String callId_ = "";
    public String callEventName_ = "";
    public String callEventReason_ = "";
    public String callEventSubreason_ = "";

    static {
        CallEventMessage callEventMessage = new CallEventMessage();
        DEFAULT_INSTANCE = callEventMessage;
        AbstractC51181Om7.A08(callEventMessage, CallEventMessage.class);
    }

    public static C51197OmS newBuilder() {
        return (C51197OmS) DEFAULT_INSTANCE.A0A();
    }

    public static CallEventMessage parseFrom(ByteBuffer byteBuffer) {
        return (CallEventMessage) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002\f\u0003\u0208\u0004\u0208\u0005\t\u0006\t\u0007\u1208\u0000\b\u1208\u0001", new Object[]{"bitField0_", "logSequence_", "callEvent_", "callEventReason_", "callEventSubreason_", "mutableDeviceInfo_", "immutableDeviceInfo_", "callId_", "callEventName_"});
            case NEW_MUTABLE_INSTANCE:
                return new CallEventMessage();
            case NEW_BUILDER:
                return new C51197OmS();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallEventMessage.class) {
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
