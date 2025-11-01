package p000X;

import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;

/* renamed from: X.TwS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59731TwS implements Runnable {
    public static final String __redex_internal_original_name = "PrewarmingJobsQueue$4";
    public final /* synthetic */ InterfaceC162807jP A00;
    public final /* synthetic */ C4N1 A01;
    public final /* synthetic */ AnonymousClass519 A02;
    public final /* synthetic */ C157237Za A03;
    public final /* synthetic */ PrewarmingJobsQueue A04;

    public RunnableC59731TwS(InterfaceC162807jP interfaceC162807jP, C4N1 c4n1, AnonymousClass519 anonymousClass519, C157237Za c157237Za, PrewarmingJobsQueue prewarmingJobsQueue) {
        this.A04 = prewarmingJobsQueue;
        this.A02 = anonymousClass519;
        this.A00 = interfaceC162807jP;
        this.A01 = c4n1;
        this.A03 = c157237Za;
    }

    @Override // java.lang.Runnable
    public void run() {
        PrewarmingJobsQueue prewarmingJobsQueue = this.A04;
        if (PrewarmingJobsQueue.A03(this.A02, prewarmingJobsQueue)) {
            return;
        }
        InterfaceC162807jP interfaceC162807jP = this.A00;
        C4N1 c4n1 = this.A01;
        long j = this.A03.A01;
        if (!AbstractC84203vl.A0A(c4n1) && AbstractC84203vl.A00.A04.A0C(c4n1) && AbstractC84203vl.A09(prewarmingJobsQueue.A00, interfaceC162807jP, c4n1, j)) {
            return;
        }
        PrewarmingJobsQueue.A01(prewarmingJobsQueue);
        PrewarmingJobsQueue.A02(prewarmingJobsQueue);
    }
}
