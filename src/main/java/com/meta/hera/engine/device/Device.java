package com.meta.hera.engine.device;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51231Onr;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class Device extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 10;
    public static final Device DEFAULT_INSTANCE;
    public static final int DEVICE_PERIPHERAL_STATE_FIELD_NUMBER = 6;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IN_NAPPING_FIELD_NUMBER = 9;
    public static final int LAST_HEARTBEAT_TIMESTAMP_MS_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 3;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PHONE_PERIPHERAL_STATE_FIELD_NUMBER = 7;
    public static final int ROLE_FIELD_NUMBER = 2;
    public static final int STATUS_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 8;
    public int bitField0_;
    public int connectionType_;
    public boolean inNapping_;
    public long lastHeartbeatTimestampMs_;
    public Object peripheralState_;
    public int role_;
    public int status_;
    public int type_;
    public int peripheralStateCase_ = 0;
    public String id_ = "";
    public String name_ = "";

    static {
        Device device = new Device();
        DEFAULT_INSTANCE = device;
        AbstractC51181Om7.A08(device, Device.class);
    }

    public static C51231Onr newBuilder() {
        return (C51231Onr) DEFAULT_INSTANCE.A0A();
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\n\u0001\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u0208\u0002\f\u0003\u1208\u0000\u0004\f\u0005\u0003\u0006<\u0000\u0007<\u0000\b\f\t\u0007\n\f", new Object[]{"peripheralState_", "peripheralStateCase_", "bitField0_", "id_", "role_", "name_", "status_", "lastHeartbeatTimestampMs_", DevicePeripheralState.class, PhonePeripheralState.class, "type_", "inNapping_", "connectionType_"});
            case NEW_MUTABLE_INSTANCE:
                return new Device();
            case NEW_BUILDER:
                return new C51231Onr();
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
