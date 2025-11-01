package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.O6v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49975O6v implements Runnable {
    public static final String __redex_internal_original_name = "DelayMetCommandHandler$$ExternalSyntheticLambda1";
    public final /* synthetic */ C48923NdP A00;

    public /* synthetic */ RunnableC49975O6v(C48923NdP c48923NdP) {
        this.A00 = c48923NdP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48923NdP c48923NdP = this.A00;
        if (c48923NdP.A00 != 0) {
            C101804pE.A01();
            return;
        }
        c48923NdP.A00 = 1;
        C101804pE.A01();
        C103674t1 c103674t1 = c48923NdP.A07;
        C48920NdM c48920NdM = c48923NdP.A05;
        if (!c48920NdM.A02.A03(null, c48923NdP.A04)) {
            C48923NdP.A00(c48923NdP);
            return;
        }
        N03 n03 = c48920NdM.A08;
        synchronized (n03.A01) {
            C101804pE.A01();
            n03.A00(c103674t1);
            O6S o6s = new O6S();
            o6s.A01 = n03;
            o6s.A00 = c103674t1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            n03.A03.put(c103674t1, o6s);
            n03.A02.put(c103674t1, c48923NdP);
            n03.A00.Cu5(o6s, 600000L);
        }
    }
}
