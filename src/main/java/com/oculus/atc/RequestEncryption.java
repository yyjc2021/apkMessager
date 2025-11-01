package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52105PWb;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class RequestEncryption extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int AIRSHIELDVERSION_FIELD_NUMBER = 7;
    public static final int CHALLENGE_FIELD_NUMBER = 2;
    public static final RequestEncryption DEFAULT_INSTANCE;
    public static final int ELLIPTICCURVE_FIELD_NUMBER = 3;
    public static final int KEYHINT_FIELD_NUMBER = 5;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PUBLICKEY_FIELD_NUMBER = 1;
    public static final int QUIRKS_FIELD_NUMBER = 6;
    public static final int SUPPORTEDPARAMETERS_FIELD_NUMBER = 4;
    public int airshieldVersion_;
    public AbstractC51192OmL challenge_;
    public InterfaceC56206RyA keyHint_;
    public int keyTypeCase_ = 0;
    public Object keyType_;
    public AbstractC51192OmL publicKey_;
    public int quirks_;
    public int supportedParameters_;

    static {
        RequestEncryption requestEncryption = new RequestEncryption();
        DEFAULT_INSTANCE = requestEncryption;
        AbstractC51181Om7.A08(requestEncryption, RequestEncryption.class);
    }

    public RequestEncryption() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.publicKey_ = abstractC51192OmL;
        this.challenge_ = abstractC51192OmL;
        this.keyHint_ = C51191OmJ.A02;
    }

    public static C52105PWb newBuilder() {
        return (C52105PWb) DEFAULT_INSTANCE.A0A();
    }

    public static RequestEncryption parseFrom(ByteBuffer byteBuffer) {
        return (RequestEncryption) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\n\u0002\n\u0003?\u0000\u0004\u000b\u0005\u001c\u0006\f\u0007\u000b", new Object[]{"keyType_", "keyTypeCase_", "publicKey_", "challenge_", "supportedParameters_", "keyHint_", "quirks_", "airshieldVersion_"});
            case NEW_MUTABLE_INSTANCE:
                return new RequestEncryption();
            case NEW_BUILDER:
                return new C52105PWb();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (RequestEncryption.class) {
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
