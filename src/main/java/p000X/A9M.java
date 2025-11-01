package p000X;

/* loaded from: classes5.dex */
public final class A9M implements InterfaceC22158Agm {
    public final /* synthetic */ A9Q A00;

    public A9M(A9Q a9q) {
        this.A00 = a9q;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        A9Q a9q = this.A00;
        a9q.A03.BfK(new C51784P2p(10016, "Camera Switch Interrupted"), "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", null, AbstractC165607oQ.A06(this));
        a9q.A02.C9y();
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        String message = th.getMessage() != null ? th.getMessage() : "No error message provided.";
        A9Q a9q = this.A00;
        a9q.A03.BfK(new C51784P2p(message, th, 10016), "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", null, AbstractC165607oQ.A06(this));
        a9q.A02.onError(th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        A9Q a9q = this.A00;
        InterfaceC56158Rwx interfaceC56158Rwx = a9q.A03;
        InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx.Adl();
        int iOrdinal = a9q.A01.A01.A02.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 0;
            if (iOrdinal != 0) {
                i = -1;
            }
        }
        interfaceC22238AiIAdl.Cx0(i);
        interfaceC56158Rwx.BfL("camera_update_finished", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "SWITCH", null, AbstractC165607oQ.A06(this));
        a9q.A02.onSuccess();
    }
}
