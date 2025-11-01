package p000X;

import android.util.Log;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* renamed from: X.90T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90T implements InterfaceC22158Agm {

    /* renamed from: $t */
    public final int f612$t;
    public final Object A00;
    public final Object A01;

    public C90T(Object obj, Object obj2, int i) {
        this.f612$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        if (this.f612$t != 0) {
            ((CountDownLatch) this.A01).countDown();
        } else {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A03((FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00, (InterfaceC22158Agm) this.A01);
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        if (this.f612$t != 0) {
            ((CountDownLatch) this.A01).countDown();
        } else {
            Log.e("com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "open onError", th);
            FbCameraPhysicalDeviceLifecycleWrapperV2.A04((FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00, (InterfaceC22158Agm) this.A01, th);
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        InterfaceC55690Rmr interfaceC55690Rmr;
        if (this.f612$t != 0) {
            ((CountDownLatch) this.A01).countDown();
            return;
        }
        final FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = (FbCameraPhysicalDeviceLifecycleWrapperV2) this.A00;
        if (fbCameraPhysicalDeviceLifecycleWrapperV2.A05) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A03(fbCameraPhysicalDeviceLifecycleWrapperV2, (InterfaceC22158Agm) this.A01);
            return;
        }
        if (fbCameraPhysicalDeviceLifecycleWrapperV2.A09) {
            C8FO c8fo = fbCameraPhysicalDeviceLifecycleWrapperV2.A07.A0C.A03(fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A02) ? C8FO.OPENED : C8FO.CLOSED;
            C8FM c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
            C8FM.A00(c8fo, c8fm, fbCameraPhysicalDeviceLifecycleWrapperV2);
            C9y();
            c8fm.A04(new RunnableC1930698z(c8fm));
        }
        final InterfaceC22158Agm interfaceC22158Agm = (InterfaceC22158Agm) this.A01;
        InterfaceC22158Agm interfaceC22158Agm2 = new InterfaceC22158Agm() { // from class: X.8Fd
            public boolean A00 = false;

            @Override // p000X.InterfaceC22158Agm
            public void C9y() {
                this.A00 = true;
                FbCameraPhysicalDeviceLifecycleWrapperV2.A03(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm);
            }

            @Override // p000X.InterfaceC22158Agm
            public void onError(Throwable th) {
                String str;
                String str2;
                if (this.A00) {
                    str = "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2";
                    str2 = "state onError";
                } else {
                    this.A00 = true;
                    str = "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2";
                    str2 = "open onError";
                }
                Log.e(str, str2, th);
                FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV22 = fbCameraPhysicalDeviceLifecycleWrapperV2;
                C8FM c8fm2 = fbCameraPhysicalDeviceLifecycleWrapperV22.A06;
                C8FM.A00(C8FO.CLOSED, c8fm2, fbCameraPhysicalDeviceLifecycleWrapperV22);
                FbCameraPhysicalDeviceLifecycleWrapperV2.A04(fbCameraPhysicalDeviceLifecycleWrapperV22, interfaceC22158Agm, th);
                c8fm2.A04(new RunnableC1930698z(c8fm2));
            }

            @Override // p000X.InterfaceC22158Agm
            public void onSuccess() {
                this.A00 = true;
                FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV22 = fbCameraPhysicalDeviceLifecycleWrapperV2;
                C8FM c8fm2 = fbCameraPhysicalDeviceLifecycleWrapperV22.A06;
                C8FM.A00(C8FO.OPENED, c8fm2, fbCameraPhysicalDeviceLifecycleWrapperV22);
                FbCameraPhysicalDeviceLifecycleWrapperV2.A06(fbCameraPhysicalDeviceLifecycleWrapperV22, interfaceC22158Agm, true);
                c8fm2.A04(new RunnableC1930698z(c8fm2));
            }
        };
        C8FQ c8fq = fbCameraPhysicalDeviceLifecycleWrapperV2.A01;
        c8fq.A00 = new C90U(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, 0);
        if (fbCameraPhysicalDeviceLifecycleWrapperV2.A06.A02.A00 == null) {
            throw AnonymousClass001.A0P("Background thread was not started");
        }
        final Camera1Device camera1Device = fbCameraPhysicalDeviceLifecycleWrapperV2.A07;
        A9T a9t = new A9T(1, camera1Device, interfaceC22158Agm2, c8fq);
        final EnumC174368Cd enumC174368Cd = c8fq.A02;
        C8FU c8fu = camera1Device.A0C;
        if (c8fu.A03(enumC174368Cd)) {
            a9t.onSuccess();
            return;
        }
        final InterfaceC56158Rwx interfaceC56158RwxA00 = C8FQ.A00(c8fq);
        final String str = c8fq.A04;
        Map map = camera1Device.A0E;
        if (map.containsKey(str)) {
            interfaceC55690Rmr = (InterfaceC55690Rmr) map.get(str);
        } else {
            final InterfaceC21927Acl interfaceC21927Acl = c8fq.A00;
            interfaceC55690Rmr = new InterfaceC55690Rmr() { // from class: X.8Fe
                @Override // p000X.InterfaceC55690Rmr
                public void C3I(C55177Rbq c55177Rbq) {
                    CameraStateException cameraStateExceptionA00 = CameraStateException.A00(c55177Rbq.getMessage(), c55177Rbq.mCameraError);
                    Camera1Device camera1Device2 = camera1Device;
                    C175088Ff.A0N.A0G.remove(this);
                    Map map2 = camera1Device2.A0E;
                    String str2 = str;
                    if (map2.containsKey(str2)) {
                        map2.remove(str2);
                    }
                    if (cameraStateExceptionA00.mIsCameraClosed) {
                        Camera1Device.A03(camera1Device2, enumC174368Cd, interfaceC56158RwxA00, str2);
                    }
                    InterfaceC21927Acl interfaceC21927Acl2 = interfaceC21927Acl;
                    if (interfaceC21927Acl2 != null) {
                        interfaceC21927Acl2.Bsk(cameraStateExceptionA00);
                    }
                }
            };
            map.put(str, interfaceC55690Rmr);
        }
        C174348Cb c174348Cb = camera1Device.A04;
        C175088Ff c175088Ff = C175088Ff.A0N;
        C8L2 c8l2 = enumC174368Cd == EnumC174368Cd.FRONT ? C8L2.FRONT : C8L2.BACK;
        C8L4 c8l4 = new C8L4(c8fu, c174348Cb, interfaceC55690Rmr, a9t);
        c175088Ff.A0M = false;
        C8L6.A02(c8l4, new FutureTask(new C90V(c175088Ff, c8l2, 1)));
    }
}
