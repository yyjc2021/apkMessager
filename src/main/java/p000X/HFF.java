package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.wearable.callengine.RsysBridge;

/* loaded from: classes7.dex */
public final class HFF implements Runnable {
    public static final String __redex_internal_original_name = "RsysBridge$cameraInfraProxyImpl$1$setCameraOn2$1";
    public final /* synthetic */ FbFragmentActivity A00;
    public final /* synthetic */ RsysBridge A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ C0BN A04;
    public final /* synthetic */ boolean A05;

    public HFF(FbFragmentActivity fbFragmentActivity, RsysBridge rsysBridge, String str, String str2, C0BN c0bn, boolean z) {
        this.A01 = rsysBridge;
        this.A05 = z;
        this.A00 = fbFragmentActivity;
        this.A04 = c0bn;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RsysBridge rsysBridge = this.A01;
        C8BY c8byA0v = AbstractC165627oS.A0v(rsysBridge.A04);
        boolean z = this.A05;
        c8byA0v.A0r(!z);
        C8GQ c8gq = (C8GQ) C273418w.A0D(rsysBridge.A06);
        if (z) {
            c8gq.A03(this.A00, null, "RsysBridge_toggle", this.A04.element, false).addListener(new HEM(rsysBridge, this.A02, this.A03), C273418w.A0E(rsysBridge.A07));
        } else {
            c8gq.A02("RsysBridge_toggle");
        }
    }
}
