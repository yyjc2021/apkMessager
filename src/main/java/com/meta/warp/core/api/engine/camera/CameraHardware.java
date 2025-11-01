package com.meta.warp.core.api.engine.camera;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.C51255Oof;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CameraHardware extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ACTIVATE_IN_BACKGROUND_CAPABILITY_FIELD_NUMBER = 3;
    public static final int CAMERA_ID_FIELD_NUMBER = 2;
    public static final CameraHardware DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 1;
    public static final int IS_HOST_FIELD_NUMBER = 4;
    public static volatile InterfaceC55763Ro7 PARSER;
    public boolean activateInBackgroundCapability_;
    public int bitField0_;
    public boolean isHost_;
    public String deviceId_ = "";
    public String cameraId_ = "";

    static {
        CameraHardware cameraHardware = new CameraHardware();
        DEFAULT_INSTANCE = cameraHardware;
        AbstractC51181Om7.A08(cameraHardware, CameraHardware.class);
    }

    public static C51255Oof newBuilder() {
        return (C51255Oof) DEFAULT_INSTANCE.A0A();
    }

    public static CameraHardware parseFrom(ByteBuffer byteBuffer) {
        return (CameraHardware) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u1007\u0000\u0004\u1007\u0001", new Object[]{"bitField0_", "deviceId_", "cameraId_", "activateInBackgroundCapability_", "isHost_"});
            case NEW_MUTABLE_INSTANCE:
                return new CameraHardware();
            case NEW_BUILDER:
                return new C51255Oof();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CameraHardware.class) {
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
