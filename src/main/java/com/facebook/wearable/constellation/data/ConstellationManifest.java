package com.facebook.wearable.constellation.data;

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
import p000X.PUE;
import p000X.PUF;
import p000X.PUG;
import p000X.PUH;
import p000X.PUI;
import p000X.PUJ;
import p000X.PUK;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class ConstellationManifest extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int APP_LIST_FIELD_NUMBER = 6;
    public static final ConstellationManifest DEFAULT_INSTANCE;
    public static final int DEVICE_LIST_FIELD_NUMBER = 5;
    public static final int ENCRYPTED_CONTENT_KEY_FIELD_NUMBER = 4;
    public static final int FORMAT_VERSION_FIELD_NUMBER = 7;
    public static final int KEYS_FIELD_NUMBER = 3;
    public static final int KEY_SALT_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    public EncryptedData appList_;
    public EncryptedData deviceList_;
    public PublicKey encryptedContentKey_;
    public long formatVersion_;
    public AbstractC51192OmL keySalt_ = AbstractC51192OmL.A00;
    public InterfaceC56206RyA keys_ = C51191OmJ.A02;
    public long version_;

    public final class App extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int BUNDLE_ID_FIELD_NUMBER = 3;
        public static final App DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        public static final int NAME_FIELD_NUMBER = 2;
        public static volatile InterfaceC55763Ro7 PARSER = null;
        public static final int SERVICE_UUID_FIELD_NUMBER = 4;
        public PublicKey key_;
        public String name_ = "";
        public String bundleId_ = "";
        public AbstractC51192OmL serviceUuid_ = AbstractC51192OmL.A00;

        static {
            App app = new App();
            DEFAULT_INSTANCE = app;
            AbstractC51181Om7.A08(app, App.class);
        }

        public static PUE newBuilder() {
            return (PUE) DEFAULT_INSTANCE.A0A();
        }

        public static App parseFrom(ByteBuffer byteBuffer) {
            return (App) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\u0208\u0003\u0208\u0004\n", new Object[]{"key_", "name_", "bundleId_", "serviceUuid_"});
                case NEW_MUTABLE_INSTANCE:
                    return new App();
                case NEW_BUILDER:
                    return new PUE();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (App.class) {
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

    public final class AppList extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int APPS_FIELD_NUMBER = 1;
        public static final AppList DEFAULT_INSTANCE;
        public static volatile InterfaceC55763Ro7 PARSER;
        public InterfaceC56206RyA apps_ = C51191OmJ.A02;

        static {
            AppList appList = new AppList();
            DEFAULT_INSTANCE = appList;
            AbstractC51181Om7.A08(appList, AppList.class);
        }

        public static PUF newBuilder() {
            return (PUF) DEFAULT_INSTANCE.A0A();
        }

        public static AppList parseFrom(ByteBuffer byteBuffer) {
            return (AppList) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"apps_", App.class});
                case NEW_MUTABLE_INSTANCE:
                    return new AppList();
                case NEW_BUILDER:
                    return new PUF();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (AppList.class) {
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

    public final class Device extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int ADDITIONAL_SCOPES_FIELD_NUMBER = 6;
        public static final int AIRSHIELD_PSM_FIELD_NUMBER = 3;
        public static final int BLE_ADDRESS_FIELD_NUMBER = 5;
        public static final int BTC_MAC_ADDRESS_FIELD_NUMBER = 4;
        public static final Device DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        public static volatile InterfaceC55763Ro7 PARSER = null;
        public static final int VENDOR_DATA_FIELD_NUMBER = 2;
        public long additionalScopes_;
        public int airshieldPsm_;
        public PublicKey key_;
        public AbstractC51192OmL vendorData_ = AbstractC51192OmL.A00;
        public String btcMacAddress_ = "";
        public String bleAddress_ = "";

        static {
            Device device = new Device();
            DEFAULT_INSTANCE = device;
            AbstractC51181Om7.A08(device, Device.class);
        }

        public static PUH newBuilder() {
            return (PUH) DEFAULT_INSTANCE.A0A();
        }

        public static Device parseFrom(ByteBuffer byteBuffer) {
            return (Device) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\t\u0002\n\u0003\u000b\u0004\u0208\u0005\u0208\u0006\u0003", new Object[]{"key_", "vendorData_", "airshieldPsm_", "btcMacAddress_", "bleAddress_", "additionalScopes_"});
                case NEW_MUTABLE_INSTANCE:
                    return new Device();
                case NEW_BUILDER:
                    return new PUH();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (Device.class) {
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

    public final class DeviceList extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int CONSTELLATION_GROUP_ID_FIELD_NUMBER = 2;
        public static final DeviceList DEFAULT_INSTANCE;
        public static final int DEVICES_FIELD_NUMBER = 1;
        public static volatile InterfaceC55763Ro7 PARSER;
        public InterfaceC56206RyA devices_ = C51191OmJ.A02;
        public AbstractC51192OmL constellationGroupId_ = AbstractC51192OmL.A00;

        static {
            DeviceList deviceList = new DeviceList();
            DEFAULT_INSTANCE = deviceList;
            AbstractC51181Om7.A08(deviceList, DeviceList.class);
        }

        public static PUI newBuilder() {
            return (PUI) DEFAULT_INSTANCE.A0A();
        }

        public static DeviceList parseFrom(ByteBuffer byteBuffer) {
            return (DeviceList) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\n", new Object[]{"devices_", Device.class, "constellationGroupId_"});
                case NEW_MUTABLE_INSTANCE:
                    return new DeviceList();
                case NEW_BUILDER:
                    return new PUI();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (DeviceList.class) {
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

    public final class EncryptedData extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final int CIPHERTEXT_FIELD_NUMBER = 2;
        public static final EncryptedData DEFAULT_INSTANCE;
        public static final int IV_FIELD_NUMBER = 1;
        public static final int KEY_TAG_FIELD_NUMBER = 3;
        public static volatile InterfaceC55763Ro7 PARSER;
        public AbstractC51192OmL ciphertext_;
        public AbstractC51192OmL iv_;
        public AbstractC51192OmL keyTag_;

        static {
            EncryptedData encryptedData = new EncryptedData();
            DEFAULT_INSTANCE = encryptedData;
            AbstractC51181Om7.A08(encryptedData, EncryptedData.class);
        }

        public EncryptedData() {
            AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
            this.iv_ = abstractC51192OmL;
            this.ciphertext_ = abstractC51192OmL;
            this.keyTag_ = abstractC51192OmL;
        }

        public static PUJ newBuilder() {
            return (PUJ) DEFAULT_INSTANCE.A0A();
        }

        public static EncryptedData parseFrom(ByteBuffer byteBuffer) {
            return (EncryptedData) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n", new Object[]{"iv_", "ciphertext_", "keyTag_"});
                case NEW_MUTABLE_INSTANCE:
                    return new EncryptedData();
                case NEW_BUILDER:
                    return new PUJ();
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                    if (interfaceC55763Ro7 != null) {
                        return interfaceC55763Ro7;
                    }
                    synchronized (EncryptedData.class) {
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

    public final class PublicKey extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
        public static final PublicKey DEFAULT_INSTANCE;
        public static final int ELLIPTIC_CURVE_FIELD_NUMBER = 2;
        public static volatile InterfaceC55763Ro7 PARSER = null;
        public static final int PUBLIC_KEY_FIELD_NUMBER = 1;
        public Object keyType_;
        public int keyTypeCase_ = 0;
        public AbstractC51192OmL publicKey_ = AbstractC51192OmL.A00;

        static {
            PublicKey publicKey = new PublicKey();
            DEFAULT_INSTANCE = publicKey;
            AbstractC51181Om7.A08(publicKey, PublicKey.class);
        }

        public static PUK newBuilder() {
            return (PUK) DEFAULT_INSTANCE.A0A();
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
                    return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002?\u0000", new Object[]{"keyType_", "keyTypeCase_", "publicKey_"});
                case NEW_MUTABLE_INSTANCE:
                    return new PublicKey();
                case NEW_BUILDER:
                    return new PUK();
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
        ConstellationManifest constellationManifest = new ConstellationManifest();
        DEFAULT_INSTANCE = constellationManifest;
        AbstractC51181Om7.A08(constellationManifest, ConstellationManifest.class);
    }

    public static PUG newBuilder() {
        return (PUG) DEFAULT_INSTANCE.A0A();
    }

    public static ConstellationManifest parseFrom(ByteBuffer byteBuffer) {
        return (ConstellationManifest) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0003\u0002\n\u0003\u001b\u0004\t\u0005\t\u0006\t\u0007\u0003", new Object[]{"version_", "keySalt_", "keys_", EncryptedData.class, "encryptedContentKey_", "deviceList_", "appList_", "formatVersion_"});
            case NEW_MUTABLE_INSTANCE:
                return new ConstellationManifest();
            case NEW_BUILDER:
                return new PUG();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (ConstellationManifest.class) {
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
