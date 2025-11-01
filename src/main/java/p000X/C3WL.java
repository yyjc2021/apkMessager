package p000X;

import android.os.Handler;

/* renamed from: X.3WL */
/* loaded from: classes2.dex */
public final class C3WL implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedLoggingOmnipickerDwellEndTrigger$getDownstreamDwellRunnable$1";
    public final /* synthetic */ C82l A00;

    public C3WL(C82l c82l) {
        this.A00 = c82l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C82l c82l = this.A00;
        c82l.A07 = true;
        C2BM c2bm = c82l.A01;
        if (c2bm != null) {
            C2BJ c2bj = c2bm.A00;
            C0M4 c0m4 = c2bj.A03;
            if (((C2BP) c0m4.get()).A0F != null) {
                C2BP c2bp = (C2BP) c0m4.get();
                C2BP.A00(EnumC1722082m.DWELL, c2bp, C05A.A0E());
                c2bp.A0F = null;
                c2bp.A02 = null;
                c2bp.A00 = null;
                c2bp.A01 = null;
                C82l c82lA01 = C2BJ.A01(c2bj);
                ((Handler) C273418w.A0D(c82lA01.A0B)).removeCallbacks(new C3WL(c82lA01));
            }
        }
    }
}
