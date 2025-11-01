package p000X;

import android.os.Handler;
import java.lang.ref.WeakReference;

/* renamed from: X.KQn */
/* loaded from: classes8.dex */
public final class RunnableC42909KQn implements Runnable {
    public static final String __redex_internal_original_name = "DebugOverlayControllerWithMonotonicClock$2";
    public final /* synthetic */ C37851Hyq A00;

    public RunnableC42909KQn(C37851Hyq c37851Hyq) {
        this.A00 = c37851Hyq;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37851Hyq c37851Hyq = this.A00;
        if (!c37851Hyq.A09.get()) {
            C37851Hyq.A00(c37851Hyq);
            return;
        }
        c37851Hyq.A02();
        WeakReference weakReference = c37851Hyq.A00;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        AbstractC36435HSq.A0h(weakReference).setVisibility(0);
        UAL ual = c37851Hyq.A04;
        AbstractC56277RzT abstractC56277RzT = c37851Hyq.A05;
        ual.Cok(abstractC56277RzT);
        ual.Chx(abstractC56277RzT);
        Handler handler = ((C1XE) c37851Hyq).A02;
        Runnable runnable = c37851Hyq.A06;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 15000L);
    }
}
