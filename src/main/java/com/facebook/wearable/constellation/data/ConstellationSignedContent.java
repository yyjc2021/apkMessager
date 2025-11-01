package com.facebook.wearable.constellation.data;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PUN;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class ConstellationSignedContent extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CONTENT_FIELD_NUMBER = 3;
    public static final ConstellationSignedContent DEFAULT_INSTANCE;
    public static final int HMAC_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int SERVER_ENCODED_FIELD_NUMBER = 6;
    public static final int SERVER_HMAC_FIELD_NUMBER = 5;
    public static final int SERVER_SIGNATURE_FIELD_NUMBER = 4;
    public static final int SIGNATURE_FIELD_NUMBER = 1;
    public AbstractC51192OmL content_;
    public Object serverSignatureType_;
    public AbstractC51192OmL serverSignature_;
    public Object signatureType_;
    public AbstractC51192OmL signature_;
    public int signatureTypeCase_ = 0;
    public int serverSignatureTypeCase_ = 0;

    static {
        ConstellationSignedContent constellationSignedContent = new ConstellationSignedContent();
        DEFAULT_INSTANCE = constellationSignedContent;
        AbstractC51181Om7.A08(constellationSignedContent, ConstellationSignedContent.class);
    }

    public ConstellationSignedContent() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.signature_ = abstractC51192OmL;
        this.content_ = abstractC51192OmL;
        this.serverSignature_ = abstractC51192OmL;
    }

    public static PUN newBuilder() {
        return (PUN) DEFAULT_INSTANCE.A0A();
    }

    public static ConstellationSignedContent parseFrom(ByteBuffer byteBuffer) {
        return (ConstellationSignedContent) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0006\u0002\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002?\u0000\u0003\n\u0004\n\u0005?\u0001\u0006?\u0001", new Object[]{"signatureType_", "signatureTypeCase_", "serverSignatureType_", "serverSignatureTypeCase_", "signature_", "content_", "serverSignature_"});
            case NEW_MUTABLE_INSTANCE:
                return new ConstellationSignedContent();
            case NEW_BUILDER:
                return new PUN();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (ConstellationSignedContent.class) {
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
