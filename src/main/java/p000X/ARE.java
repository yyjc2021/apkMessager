package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* loaded from: classes5.dex */
public final class ARE implements Runnable {
    public static final String __redex_internal_original_name = "FbCameraPhysicalDeviceLifecycleWrapperV2$19";
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ InterfaceC22158Agm A01;

    public ARE(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A01 = interfaceC22158Agm;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.C9y();
    }
}
