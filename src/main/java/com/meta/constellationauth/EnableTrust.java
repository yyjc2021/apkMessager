package com.meta.constellationauth;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PVC;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class EnableTrust extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CLIENT_VERSION_FIELD_NUMBER = 5;
    public static final EnableTrust DEFAULT_INSTANCE;
    public static final int KEY_HINT_FIELD_NUMBER = 4;
    public static final int KEY_TAG_FIELD_NUMBER = 1;
    public static final int MANIFEST_CAPABILITIES_FIELD_NUMBER = 7;
    public static final int MANIFEST_VERSION_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int SIGNATURE_FIELD_NUMBER = 2;
    public static final int SUBSCOPE_TYPE_FIELD_NUMBER = 6;
    public String clientVersion_;
    public AbstractC51192OmL keyHint_;
    public AbstractC51192OmL keyTag_;
    public ManifestCapabilities manifestCapabilities_;
    public long manifestVersion_;
    public AbstractC51192OmL signature_;
    public long subscopeType_;

    static {
        EnableTrust enableTrust = new EnableTrust();
        DEFAULT_INSTANCE = enableTrust;
        AbstractC51181Om7.A08(enableTrust, EnableTrust.class);
    }

    public EnableTrust() {
        AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
        this.keyTag_ = abstractC51192OmL;
        this.signature_ = abstractC51192OmL;
        this.keyHint_ = abstractC51192OmL;
        this.clientVersion_ = "";
    }

    public static PVC newBuilder() {
        return (PVC) DEFAULT_INSTANCE.A0A();
    }

    public static EnableTrust parseFrom(ByteBuffer byteBuffer) {
        return (EnableTrust) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0003\u0004\n\u0005\u0208\u0006\u0003\u0007\t", new Object[]{"keyTag_", "signature_", "manifestVersion_", "keyHint_", "clientVersion_", "subscopeType_", "manifestCapabilities_"});
            case NEW_MUTABLE_INSTANCE:
                return new EnableTrust();
            case NEW_BUILDER:
                return new PVC();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (EnableTrust.class) {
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
