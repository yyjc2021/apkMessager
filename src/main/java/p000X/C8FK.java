package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import java.util.UUID;

/* renamed from: X.8FK */
/* loaded from: classes5.dex */
public final class C8FK {
    public static C8FM A00;
    public static Camera1Device A01;

    public static InterfaceC22263Aij A00(Context context, EnumC174368Cd enumC174368Cd, C174348Cb c174348Cb, InterfaceC56158Rwx interfaceC56158Rwx, InterfaceC56020RuQ interfaceC56020RuQ, Integer num) {
        Integer num2;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2;
        Camera1Device camera1Device;
        Looper looper;
        boolean z;
        if (interfaceC56158Rwx == null) {
            interfaceC56158Rwx = new C174988Ev();
        }
        if (num == C0RG.A0C) {
            num2 = C0RG.A00;
        } else if (num == C0RG.A0N) {
            num2 = C0RG.A01;
        } else {
            synchronized (C8FK.class) {
                num2 = (AbstractC205059o7.A00(context, false) && c174348Cb.A01.BXU(90)) ? C0RG.A01 : C0RG.A00;
            }
        }
        C8FL.A00(context);
        if (num2 == C0RG.A01) {
            C8FM c8fm = A00;
            if (c8fm == null) {
                c8fm = new C8FM();
                A00 = c8fm;
            }
            Handler handler = c8fm.A02.A00;
            if (handler == null) {
                throw AnonymousClass001.A0P("Background thread was not started");
            }
            looper = handler.getLooper();
            z = true;
        } else {
            if (!c174348Cb.A01.BXU(95)) {
                C8FM c8fm2 = A00;
                if (c8fm2 == null) {
                    c8fm2 = new C8FM();
                    A00 = c8fm2;
                }
                C8FQ c8fq = new C8FQ(new C8FP(interfaceC56158Rwx), enumC174368Cd, interfaceC56158Rwx, UUID.randomUUID().toString());
                synchronized (C8FR.class) {
                    fbCameraPhysicalDeviceLifecycleWrapperV2 = null;
                    if (C8FR.A02 != null) {
                        if (enumC174368Cd != C8FR.A02.A01.A02 || num2 != C8FR.A02.AdU()) {
                            C8FR.A01(true);
                        } else if (!C8FR.A03) {
                            C8FR.A02.A01 = c8fq;
                            C8FR.A03 = true;
                            fbCameraPhysicalDeviceLifecycleWrapperV2 = C8FR.A02;
                        }
                    }
                }
                if (fbCameraPhysicalDeviceLifecycleWrapperV2 != null) {
                    return fbCameraPhysicalDeviceLifecycleWrapperV2;
                }
                synchronized (C8FK.class) {
                    Camera1Device camera1Device2 = A01;
                    if (camera1Device2 == null) {
                        camera1Device2 = new Camera1Device(context.getApplicationContext());
                        A01 = camera1Device2;
                    }
                    camera1Device2.A0A.A00.A00();
                    camera1Device = A01;
                    camera1Device.A04 = c174348Cb;
                }
                return new FbCameraPhysicalDeviceLifecycleWrapperV2(c8fm2, c8fq, camera1Device, c174348Cb);
            }
            C8FM c8fm3 = A00;
            if (c8fm3 == null) {
                c8fm3 = new C8FM();
                A00 = c8fm3;
            }
            Handler handler2 = c8fm3.A02.A00;
            if (handler2 == null) {
                throw AnonymousClass001.A0P("Background thread was not started");
            }
            looper = handler2.getLooper();
            z = false;
        }
        return new C54349R1w(context, looper, enumC174368Cd, c174348Cb, interfaceC56158Rwx, interfaceC56020RuQ, z);
    }
}
