package com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C51267Ooz;
import p000X.C51302Opt;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CallIntent extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_TYPE_FIELD_NUMBER = 11;
    public static final CallIntent DEFAULT_INSTANCE;
    public static final int INTERACTION_ID_FIELD_NUMBER = 10;
    public static final int IS_GROUP_FIELD_NUMBER = 5;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 2;
    public static final int SELF_ID_FIELD_NUMBER = 1;
    public static final int START_FROM_ENGINE_FIELD_NUMBER = 8;
    public static final int START_WITH_VIDEO_FIELD_NUMBER = 3;
    public static final int THREAD_ID_FIELD_NUMBER = 7;
    public static final int THREAD_ID_TYPE_FIELD_NUMBER = 9;
    public static final int TRIGGER_FIELD_NUMBER = 6;
    public static final int USE_ENCRYPTION_FIELD_NUMBER = 4;
    public int bitField0_;
    public int callType_;
    public boolean isGroup_;
    public boolean startFromEngine_;
    public boolean startWithVideo_;
    public int threadIdType_;
    public boolean useEncryption_;
    public String selfId_ = "";
    public InterfaceC56206RyA participants_ = C51191OmJ.A02;
    public String threadId_ = "";
    public String trigger_ = "";
    public String interactionId_ = "";

    static {
        CallIntent callIntent = new CallIntent();
        DEFAULT_INSTANCE = callIntent;
        AbstractC51181Om7.A08(callIntent, CallIntent.class);
    }

    public static C51302Opt newBuilder() {
        return (C51302Opt) DEFAULT_INSTANCE.A0A();
    }

    public static CallIntent parseFrom(ByteBuffer byteBuffer) {
        return (CallIntent) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return new C51267Ooz(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001\u0208\u0002\u001b\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0208\u0007\u1208\u0000\b\u0007\t\u100c\u0001\n\u0208\u000b\f", new Object[]{"bitField0_", "selfId_", "participants_", Participant.class, "startWithVideo_", "useEncryption_", "isGroup_", "trigger_", "threadId_", "startFromEngine_", "threadIdType_", "interactionId_", "callType_"});
            case NEW_MUTABLE_INSTANCE:
                return new CallIntent();
            case NEW_BUILDER:
                return new C51302Opt();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CallIntent.class) {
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
