package com.meta.hera.engine.device;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51232Ons;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class PhonePeripheralState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final PhonePeripheralState DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int PHONE_APPLICATION_LIFECYCLE_STATE_FIELD_NUMBER = 1;
    public static final int PHONE_APP_HAS_MULTIPLE_BUILDS_FIELD_NUMBER = 4;
    public static final int PHONE_AUDIO_PERMISSION_STATE_FIELD_NUMBER = 3;
    public static final int PHONE_BLUETOOTH_PERMISSION_STATE_FIELD_NUMBER = 6;
    public static final int PHONE_CAMERA_PERMISSION_STATE_FIELD_NUMBER = 2;
    public static final int PHONE_OUTPUT_VOLUME_FIELD_NUMBER = 5;
    public int bitField0_;
    public boolean phoneAppHasMultipleBuilds_;
    public int phoneApplicationLifecycleState_;
    public int phoneAudioPermissionState_;
    public int phoneBluetoothPermissionState_;
    public int phoneCameraPermissionState_;
    public int phoneOutputVolume_;

    static {
        PhonePeripheralState phonePeripheralState = new PhonePeripheralState();
        DEFAULT_INSTANCE = phonePeripheralState;
        AbstractC51181Om7.A08(phonePeripheralState, PhonePeripheralState.class);
    }

    public static C51232Ons newBuilder() {
        return (C51232Ons) DEFAULT_INSTANCE.A0A();
    }

    public static PhonePeripheralState parseFrom(ByteBuffer byteBuffer) {
        return (PhonePeripheralState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u100c\u0000\u0002\u100c\u0001\u0003\u100c\u0002\u0004\u1007\u0004\u0005\u100b\u0005\u0006\u100c\u0003", new Object[]{"bitField0_", "phoneApplicationLifecycleState_", "phoneCameraPermissionState_", "phoneAudioPermissionState_", "phoneAppHasMultipleBuilds_", "phoneOutputVolume_", "phoneBluetoothPermissionState_"});
            case NEW_MUTABLE_INSTANCE:
                return new PhonePeripheralState();
            case NEW_BUILDER:
                return new C51232Ons();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (PhonePeripheralState.class) {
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
