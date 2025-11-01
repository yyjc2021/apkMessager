package com.facebook.wearable.constellation.data;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AbstractC51192OmL;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51191OmJ;
import p000X.C51249OoU;
import p000X.C52052PUa;
import p000X.C52053PUb;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.InterfaceC56206RyA;
import p000X.PUY;
import p000X.PUZ;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class PeerIdentity extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final PeerIdentity DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PEER_IDENTITIES_FIELD_NUMBER = 1;
    public InterfaceC56206RyA peerIdentities_ = C51191OmJ.A02;

    public final class Bluetooth extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int BLE_IDENTITY_ADDR_FIELD_NUMBER = 1;
        public static final int BTC_ADDR_FIELD_NUMBER = 2;
        public static final Bluetooth DEFAULT_INSTANCE;
        public static volatile InterfaceC55763Ro7 PARSER;
        public BluetoothAddress bleIdentityAddr_;
        public BluetoothAddress btcAddr_;

        static {
            Bluetooth bluetooth = new Bluetooth();
            DEFAULT_INSTANCE = bluetooth;
            AbstractC51181Om7.A08(bluetooth, Bluetooth.class);
        }

        public static PUY newBuilder() {
            return (PUY) DEFAULT_INSTANCE.A0A();
        }

        public static Bluetooth parseFrom(ByteBuffer byteBuffer) {
            return (Bluetooth) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"bleIdentityAddr_", "btcAddr_"});
                case NEW_MUTABLE_INSTANCE:
                    return new Bluetooth();
                case NEW_BUILDER:
                    return new PUY();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (Bluetooth.class) {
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

    public final class BluetoothAddress extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int ADDRESS_FIELD_NUMBER = 2;
        public static final int ADDRESS_TYPE_FIELD_NUMBER = 1;
        public static final BluetoothAddress DEFAULT_INSTANCE;
        public static volatile InterfaceC55763Ro7 PARSER;
        public int addressType_;
        public AbstractC51192OmL address_ = AbstractC51192OmL.A00;

        static {
            BluetoothAddress bluetoothAddress = new BluetoothAddress();
            DEFAULT_INSTANCE = bluetoothAddress;
            AbstractC51181Om7.A08(bluetoothAddress, BluetoothAddress.class);
        }

        public static PUZ newBuilder() {
            return (PUZ) DEFAULT_INSTANCE.A0A();
        }

        public static BluetoothAddress parseFrom(ByteBuffer byteBuffer) {
            return (BluetoothAddress) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\n", new Object[]{"addressType_", "address_"});
                case NEW_MUTABLE_INSTANCE:
                    return new BluetoothAddress();
                case NEW_BUILDER:
                    return new PUZ();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (BluetoothAddress.class) {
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

    public final class Identity extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int BLUETOOTH_FIELD_NUMBER = 3;
        public static final Identity DEFAULT_INSTANCE;
        public static final int DEVICE_TYPE_FIELD_NUMBER = 2;
        public static volatile InterfaceC55763Ro7 PARSER = null;
        public static final int PUBLIC_KEY_FIELD_NUMBER = 1;
        public Bluetooth bluetooth_;
        public int deviceType_;
        public AbstractC51192OmL publicKey_ = AbstractC51192OmL.A00;

        static {
            Identity identity = new Identity();
            DEFAULT_INSTANCE = identity;
            AbstractC51181Om7.A08(identity, Identity.class);
        }

        public static C52053PUb newBuilder() {
            return (C52053PUb) DEFAULT_INSTANCE.A0A();
        }

        public static Identity parseFrom(ByteBuffer byteBuffer) {
            return (Identity) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u000b\u0003\t", new Object[]{"publicKey_", "deviceType_", "bluetooth_"});
                case NEW_MUTABLE_INSTANCE:
                    return new Identity();
                case NEW_BUILDER:
                    return new C52053PUb();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (Identity.class) {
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
        PeerIdentity peerIdentity = new PeerIdentity();
        DEFAULT_INSTANCE = peerIdentity;
        AbstractC51181Om7.A08(peerIdentity, PeerIdentity.class);
    }

    public static C52052PUa newBuilder() {
        return (C52052PUa) DEFAULT_INSTANCE.A0A();
    }

    public static PeerIdentity parseFrom(ByteBuffer byteBuffer) {
        return (PeerIdentity) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"peerIdentities_", Identity.class});
            case NEW_MUTABLE_INSTANCE:
                return new PeerIdentity();
            case NEW_BUILDER:
                return new C52052PUa();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (PeerIdentity.class) {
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
