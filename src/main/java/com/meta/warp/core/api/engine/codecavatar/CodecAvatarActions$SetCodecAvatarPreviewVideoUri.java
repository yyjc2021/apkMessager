package com.meta.warp.core.api.engine.codecavatar;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52079PVb;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CodecAvatarActions$SetCodecAvatarPreviewVideoUri extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ARBITRARY_CALL_ID_FIELD_NUMBER = 1;
    public static final int CODEC_AVATAR_PREVIEW_VIDEO_URI_FIELD_NUMBER = 2;
    public static final CodecAvatarActions$SetCodecAvatarPreviewVideoUri DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER;
    public String arbitraryCallId_ = "";
    public String codecAvatarPreviewVideoUri_ = "";

    static {
        CodecAvatarActions$SetCodecAvatarPreviewVideoUri codecAvatarActions$SetCodecAvatarPreviewVideoUri = new CodecAvatarActions$SetCodecAvatarPreviewVideoUri();
        DEFAULT_INSTANCE = codecAvatarActions$SetCodecAvatarPreviewVideoUri;
        AbstractC51181Om7.A08(codecAvatarActions$SetCodecAvatarPreviewVideoUri, CodecAvatarActions$SetCodecAvatarPreviewVideoUri.class);
    }

    public static C52079PVb newBuilder() {
        return (C52079PVb) DEFAULT_INSTANCE.A0A();
    }

    public static CodecAvatarActions$SetCodecAvatarPreviewVideoUri parseFrom(ByteBuffer byteBuffer) {
        return (CodecAvatarActions$SetCodecAvatarPreviewVideoUri) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208", new Object[]{"arbitraryCallId_", "codecAvatarPreviewVideoUri_"});
            case NEW_MUTABLE_INSTANCE:
                return new CodecAvatarActions$SetCodecAvatarPreviewVideoUri();
            case NEW_BUILDER:
                return new C52079PVb();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CodecAvatarActions$SetCodecAvatarPreviewVideoUri.class) {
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
