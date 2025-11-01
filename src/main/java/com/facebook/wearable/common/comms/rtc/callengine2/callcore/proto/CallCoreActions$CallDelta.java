package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C51267Ooz;
import p000X.C51295Opi;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallCoreActions$CallDelta extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CONNECTION_SESSION_ID_FIELD_NUMBER = 12;
    public static final CallCoreActions$CallDelta DEFAULT_INSTANCE;
    public static final int DISCONNECT_STATE_FIELD_NUMBER = 9;
    public static final int END_CALL_REQUEST_FIELD_NUMBER = 8;
    public static final int HAS_PARTICIPANTS_FIELD_NUMBER = 11;
    public static final int HOST_DEVICE_ID_FIELD_NUMBER = 13;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INCOMING_CALL_DECISION_FIELD_NUMBER = 7;
    public static final int IN_CALL_STATE_FIELD_NUMBER = 6;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 5;
    public static final int REMOTE_ID_FIELD_NUMBER = 2;
    public static final int START_WITH_VIDEO_FIELD_NUMBER = 10;
    public static final int STATE_FIELD_NUMBER = 4;
    public static final int THREAD_INFO_FIELD_NUMBER = 3;
    public int bitField0_;
    public DisconnectIntent disconnectState_;
    public DisconnectIntent endCallRequest_;
    public boolean hasParticipants_;
    public int hostDeviceId_;
    public int inCallState_;
    public int incomingCallDecision_;
    public boolean startWithVideo_;
    public int state_;
    public ThreadInfo threadInfo_;
    public String id_ = "";
    public String remoteId_ = "";
    public InterfaceC56206RyA participants_ = C51191OmJ.A02;
    public String connectionSessionId_ = "";

    static {
        CallCoreActions$CallDelta callCoreActions$CallDelta = new CallCoreActions$CallDelta();
        DEFAULT_INSTANCE = callCoreActions$CallDelta;
        AbstractC51181Om7.A08(callCoreActions$CallDelta, CallCoreActions$CallDelta.class);
    }

    public static C51295Opi newBuilder() {
        return (C51295Opi) DEFAULT_INSTANCE.A0A();
    }

    public static CallCoreActions$CallDelta parseFrom(ByteBuffer byteBuffer) {
        return (CallCoreActions$CallDelta) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return new C51267Ooz(DEFAULT_INSTANCE, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001\u0208\u0002\u1208\u0000\u0003\u1009\u0001\u0004\u100c\u0002\u0005\u001b\u0006\u100c\u0003\u0007\u100c\u0004\b\u1009\u0005\t\u1009\u0006\n\u1007\u0007\u000b\u0007\f\u1208\b\r\u1004\t", new Object[]{"bitField0_", "id_", "remoteId_", "threadInfo_", "state_", "participants_", Participant.class, "inCallState_", "incomingCallDecision_", "endCallRequest_", "disconnectState_", "startWithVideo_", "hasParticipants_", "connectionSessionId_", "hostDeviceId_"});
            case NEW_MUTABLE_INSTANCE:
                return new CallCoreActions$CallDelta();
            case NEW_BUILDER:
                return new C51295Opi();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallCoreActions$CallDelta.class) {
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
