package com.meta.warp.core.api.engine.video;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C51267Ooz;
import p000X.C51296Opj;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class VideoCallState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_ID_FIELD_NUMBER = 1;
    public static final VideoCallState DEFAULT_INSTANCE;
    public static final int MITIGATED_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PARTICIPANT_STATES_FIELD_NUMBER = 2;
    public boolean mitigated_;
    public String callId_ = "";
    public InterfaceC56206RyA participantStates_ = C51191OmJ.A02;

    static {
        VideoCallState videoCallState = new VideoCallState();
        DEFAULT_INSTANCE = videoCallState;
        AbstractC51181Om7.A08(videoCallState, VideoCallState.class);
    }

    public static C51296Opj newBuilder() {
        return (C51296Opj) DEFAULT_INSTANCE.A0A();
    }

    public static VideoCallState parseFrom(ByteBuffer byteBuffer) {
        return (VideoCallState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return new C51267Ooz(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0208\u0002\u001b\u0003\u0007", new Object[]{"callId_", "participantStates_", VideoCallParticipantState.class, "mitigated_"});
            case NEW_MUTABLE_INSTANCE:
                return new VideoCallState();
            case NEW_BUILDER:
                return new C51296Opj();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (VideoCallState.class) {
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
