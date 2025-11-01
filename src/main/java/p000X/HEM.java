package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;

/* loaded from: classes7.dex */
public final class HEM implements Runnable {
    public static final String __redex_internal_original_name = "RsysBridge$cameraInfraProxyImpl$1$setCameraOn2$1$1";
    public final /* synthetic */ RsysBridge A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public HEM(RsysBridge rsysBridge, String str, String str2) {
        this.A00 = rsysBridge;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RsysBridge rsysBridge = this.A00;
        boolean zA06 = rsysBridge.A06();
        C18960nH.A0F("RsysBridge", AbstractC10760Rg.A1D("camera on permission result ", zA06));
        AbstractC165617oR.A1Z(rsysBridge.A0L, zA06);
        if (zA06) {
            C18960nH.A0F("RsysBridge", "camera on permission granted");
        } else {
            C18960nH.A0F("RsysBridge", "camera on permission not granted, activate camera failed, camera may not turn on");
            rsysBridge.A0O.invoke(this.A01, this.A02);
        }
    }
}
