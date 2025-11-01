package p000X;

import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes5.dex */
public final class AP4 implements Runnable {
    public static final String __redex_internal_original_name = "FbCameraPhysicalDeviceLifecycleWrapperV2$10$1";
    public final /* synthetic */ A9B A00;

    public AP4(A9B a9b) {
        this.A00 = a9b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onError(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Failure to calculate camera sizes"));
    }
}
