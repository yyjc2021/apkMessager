package p000X;

import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.Tjc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59174Tjc implements InterfaceC162807jP {
    public final /* synthetic */ C47963MrE A00;
    public final /* synthetic */ C4N1 A01;
    public final /* synthetic */ AnonymousClass519 A02;
    public final /* synthetic */ C157237Za A03;
    public final /* synthetic */ PrewarmingJobsQueue A04;
    public final /* synthetic */ WeakReference A05;

    public C59174Tjc(C47963MrE c47963MrE, C4N1 c4n1, AnonymousClass519 anonymousClass519, C157237Za c157237Za, PrewarmingJobsQueue prewarmingJobsQueue, WeakReference weakReference) {
        this.A04 = prewarmingJobsQueue;
        this.A00 = c47963MrE;
        this.A02 = anonymousClass519;
        this.A01 = c4n1;
        this.A05 = weakReference;
        this.A03 = c157237Za;
    }

    @Override // p000X.InterfaceC162807jP
    public void CHV(int i) {
        if (i == 1) {
            if (PrewarmingJobsQueue.A03(this.A02, this.A04)) {
                return;
            }
        }
        PrewarmingJobsQueue prewarmingJobsQueue = this.A04;
        PrewarmingJobsQueue.A01(prewarmingJobsQueue);
        PrewarmingJobsQueue.A02(prewarmingJobsQueue);
    }
}
