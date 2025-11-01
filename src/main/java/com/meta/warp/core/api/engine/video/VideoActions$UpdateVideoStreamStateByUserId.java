package com.meta.warp.core.api.engine.video;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52084PVg;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class VideoActions$UpdateVideoStreamStateByUserId extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ARBITRARY_CALL_ID_FIELD_NUMBER = 1;
    public static final VideoActions$UpdateVideoStreamStateByUserId DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int USER_ID_FIELD_NUMBER = 2;
    public static final int VIDEO_STREAM_STATE_FIELD_NUMBER = 3;
    public String arbitraryCallId_ = "";
    public String userId_ = "";
    public int videoStreamState_;

    static {
        VideoActions$UpdateVideoStreamStateByUserId videoActions$UpdateVideoStreamStateByUserId = new VideoActions$UpdateVideoStreamStateByUserId();
        DEFAULT_INSTANCE = videoActions$UpdateVideoStreamStateByUserId;
        AbstractC51181Om7.A08(videoActions$UpdateVideoStreamStateByUserId, VideoActions$UpdateVideoStreamStateByUserId.class);
    }

    public static C52084PVg newBuilder() {
        return (C52084PVg) DEFAULT_INSTANCE.A0A();
    }

    public static VideoActions$UpdateVideoStreamStateByUserId parseFrom(ByteBuffer byteBuffer) {
        return (VideoActions$UpdateVideoStreamStateByUserId) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\f", new Object[]{"arbitraryCallId_", "userId_", "videoStreamState_"});
            case NEW_MUTABLE_INSTANCE:
                return new VideoActions$UpdateVideoStreamStateByUserId();
            case NEW_BUILDER:
                return new C52084PVg();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (VideoActions$UpdateVideoStreamStateByUserId.class) {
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
