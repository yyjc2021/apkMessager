package com.meta.warp.core.api.engine.codecavatar;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52081PVd;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CodecAvatarCallState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CALL_ID_FIELD_NUMBER = 1;
    public static final int CODEC_AVATAR_AVAILABLE_FIELD_NUMBER = 2;
    public static final int CODEC_AVATAR_ON_DESIRED_FIELD_NUMBER = 3;
    public static final int CODEC_AVATAR_PREVIEW_VIDEO_URI_FIELD_NUMBER = 5;
    public static final int CODEC_AVATAR_STREAM_STATE_FIELD_NUMBER = 4;
    public static final CodecAvatarCallState DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER;
    public int bitField0_;
    public boolean codecAvatarAvailable_;
    public boolean codecAvatarOnDesired_;
    public int codecAvatarStreamState_;
    public String callId_ = "";
    public String codecAvatarPreviewVideoUri_ = "";

    static {
        CodecAvatarCallState codecAvatarCallState = new CodecAvatarCallState();
        DEFAULT_INSTANCE = codecAvatarCallState;
        AbstractC51181Om7.A08(codecAvatarCallState, CodecAvatarCallState.class);
    }

    public static C52081PVd newBuilder() {
        return (C52081PVd) DEFAULT_INSTANCE.A0A();
    }

    public static CodecAvatarCallState parseFrom(ByteBuffer byteBuffer) {
        return (CodecAvatarCallState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0208\u0002\u0007\u0003\u0007\u0004\f\u0005\u1208\u0000", new Object[]{"bitField0_", "callId_", "codecAvatarAvailable_", "codecAvatarOnDesired_", "codecAvatarStreamState_", "codecAvatarPreviewVideoUri_"});
            case NEW_MUTABLE_INSTANCE:
                return new CodecAvatarCallState();
            case NEW_BUILDER:
                return new C52081PVd();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CodecAvatarCallState.class) {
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
