package p000X;

import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A9Q implements InterfaceC22158Agm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A01;
    public final /* synthetic */ InterfaceC22158Agm A02;
    public final /* synthetic */ InterfaceC56158Rwx A03;

    public A9Q(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, InterfaceC56158Rwx interfaceC56158Rwx, int i) {
        this.A01 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A03 = interfaceC56158Rwx;
        this.A00 = i;
        this.A02 = interfaceC22158Agm;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        this.A02.C9y();
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A02.onError(th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = this.A01;
        if (fbCameraPhysicalDeviceLifecycleWrapperV2.A03 == null) {
            onError(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Camera settings is null"));
            return;
        }
        C8FQ c8fq = fbCameraPhysicalDeviceLifecycleWrapperV2.A01;
        EnumC174368Cd enumC174368Cd = c8fq.A02;
        EnumC174368Cd enumC174368Cd2 = EnumC174368Cd.FRONT;
        if (enumC174368Cd == enumC174368Cd2) {
            enumC174368Cd2 = EnumC174368Cd.BACK;
        }
        String str = c8fq.A04;
        C8FP c8fp = c8fq.A01;
        fbCameraPhysicalDeviceLifecycleWrapperV2.A01 = new C8FQ(c8fp != null ? c8fp : null, enumC174368Cd2, this.A03, str);
        C53568QOk c53568QOk = new C53568QOk(null, null, null, null, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false);
        C208129uN c208129uN = fbCameraPhysicalDeviceLifecycleWrapperV2.A03;
        int i = c208129uN.A04;
        int i2 = c208129uN.A03;
        int i3 = c208129uN.A01;
        int i4 = c208129uN.A00;
        int i5 = c208129uN.A07;
        int i6 = c208129uN.A06;
        int i7 = c208129uN.A02;
        int i8 = this.A00;
        C207269sa c207269sa = c208129uN.A08;
        C208129uN c208129uN2 = new C208129uN();
        c208129uN2.A04 = i;
        c208129uN2.A03 = i2;
        c208129uN2.A01 = i3;
        c208129uN2.A00 = i4;
        c208129uN2.A07 = i5;
        c208129uN2.A06 = i6;
        c208129uN2.A02 = i7;
        c208129uN2.A05 = i8;
        c208129uN2.A08 = c207269sa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        fbCameraPhysicalDeviceLifecycleWrapperV2.A03 = c208129uN2;
        A9M a9m = new A9M(this);
        fbCameraPhysicalDeviceLifecycleWrapperV2.A03 = c208129uN2;
        fbCameraPhysicalDeviceLifecycleWrapperV2.CfF(new A9B(fbCameraPhysicalDeviceLifecycleWrapperV2, c53568QOk, a9m, true));
    }
}
