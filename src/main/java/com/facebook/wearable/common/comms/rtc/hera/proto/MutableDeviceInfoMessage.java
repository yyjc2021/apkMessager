package com.facebook.wearable.common.comms.rtc.hera.proto;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C52050PTy;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class MutableDeviceInfoMessage extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ARCI_MEDIA_STREAM_SESSION_ID_FIELD_NUMBER = 8;
    public static final int ARCI_SESSION_ID_FIELD_NUMBER = 6;
    public static final int BATTERY_PERCENTAGE_FIELD_NUMBER = 1;
    public static final int CALL_DEVICE_STATE_FIELD_NUMBER = 2;
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 3;
    public static final MutableDeviceInfoMessage DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int ROLE_FIELD_NUMBER = 7;
    public static final int THERMAL_STATE_FIELD_NUMBER = 4;
    public static final int TIME_SYNC_FIELD_NUMBER = 5;
    public static final int UP_TIME_SYNC_FIELD_NUMBER = 9;
    public int batteryPercentage_;
    public int role_;
    public String callDeviceState_ = "";
    public String connectionType_ = "";
    public String thermalState_ = "";
    public String timeSync_ = "";
    public String arciSessionId_ = "";
    public String arciMediaStreamSessionId_ = "";
    public String upTimeSync_ = "";

    static {
        MutableDeviceInfoMessage mutableDeviceInfoMessage = new MutableDeviceInfoMessage();
        DEFAULT_INSTANCE = mutableDeviceInfoMessage;
        AbstractC51181Om7.A08(mutableDeviceInfoMessage, MutableDeviceInfoMessage.class);
    }

    public static C52050PTy newBuilder() {
        return (C52050PTy) DEFAULT_INSTANCE.A0A();
    }

    public static MutableDeviceInfoMessage parseFrom(ByteBuffer byteBuffer) {
        return (MutableDeviceInfoMessage) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u000b\u0002\u0208\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\f\b\u0208\t\u0208", new Object[]{"batteryPercentage_", "callDeviceState_", "connectionType_", "thermalState_", "timeSync_", "arciSessionId_", "role_", "arciMediaStreamSessionId_", "upTimeSync_"});
            case NEW_MUTABLE_INSTANCE:
                return new MutableDeviceInfoMessage();
            case NEW_BUILDER:
                return new C52050PTy();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (MutableDeviceInfoMessage.class) {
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
