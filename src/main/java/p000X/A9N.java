package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* loaded from: classes5.dex */
public final class A9N implements InterfaceC22158Agm {
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ InterfaceC22158Agm A01;
    public final /* synthetic */ InterfaceC56158Rwx A02;

    public A9N(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, InterfaceC56158Rwx interfaceC56158Rwx) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A02 = interfaceC56158Rwx;
        this.A01 = interfaceC22158Agm;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        this.A02.BfK(new C51784P2p(10016, "Camera Switch Interrupted"), "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", null, AbstractC165607oQ.A06(this));
        this.A01.C9y();
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A02.BfK(new C51784P2p(th.getMessage() != null ? th.getMessage() : "No error message provided.", th, 10016), "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", null, AbstractC165607oQ.A06(this));
        this.A01.onError(th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02;
        InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx.Adl();
        int iOrdinal = this.A00.A01.A02.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 0;
            if (iOrdinal != 0) {
                i = -1;
            }
        }
        interfaceC22238AiIAdl.Cx0(i);
        interfaceC56158Rwx.BfL("camera_update_finished", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "SWITCH", null, AbstractC165607oQ.A06(this));
        this.A01.onSuccess();
    }
}
