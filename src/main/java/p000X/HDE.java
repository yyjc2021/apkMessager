package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;

/* loaded from: classes7.dex */
public final class HDE implements Runnable {
    public static final String __redex_internal_original_name = "RsysBridge$audioProxyImpl$1$setMicOn2$1";
    public final /* synthetic */ RsysBridge A00;
    public final /* synthetic */ boolean A01;

    public HDE(RsysBridge rsysBridge, boolean z) {
        this.A00 = rsysBridge;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC165627oS.A0v(this.A00.A04).A07.A02(!this.A01);
    }
}
