package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52043PTr;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class ImmutableDeviceInfoMessage extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int APP_BUILD_NUMBER_FIELD_NUMBER = 1;
    public static final int APP_PACKAGE_FIELD_NUMBER = 3;
    public static final int APP_VERSION_FIELD_NUMBER = 2;
    public static final int CALL_ENGINE_VERSION_FIELD_NUMBER = 4;
    public static final ImmutableDeviceInfoMessage DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 5;
    public static final int DEVICE_SERIAL_FIELD_NUMBER = 6;
    public static final int DEVICE_TYPE_FIELD_NUMBER = 7;
    public static final int IS_E2E_TEST_FIELD_NUMBER = 8;
    public static final int OS_BUILD_FLAVOR_FIELD_NUMBER = 10;
    public static final int OS_BUILD_NUM_FIELD_NUMBER = 9;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int SOC_VERSION_FIELD_NUMBER = 12;
    public int callEngineVersion_;
    public boolean isE2ETest_;
    public String appBuildNumber_ = "";
    public String appVersion_ = "";
    public String appPackage_ = "";
    public String deviceId_ = "";
    public String deviceSerial_ = "";
    public String deviceType_ = "";
    public String osBuildNum_ = "";
    public String osBuildFlavor_ = "";
    public String socVersion_ = "";

    static {
        ImmutableDeviceInfoMessage immutableDeviceInfoMessage = new ImmutableDeviceInfoMessage();
        DEFAULT_INSTANCE = immutableDeviceInfoMessage;
        AbstractC51181Om7.A08(immutableDeviceInfoMessage, ImmutableDeviceInfoMessage.class);
    }

    public static C52043PTr newBuilder() {
        return (C52043PTr) DEFAULT_INSTANCE.A0A();
    }

    public static ImmutableDeviceInfoMessage parseFrom(ByteBuffer byteBuffer) {
        return (ImmutableDeviceInfoMessage) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\f\u000b\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u0208\u0004\u000b\u0005\u0208\u0006\u0208\u0007\u0208\b\u0007\t\u0208\n\u0208\f\u0208", new Object[]{"appBuildNumber_", "appVersion_", "appPackage_", "callEngineVersion_", "deviceId_", "deviceSerial_", "deviceType_", "isE2ETest_", "osBuildNum_", "osBuildFlavor_", "socVersion_"});
            case NEW_MUTABLE_INSTANCE:
                return new ImmutableDeviceInfoMessage();
            case NEW_BUILDER:
                return new C52043PTr();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (ImmutableDeviceInfoMessage.class) {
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
