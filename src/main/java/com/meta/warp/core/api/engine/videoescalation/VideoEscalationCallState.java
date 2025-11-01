package com.meta.warp.core.api.engine.videoescalation;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52090PVm;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class VideoEscalationCallState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_ID_FIELD_NUMBER = 1;
    public static final int CAMERA_EVER_ON_FIELD_NUMBER = 2;
    public static final int DECISION_FIELD_NUMBER = 4;
    public static final VideoEscalationCallState DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int STATE_FIELD_NUMBER = 3;
    public String callId_ = "";
    public boolean cameraEverOn_;
    public int decision_;
    public int state_;

    static {
        VideoEscalationCallState videoEscalationCallState = new VideoEscalationCallState();
        DEFAULT_INSTANCE = videoEscalationCallState;
        AbstractC51181Om7.A08(videoEscalationCallState, VideoEscalationCallState.class);
    }

    public static C52090PVm newBuilder() {
        return (C52090PVm) DEFAULT_INSTANCE.A0A();
    }

    public static VideoEscalationCallState parseFrom(ByteBuffer byteBuffer) {
        return (VideoEscalationCallState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u0007\u0003\f\u0004\f", new Object[]{"callId_", "cameraEverOn_", "state_", "decision_"});
            case NEW_MUTABLE_INSTANCE:
                return new VideoEscalationCallState();
            case NEW_BUILDER:
                return new C52090PVm();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (VideoEscalationCallState.class) {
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
