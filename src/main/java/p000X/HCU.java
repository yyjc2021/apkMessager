package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class HCU implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerUploadStatusController$updateView$1$1";
    public final /* synthetic */ C30311EHq A00;
    public final /* synthetic */ C5QQ A01;

    public HCU(C30311EHq c30311EHq, C5QQ c5qq) {
        this.A01 = c5qq;
        this.A00 = c30311EHq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5QQ c5qq = this.A01;
        synchronized (c5qq.A15) {
            C5QQ.A0F(c5qq, true);
            C5QQ.A0E(c5qq);
        }
        C30311EHq c30311EHq = this.A00;
        AbstractC93754aD.A0z(c30311EHq.A0A).schedule(new HAZ(c30311EHq), 0L, TimeUnit.MILLISECONDS);
    }
}
