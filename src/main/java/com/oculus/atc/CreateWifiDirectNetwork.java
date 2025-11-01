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
import p000X.PWE;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CreateWifiDirectNetwork extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int BANDWIDTH_FIELD_NUMBER = 8;
    public static final int BAND_FIELD_NUMBER = 1;
    public static final int CLIENT_ADDRESSES_FIELD_NUMBER = 5;
    public static final int CREDENTIALS_FIELD_NUMBER = 3;
    public static final CreateWifiDirectNetwork DEFAULT_INSTANCE;
    public static final int FREQUENCY_FIELD_NUMBER = 7;
    public static final int OWNER_ADDRESS_FIELD_NUMBER = 6;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int TIMEOUT_FIELD_NUMBER = 4;
    public static final int UUID_FIELD_NUMBER = 2;
    public int band_;
    public int bandwidth_;
    public Credentials credentials_;
    public int frequency_;
    public NetworkAddress ownerAddress_;
    public int timeout_;
    public AbstractC51192OmL uuid_ = AbstractC51192OmL.A00;
    public InterfaceC56206RyA clientAddresses_ = C51191OmJ.A02;

    static {
        CreateWifiDirectNetwork createWifiDirectNetwork = new CreateWifiDirectNetwork();
        DEFAULT_INSTANCE = createWifiDirectNetwork;
        AbstractC51181Om7.A08(createWifiDirectNetwork, CreateWifiDirectNetwork.class);
    }

    public static PWE newBuilder() {
        return (PWE) DEFAULT_INSTANCE.A0A();
    }

    public static CreateWifiDirectNetwork parseFrom(ByteBuffer byteBuffer) {
        return (CreateWifiDirectNetwork) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\f\u0002\n\u0003\t\u0004\u000b\u0005\u001b\u0006\t\u0007\u0004\b\f", new Object[]{"band_", "uuid_", "credentials_", "timeout_", "clientAddresses_", NetworkAddress.class, "ownerAddress_", "frequency_", "bandwidth_"});
            case NEW_MUTABLE_INSTANCE:
                return new CreateWifiDirectNetwork();
            case NEW_BUILDER:
                return new PWE();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CreateWifiDirectNetwork.class) {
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
