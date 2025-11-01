package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.SAb */
/* loaded from: classes11.dex */
public final class C56487SAb extends C36821iQ {

    /* renamed from: $t */
    public final int f3317$t;
    public final Object A00;

    public C56487SAb(Object obj, int i) {
        this.f3317$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        C24750yX.A0G(obj2, 1);
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        Executor executorA0E;
        Runnable ttO;
        Executor executorA0E2;
        Runnable ttQ;
        int i = this.f3317$t;
        C36171hI c36171hI = (C36171hI) obj2;
        C24750yX.A0G(c36171hI, 1);
        Object obj3 = this.A00;
        if (i != 0) {
            C58958Tfh c58958Tfh = (C58958Tfh) obj3;
            if (C24750yX.areEqual(c58958Tfh.A01, AnonymousClass644.A02) || !C24750yX.areEqual(c58958Tfh.A01.A00, c36171hI)) {
                c58958Tfh.A01 = new AnonymousClass644(c36171hI);
                if (((C1CI) C273418w.A0D(c58958Tfh.A05)).A0A()) {
                    U9Y u9y = c58958Tfh.A02;
                    if (u9y != null) {
                        u9y.CFm(c58958Tfh.A01);
                        return;
                    }
                    return;
                }
                executorA0E2 = C273418w.A0E(c58958Tfh.A06);
                ttQ = new TtQ(c58958Tfh);
            } else {
                executorA0E2 = C273418w.A0E(c58958Tfh.A06);
                ttQ = new TtP(c58958Tfh);
            }
            executorA0E2.execute(ttQ);
            return;
        }
        C58957Tfg c58957Tfg = (C58957Tfg) obj3;
        if (C24750yX.areEqual(c58957Tfg.A05, AnonymousClass644.A02) || !C24750yX.areEqual(c58957Tfg.A05.A00, c36171hI)) {
            c58957Tfg.A05 = new AnonymousClass644(c36171hI);
            if (((C1CI) C273418w.A0D(c58957Tfg.A02)).A0A()) {
                U9Y u9y2 = c58957Tfg.A06;
                if (u9y2 != null) {
                    u9y2.CFm(c58957Tfg.A05);
                    return;
                }
                return;
            }
            executorA0E = C273418w.A0E(c58957Tfg.A04);
            ttO = new TtO(c58957Tfg);
        } else {
            executorA0E = C273418w.A0E(c58957Tfg.A04);
            ttO = new RunnableC59593TtN(c58957Tfg);
        }
        executorA0E.execute(ttO);
    }
}
