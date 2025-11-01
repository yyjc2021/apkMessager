package p000X;

import android.util.Log;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.common.CameraStateException;

/* renamed from: X.90U, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90U implements InterfaceC21927Acl {

    /* renamed from: $t */
    public final int f613$t;
    public final Object A00;
    public final Object A01;

    public C90U(Object obj, Object obj2, int i) {
        this.f613$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC21927Acl
    public void Bsk(CameraStateException cameraStateException) {
        if (this.f613$t != 0) {
            ((QQJ) this.A01).A03(cameraStateException);
            return;
        }
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        C8FM c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
        if (c8fm.A05(c8fm.A01)) {
            return;
        }
        if (cameraStateException != null && cameraStateException.mIsCameraClosed) {
            C8FM.A00(C8FO.CLOSED, c8fm, fbCameraPhysicalDeviceLifecycleWrapperV2);
        }
        FbCameraPhysicalDeviceLifecycleWrapperV2.A07(fbCameraPhysicalDeviceLifecycleWrapperV2, "lifecyclewrapper::stateCallback::onError", cameraStateException, false);
        Log.e("com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "stateCallback onError", cameraStateException);
        InterfaceC21927Acl interfaceC21927Acl = fbCameraPhysicalDeviceLifecycleWrapperV2.A02;
        if (interfaceC21927Acl != null) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A08(new ATS(fbCameraPhysicalDeviceLifecycleWrapperV2, cameraStateException, interfaceC21927Acl));
        } else {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A04(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, cameraStateException);
        }
    }
}
