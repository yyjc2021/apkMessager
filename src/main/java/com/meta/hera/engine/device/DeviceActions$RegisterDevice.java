package com.meta.hera.engine.device;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51236Onz;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class DeviceActions$RegisterDevice extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final DeviceActions$RegisterDevice DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 1;
    public static final int IS_HEARTBEAT_FIELD_NUMBER = 2;
    public static volatile InterfaceC55763Ro7 PARSER;
    public Device device_;
    public boolean isHeartbeat_;

    static {
        DeviceActions$RegisterDevice deviceActions$RegisterDevice = new DeviceActions$RegisterDevice();
        DEFAULT_INSTANCE = deviceActions$RegisterDevice;
        AbstractC51181Om7.A08(deviceActions$RegisterDevice, DeviceActions$RegisterDevice.class);
    }

    public static C51236Onz newBuilder() {
        return (C51236Onz) DEFAULT_INSTANCE.A0A();
    }

    public static DeviceActions$RegisterDevice parseFrom(ByteBuffer byteBuffer) {
        return (DeviceActions$RegisterDevice) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u0007", new Object[]{"device_", "isHeartbeat_"});
            case NEW_MUTABLE_INSTANCE:
                return new DeviceActions$RegisterDevice();
            case NEW_BUILDER:
                return new C51236Onz();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (DeviceActions$RegisterDevice.class) {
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
