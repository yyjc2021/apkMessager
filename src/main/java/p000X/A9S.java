package p000X;

import android.graphics.SurfaceTexture;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import java.util.concurrent.FutureTask;

/* loaded from: classes5.dex */
public final class A9S implements InterfaceC22158Agm {

    /* renamed from: $t */
    public final int f749$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public A9S(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f749$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        int i = this.f749$t;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        if (i != 0) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A03(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A02);
            return;
        }
        fbCameraPhysicalDeviceLifecycleWrapperV2.A09 = false;
        FbCameraPhysicalDeviceLifecycleWrapperV2.A03(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01);
        ((AbstractC62992t9) this.A02).set("camera_switch_interrupted");
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        int i = this.f749$t;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        if (i != 0) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A05(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A02, th);
            return;
        }
        fbCameraPhysicalDeviceLifecycleWrapperV2.A09 = false;
        FbCameraPhysicalDeviceLifecycleWrapperV2.A04(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, th);
        ((AbstractC62992t9) this.A02).set("camera_switch_failed");
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        int i = this.f749$t;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        if (i == 0) {
            fbCameraPhysicalDeviceLifecycleWrapperV2.A09 = false;
            Camera1Device.A01(fbCameraPhysicalDeviceLifecycleWrapperV2.A01, new A9P(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01, 2), fbCameraPhysicalDeviceLifecycleWrapperV2.A07, null, this.A03);
            ((AbstractC62992t9) this.A02).set("camera_switch_success");
            return;
        }
        Camera1Device camera1Device = fbCameraPhysicalDeviceLifecycleWrapperV2.A07;
        A9P a9p = new A9P(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A02, 1);
        C53568QOk c53568QOk = (C53568QOk) this.A01;
        C8FQ c8fq = fbCameraPhysicalDeviceLifecycleWrapperV2.A01;
        if (!this.A03) {
            C8FQ.A00(c8fq).BfJ("camera_connect_requested", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(camera1Device));
        }
        if (c53568QOk == null) {
            throw new IllegalArgumentException();
        }
        EnumC174368Cd enumC174368Cd = c8fq.A02;
        C8FU c8fu = camera1Device.A0C;
        if (!c8fu.A03(enumC174368Cd)) {
            throw AnonymousClass001.A0P("Camera is not open");
        }
        C208129uN c208129uN = camera1Device.A03;
        if (c208129uN == null) {
            throw AnonymousClass001.A0P("Camera settings are not set");
        }
        C207269sa c207269sa = c208129uN.A08;
        if (c207269sa == null) {
            throw AnonymousClass001.A0P("Output surface is not set");
        }
        camera1Device.A02 = a9p;
        camera1Device.A01 = c53568QOk;
        camera1Device.A08 = true;
        int i2 = camera1Device.A00;
        A9D a9d = new A9D(c8fq, camera1Device);
        C8FW c8fw = camera1Device.A0B;
        c8fu.A02 = null;
        C21156AAm c21156AAm = new C21156AAm(a9d, c8fu);
        Integer num = c53568QOk.A0A;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = c53568QOk.A09;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        C175088Ff c175088Ff = C175088Ff.A0N;
        SurfaceTexture surfaceTexture = c207269sa.A02;
        C8L2 c8l2 = enumC174368Cd == EnumC174368Cd.FRONT ? C8L2.FRONT : C8L2.BACK;
        int i3 = c207269sa.A01;
        int i4 = c207269sa.A00;
        C207549t7 c207549t7 = new C207549t7(c8fq, c53568QOk, c8fw, c8fu);
        boolean z = c53568QOk.A0D;
        c175088Ff.A0M = false;
        FutureTask futureTask = new FutureTask(new CallableC21676AVx(surfaceTexture, c207549t7, c175088Ff, i2, i3, i4, iIntValue, iIntValue2, z));
        if (c175088Ff.A0J == null || c175088Ff.A05 != c8l2) {
            C21159AAp c21159AAp = new C21159AAp(c21156AAm, c175088Ff, futureTask);
            c175088Ff.A0M = false;
            C8L6.A02(c21159AAp, new FutureTask(new C90V(c175088Ff, c8l2, 1)));
        } else {
            C8L6.A02(c21156AAm, futureTask);
        }
        camera1Device.A06 = false;
    }
}
