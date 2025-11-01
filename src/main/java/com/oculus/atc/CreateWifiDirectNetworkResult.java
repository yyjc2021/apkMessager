package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PWF;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CreateWifiDirectNetworkResult extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ADDRESSES_FIELD_NUMBER = 3;
    public static final int CREDENTIALS_FIELD_NUMBER = 6;
    public static final CreateWifiDirectNetworkResult DEFAULT_INSTANCE;
    public static final int FREQ_FIELD_NUMBER = 5;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PORT_NUMBER_FIELD_NUMBER = 4;
    public static final int STATUS_FIELD_NUMBER = 1;
    public static final int UUID_FIELD_NUMBER = 2;
    public Credentials credentials_;
    public int freq_;
    public int portNumber_;
    public int status_;
    public AbstractC51192OmL uuid_ = AbstractC51192OmL.A00;
    public InterfaceC56206RyA addresses_ = C51191OmJ.A02;

    static {
        CreateWifiDirectNetworkResult createWifiDirectNetworkResult = new CreateWifiDirectNetworkResult();
        DEFAULT_INSTANCE = createWifiDirectNetworkResult;
        AbstractC51181Om7.A08(createWifiDirectNetworkResult, CreateWifiDirectNetworkResult.class);
    }

    public static PWF newBuilder() {
        return (PWF) DEFAULT_INSTANCE.A0A();
    }

    public static CreateWifiDirectNetworkResult parseFrom(ByteBuffer byteBuffer) {
        return (CreateWifiDirectNetworkResult) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\f\u0002\n\u0003\u001b\u0004\u000b\u0005\u000b\u0006\t", new Object[]{"status_", "uuid_", "addresses_", NetworkAddress.class, "portNumber_", "freq_", "credentials_"});
            case NEW_MUTABLE_INSTANCE:
                return new CreateWifiDirectNetworkResult();
            case NEW_BUILDER:
                return new PWF();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CreateWifiDirectNetworkResult.class) {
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
