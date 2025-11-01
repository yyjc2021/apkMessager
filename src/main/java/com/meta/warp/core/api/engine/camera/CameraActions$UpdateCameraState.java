package com.meta.warp.core.api.engine.camera;

import java.nio.ByteBuffer;
import p000X.AbstractC51180Om6;
import p000X.AbstractC51181Om7;
import p000X.AnonymousClass001;
import p000X.C51185OmD;
import p000X.C51249OoU;
import p000X.InterfaceC55762Ro6;
import p000X.InterfaceC55763Ro7;
import p000X.PVX;
import p000X.PdU;

/* loaded from: classes10.dex */
public final class CameraActions$UpdateCameraState extends AbstractC51181Om7 implements InterfaceC55762Ro6 {
    public static final int ARBITRARY_CALL_ID_FIELD_NUMBER = 1;
    public static final int CAMERA_BLOCKED_BY_MITIGATION_FIELD_NUMBER = 3;
    public static final int CAMERA_BLOCKED_BY_SCREENSHARE_FIELD_NUMBER = 4;
    public static final CameraActions$UpdateCameraState DEFAULT_INSTANCE;
    public static volatile InterfaceC55763Ro7 PARSER = null;
    public static final int STATE_FIELD_NUMBER = 2;
    public String arbitraryCallId_ = "";
    public int bitField0_;
    public boolean cameraBlockedByMitigation_;
    public boolean cameraBlockedByScreenshare_;
    public int state_;

    static {
        CameraActions$UpdateCameraState cameraActions$UpdateCameraState = new CameraActions$UpdateCameraState();
        DEFAULT_INSTANCE = cameraActions$UpdateCameraState;
        AbstractC51181Om7.A08(cameraActions$UpdateCameraState, CameraActions$UpdateCameraState.class);
    }

    public static PVX newBuilder() {
        return (PVX) DEFAULT_INSTANCE.A0A();
    }

    public static CameraActions$UpdateCameraState parseFrom(ByteBuffer byteBuffer) {
        return (CameraActions$UpdateCameraState) AbstractC51181Om7.A04(DEFAULT_INSTANCE, byteBuffer);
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
                return AbstractC51180Om6.A01(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u100c\u0000\u0003\u1007\u0001\u0004\u1007\u0002", new Object[]{"bitField0_", "arbitraryCallId_", "state_", "cameraBlockedByMitigation_", "cameraBlockedByScreenshare_"});
            case NEW_MUTABLE_INSTANCE:
                return new CameraActions$UpdateCameraState();
            case NEW_BUILDER:
                return new PVX();
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                InterfaceC55763Ro7 interfaceC55763Ro7 = PARSER;
                if (interfaceC55763Ro7 != null) {
                    return interfaceC55763Ro7;
                }
                synchronized (CameraActions$UpdateCameraState.class) {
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
