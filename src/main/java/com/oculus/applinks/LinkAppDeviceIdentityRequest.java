package com.oculus.applinks;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PW1;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class LinkAppDeviceIdentityRequest extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final LinkAppDeviceIdentityRequest DEFAULT_INSTANCE;
    public static final int NONCE_FIELD_NUMBER = 1;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int SERVICEUUID_FIELD_NUMBER = 2;
    public int nonce_;
    public AbstractC51192OmL serviceUUID_ = AbstractC51192OmL.A00;

    static {
        LinkAppDeviceIdentityRequest linkAppDeviceIdentityRequest = new LinkAppDeviceIdentityRequest();
        DEFAULT_INSTANCE = linkAppDeviceIdentityRequest;
        AbstractC51181Om7.A08(linkAppDeviceIdentityRequest, LinkAppDeviceIdentityRequest.class);
    }

    public static PW1 newBuilder() {
        return (PW1) DEFAULT_INSTANCE.A0A();
    }

    public static LinkAppDeviceIdentityRequest parseFrom(ByteBuffer byteBuffer) {
        return (LinkAppDeviceIdentityRequest) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"nonce_", "serviceUUID_"});
            case NEW_MUTABLE_INSTANCE:
                return new LinkAppDeviceIdentityRequest();
            case NEW_BUILDER:
                return new PW1();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (LinkAppDeviceIdentityRequest.class) {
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
