package com.facebook.wearable.constellation.data;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52054PUc;
import p000X.C52055PUd;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class PeerMapping extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final PeerMapping DEFAULT_INSTANCE;
    public static final int LOCAL_PEER_UUID_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 1;
    public AbstractC51192OmL localPeerUuid_ = AbstractC51192OmL.A00;
    public PublicKey publicKey_;

    public final class PublicKey extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final PublicKey DEFAULT_INSTANCE;
        public static final int ELLIPTIC_CURVE_FIELD_NUMBER = 2;
        public static final int KEY_FIELD_NUMBER = 1;
        public static volatile InterfaceC55763Ro7 PARSER;
        public Object keyType_;
        public int keyTypeCase_ = 0;
        public AbstractC51192OmL key_ = AbstractC51192OmL.A00;

        static {
            PublicKey publicKey = new PublicKey();
            DEFAULT_INSTANCE = publicKey;
            AbstractC51181Om7.A08(publicKey, PublicKey.class);
        }

        public static C52055PUd newBuilder() {
            return (C52055PUd) DEFAULT_INSTANCE.A0A();
        }

        public static PublicKey parseFrom(ByteBuffer byteBuffer) {
            return (PublicKey) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002?\u0000", new Object[]{"keyType_", "keyTypeCase_", "key_"});
                case NEW_MUTABLE_INSTANCE:
                    return new PublicKey();
                case NEW_BUILDER:
                    return new C52055PUd();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (PublicKey.class) {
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

    static {
        PeerMapping peerMapping = new PeerMapping();
        DEFAULT_INSTANCE = peerMapping;
        AbstractC51181Om7.A08(peerMapping, PeerMapping.class);
    }

    public static C52054PUc newBuilder() {
        return (C52054PUc) DEFAULT_INSTANCE.A0A();
    }

    public static PeerMapping parseFrom(ByteBuffer byteBuffer) {
        return (PeerMapping) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\n", new Object[]{"publicKey_", "localPeerUuid_"});
            case NEW_MUTABLE_INSTANCE:
                return new PeerMapping();
            case NEW_BUILDER:
                return new C52054PUc();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (PeerMapping.class) {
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
