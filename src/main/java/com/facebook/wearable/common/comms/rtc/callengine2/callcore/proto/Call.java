package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C51303Opu;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class Call extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CONNECTION_SESSION_ID_FIELD_NUMBER = 15;
    public static final Call DEFAULT_INSTANCE;
    public static final int DISCONNECT_STATE_FIELD_NUMBER = 12;
    public static final int END_CALL_REQUEST_FIELD_NUMBER = 11;
    public static final int HOST_DEVICE_ID_FIELD_NUMBER = 14;
    public static final int ID_FIELD_NUMBER = 2;
    public static final int INCOMING_CALL_DECISION_FIELD_NUMBER = 8;
    public static final int INTENT_FIELD_NUMBER = 5;
    public static final int IN_CALL_STATE_FIELD_NUMBER = 9;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 10;
    public static final int REMOTE_ID_FIELD_NUMBER = 3;
    public static final int ROLE_FIELD_NUMBER = 4;
    public static final int SERVICE_FIELD_NUMBER = 1;
    public static final int START_TIMESTAMP_MS_FIELD_NUMBER = 13;
    public static final int STATE_FIELD_NUMBER = 7;
    public static final int THREAD_INFO_FIELD_NUMBER = 6;
    public int bitField0_;
    public DisconnectIntent disconnectState_;
    public DisconnectIntent endCallRequest_;
    public int hostDeviceId_;
    public int inCallState_;
    public int incomingCallDecision_;
    public CallIntent intent_;
    public int role_;
    public int service_;
    public long startTimestampMs_;
    public int state_;
    public ThreadInfo threadInfo_;
    public String id_ = "";
    public String remoteId_ = "";
    public InterfaceC56206RyA participants_ = C51191OmJ.A02;
    public String connectionSessionId_ = "";

    static {
        Call call = new Call();
        DEFAULT_INSTANCE = call;
        AbstractC51181Om7.A08(call, Call.class);
    }

    public static C51303Opu newBuilder() {
        return (C51303Opu) DEFAULT_INSTANCE.A0A();
    }

    public static Call parseFrom(ByteBuffer byteBuffer) {
        return (Call) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0001\u0000\u0001\f\u0002\u0208\u0003\u1208\u0000\u0004\f\u0005\t\u0006\t\u0007\f\b\f\t\f\n\u001b\u000b\t\f\t\r\u1005\u0001\u000e\u1004\u0002\u000f\u1208\u0003", new Object[]{"bitField0_", "service_", "id_", "remoteId_", "role_", "intent_", "threadInfo_", "state_", "incomingCallDecision_", "inCallState_", "participants_", Participant.class, "endCallRequest_", "disconnectState_", "startTimestampMs_", "hostDeviceId_", "connectionSessionId_"});
            case NEW_MUTABLE_INSTANCE:
                return new Call();
            case NEW_BUILDER:
                return new C51303Opu();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (Call.class) {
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
