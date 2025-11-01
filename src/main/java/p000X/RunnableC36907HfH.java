package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HfH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36907HfH implements Runnable {
    public static final String __redex_internal_original_name = "BloksComponentQueryManager$setup$storeResult$1$1";
    public final /* synthetic */ C36903HfD A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ AbstractC36886Hev A02;
    public final /* synthetic */ C37000Hgp A03;

    @NeverInline
    public RunnableC36907HfH(C36903HfD c36903HfD, C36624HaZ c36624HaZ, AbstractC36886Hev abstractC36886Hev, C37000Hgp c37000Hgp) {
        this.A00 = c36903HfD;
        this.A03 = c37000Hgp;
        this.A02 = abstractC36886Hev;
        this.A01 = c36624HaZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C36903HfD c36903HfD = this.A00;
        Object obj = c36903HfD.A03;
        C37000Hgp c37000Hgp = this.A03;
        AbstractC36886Hev abstractC36886Hev = this.A02;
        C36624HaZ c36624HaZ = this.A01;
        synchronized (obj) {
            if (abstractC36886Hev instanceof AbstractC36891Hf0) {
                AbstractC36891Hf0 abstractC36891Hf0 = (AbstractC36891Hf0) abstractC36886Hev;
                z = abstractC36891Hf0 instanceof C36890Hez ? ((C36890Hez) abstractC36891Hf0).A02 : abstractC36891Hf0 instanceof C36965HgF ? ((C36965HgF) abstractC36891Hf0).A01 : abstractC36891Hf0.A02;
            } else {
                z = abstractC36886Hev.A02;
            }
            for (C36905HfF c36905HfF : C36903HfD.A00(c36903HfD, c36624HaZ, abstractC36886Hev, c37000Hgp, z ? C0RG.A01 : C0RG.A0N)) {
                HYP hyp = c36903HfD.A01;
                hyp.A0C(c36905HfF.A00);
                C36916HfQ c36916HfQ = c36905HfF.A01;
                if (c36916HfQ != null) {
                    C2IO.A02("Tree operations are only supported from the UI Thread");
                    HYD hyd = c36916HfQ.A00;
                    if (!hyp.A0O) {
                        C2IO.A02("Tree operations are only supported from the UI Thread");
                        hyp.A0J.add(hyd);
                        HYP.A02(hyp);
                    }
                    hyp.A0E(c36916HfQ.A01, c36916HfQ.A02);
                }
            }
        }
    }
}
