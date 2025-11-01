package com.oculus.atc;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52120PWq;
import p000X.C52121PWr;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class WifiDirectNetworkInfo extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ADDRESSES_FIELD_NUMBER = 2;
    public static final int CREDENTIALS_FIELD_NUMBER = 3;
    public static final WifiDirectNetworkInfo DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PORT_NUMBER_FIELD_NUMBER = 4;
    public static final int STATUS_FIELD_NUMBER = 1;
    public InterfaceC56206RyA addresses_ = C51191OmJ.A02;
    public Credentials credentials_;
    public int portNumber_;
    public int status_;

    public final class Credentials extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final Credentials DEFAULT_INSTANCE;
        public static final int NETWORKNAME_FIELD_NUMBER = 1;
        public static volatile InterfaceC55763Ro7 PARSER = null;
        public static final int PASSPHRASE_FIELD_NUMBER = 2;
        public String networkName_ = "";
        public String passphrase_ = "";

        static {
            Credentials credentials = new Credentials();
            DEFAULT_INSTANCE = credentials;
            AbstractC51181Om7.A08(credentials, Credentials.class);
        }

        public static C52121PWr newBuilder() {
            return (C52121PWr) DEFAULT_INSTANCE.A0A();
        }

        public static Credentials parseFrom(ByteBuffer byteBuffer) {
            return (Credentials) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208", new Object[]{"networkName_", "passphrase_"});
                case NEW_MUTABLE_INSTANCE:
                    return new Credentials();
                case NEW_BUILDER:
                    return new C52121PWr();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (Credentials.class) {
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
        WifiDirectNetworkInfo wifiDirectNetworkInfo = new WifiDirectNetworkInfo();
        DEFAULT_INSTANCE = wifiDirectNetworkInfo;
        AbstractC51181Om7.A08(wifiDirectNetworkInfo, WifiDirectNetworkInfo.class);
    }

    public static C52120PWq newBuilder() {
        return (C52120PWq) DEFAULT_INSTANCE.A0A();
    }

    public static WifiDirectNetworkInfo parseFrom(ByteBuffer byteBuffer) {
        return (WifiDirectNetworkInfo) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0002\u001b\u0003\t\u0004\u000b", new Object[]{"status_", "addresses_", NetworkAddress.class, "credentials_", "portNumber_"});
            case NEW_MUTABLE_INSTANCE:
                return new WifiDirectNetworkInfo();
            case NEW_BUILDER:
                return new C52120PWq();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (WifiDirectNetworkInfo.class) {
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
