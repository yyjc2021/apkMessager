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
import p000X.PUS;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class IdentityProof extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final IdentityProof DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 2;
    public static final int KEY_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER;
    public AbstractC51192OmL hash_;
    public AbstractC51192OmL key_;

    static {
        IdentityProof identityProof = new IdentityProof();
        DEFAULT_INSTANCE = identityProof;
        AbstractC51181Om7.A08(identityProof, IdentityProof.class);
    }

    public IdentityProof() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.key_ = abstractC51192OmL;
        this.hash_ = abstractC51192OmL;
    }

    public static PUS newBuilder() {
        return (PUS) DEFAULT_INSTANCE.A0A();
    }

    public static IdentityProof parseFrom(ByteBuffer byteBuffer) {
        return (IdentityProof) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\n", new Object[]{"key_", "hash_"});
            case NEW_MUTABLE_INSTANCE:
                return new IdentityProof();
            case NEW_BUILDER:
                return new PUS();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (IdentityProof.class) {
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
