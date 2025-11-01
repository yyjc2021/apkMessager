package p000X;

/* renamed from: X.RTw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54943RTw implements Runnable {
    public static final String __redex_internal_original_name = "HeroManager$4";
    public final /* synthetic */ C115635cD A00;
    public final /* synthetic */ C116605dw A01;
    public final /* synthetic */ C141926kT A02;

    public RunnableC54943RTw(C115635cD c115635cD, C116605dw c116605dw, C141926kT c141926kT) {
        this.A00 = c115635cD;
        this.A01 = c116605dw;
        this.A02 = c141926kT;
    }

    @Override // java.lang.Runnable
    public void run() {
        C116605dw c116605dw = this.A01;
        if (c116605dw != null) {
            c116605dw.A03(this.A00, this.A02);
        }
    }
}
