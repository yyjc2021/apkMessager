package p000X;

import android.util.Log;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A9T implements InterfaceC22158Agm {

    /* renamed from: $t */
    public final int f750$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public A9T(int i, Object obj, Object obj2, Object obj3) {
        this.f750$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public void A00(Throwable th, boolean z) {
        if (z) {
            Camera1Device.A01((C8FQ) this.A02, null, (Camera1Device) this.A00, th, false);
        }
        InterfaceC22158Agm interfaceC22158Agm = (InterfaceC22158Agm) this.A01;
        CameraStateException cameraStateException = new CameraStateException("Couldn't open camera", th, 10004);
        Log.e("com.facebook.cameracore.camerasdk.common.CameraStateException", "Couldn't open camera", th);
        cameraStateException.mIsCameraClosed = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC22158Agm.onError(cameraStateException);
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        int i = this.f750$t;
        InterfaceC22158Agm interfaceC22158Agm = (InterfaceC22158Agm) this.A01;
        if (i != 0) {
            interfaceC22158Agm.C9y();
        } else {
            interfaceC22158Agm.onError((Throwable) this.A02);
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f750$t != 0) {
            A00(th, false);
            return;
        }
        Throwable th2 = (Throwable) this.A02;
        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th);
        ((InterfaceC22158Agm) this.A01).onError(th2);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        if (this.f750$t == 0) {
            ((InterfaceC22158Agm) this.A01).onError((Throwable) this.A02);
            return;
        }
        try {
            ((InterfaceC22158Agm) this.A01).onSuccess();
        } catch (Exception e) {
            A00(e, true);
        }
    }
}
