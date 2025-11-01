package p000X;

import android.os.Handler;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;

/* renamed from: X.8FR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FR {
    public static Handler A00;
    public static Runnable A01;
    public static volatile FbCameraPhysicalDeviceLifecycleWrapperV2 A02;
    public static volatile boolean A03;
    public static volatile boolean A04;

    public static synchronized void A00() {
        A04 = false;
        Handler handler = A00;
        if (handler != null) {
            Runnable runnable = A01;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            A00 = null;
            A01 = null;
        }
    }

    public static synchronized void A01(boolean z) {
        A03 = false;
        if (A02 != null) {
            FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = A02;
            A02 = null;
            A00();
            if (z) {
                fbCameraPhysicalDeviceLifecycleWrapperV2.close();
            }
        }
    }
}
