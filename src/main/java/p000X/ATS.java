package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.common.CameraStateException;

/* loaded from: classes5.dex */
public final class ATS implements Runnable {
    public static final String __redex_internal_original_name = "FbCameraPhysicalDeviceLifecycleWrapperV2$20";
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ CameraStateException A01;
    public final /* synthetic */ InterfaceC21927Acl A02;

    public ATS(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, CameraStateException cameraStateException, InterfaceC21927Acl interfaceC21927Acl) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A02 = interfaceC21927Acl;
        this.A01 = cameraStateException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A02.Bsk(this.A01);
    }
}
