package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* loaded from: classes5.dex */
public final class ATR implements Runnable {
    public static final String __redex_internal_original_name = "FbCameraPhysicalDeviceLifecycleWrapperV2$18";
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ InterfaceC22158Agm A01;
    public final /* synthetic */ Throwable A02;

    public ATR(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, Throwable th) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A01 = interfaceC22158Agm;
        this.A02 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.onError(this.A02);
    }
}
