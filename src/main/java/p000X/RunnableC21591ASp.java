package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ASp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21591ASp implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onDominantSpeakerUpdate$1";
    public final /* synthetic */ C8BY A00;
    public final /* synthetic */ String A01;

    @NeverInline
    public RunnableC21591ASp(C8BY c8by, String str) {
        this.A00 = c8by;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8BY c8by = this.A00;
        if (c8by.A1c.decrementAndGet() > 0 || c8by.A1W.A0M) {
            return;
        }
        c8by.A0p(this.A01, false);
        C8Le c8Le = C8BY.A03(c8by).A00.A00;
        C18N.A19();
        C1YE c1ye = c8Le.A0c;
        c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onDominantSpeakerUpdated");
        c1ye.A00();
    }
}
