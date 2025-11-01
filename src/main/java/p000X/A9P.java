package p000X;

import android.util.Log;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* loaded from: classes5.dex */
public final class A9P implements InterfaceC22158Agm {

    /* renamed from: $t */
    public final int f748$t;
    public final Object A00;
    public final Object A01;

    public A9P(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, int i) {
        this.f748$t = i;
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A01 = interfaceC22158Agm;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        if (this.f748$t != 0) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A03((FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00, (InterfaceC22158Agm) this.A01);
        } else {
            ((InterfaceC22158Agm) this.A01).C9y();
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        int i = this.f748$t;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        switch (i) {
            case 0:
                FbCameraPhysicalDeviceLifecycleWrapperV2.A00(fbCameraPhysicalDeviceLifecycleWrapperV2, new A9T(0, fbCameraPhysicalDeviceLifecycleWrapperV2, this.A01, th), null, false);
                break;
            case 1:
                FbCameraPhysicalDeviceLifecycleWrapperV2.A05(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, th);
                break;
            default:
                boolean zA03 = fbCameraPhysicalDeviceLifecycleWrapperV2.A07.A0C.A03(fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A02);
                C8FM c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
                C8FM.A00(zA03 ? C8FO.OPENED : C8FO.CLOSED, c8fm, fbCameraPhysicalDeviceLifecycleWrapperV2);
                Log.e("com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "Close onError", th);
                FbCameraPhysicalDeviceLifecycleWrapperV2.A04(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, th);
                c8fm.A04(new RunnableC1930698z(c8fm));
                break;
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        C8FM c8fm;
        switch (this.f748$t) {
            case 0:
                ((InterfaceC22158Agm) this.A01).onSuccess();
                return;
            case 1:
                FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
                c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
                C8FM.A00(C8FO.PREVIEW, c8fm, fbCameraPhysicalDeviceLifecycleWrapperV2);
                FbCameraPhysicalDeviceLifecycleWrapperV2.A06(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, false);
                InterfaceC22297AjK interfaceC22297AjK = fbCameraPhysicalDeviceLifecycleWrapperV2.A00;
                if (interfaceC22297AjK != null) {
                    interfaceC22297AjK.onSuccess();
                    break;
                }
                break;
            default:
                FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV22 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
                c8fm = fbCameraPhysicalDeviceLifecycleWrapperV22.A06;
                C8FM.A00(C8FO.CLOSED, c8fm, fbCameraPhysicalDeviceLifecycleWrapperV22);
                FbCameraPhysicalDeviceLifecycleWrapperV2.A06(fbCameraPhysicalDeviceLifecycleWrapperV22, (InterfaceC22158Agm) this.A01, false);
                break;
        }
        c8fm.A04(new RunnableC1930698z(c8fm));
    }
}
