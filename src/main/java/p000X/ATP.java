package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* loaded from: classes5.dex */
public final class ATP implements Runnable {
    public static final String __redex_internal_original_name = "FbCameraPhysicalDeviceLifecycleWrapperV2$16";
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ InterfaceC22158Agm A01;
    public final /* synthetic */ boolean A02;

    public ATP(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A02 = z;
        this.A01 = interfaceC22158Agm;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A02) {
            FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = this.A00;
            if (!fbCameraPhysicalDeviceLifecycleWrapperV2.A06.A05(fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A04)) {
                if (fbCameraPhysicalDeviceLifecycleWrapperV2.A07.A0C.A03 == null) {
                    FbCameraPhysicalDeviceLifecycleWrapperV2.A07(fbCameraPhysicalDeviceLifecycleWrapperV2, "lifecyclewrapper::open::onSuccess::null_camera_characteristics", AnonymousClass001.A0R("Camera characteristics is null."), false);
                }
            }
            FbCameraPhysicalDeviceLifecycleWrapperV2.A03(fbCameraPhysicalDeviceLifecycleWrapperV2, this.A01);
            return;
        }
        this.A01.onSuccess();
    }
}
