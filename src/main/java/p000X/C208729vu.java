package p000X;

/* renamed from: X.9vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208729vu {
    public final /* synthetic */ C8I7 A00;

    public C208729vu(C8I7 c8i7) {
        this.A00 = c8i7;
    }

    public final void A00() {
        C8I7 c8i7 = this.A00;
        Integer num = c8i7.A04;
        Integer numA00 = C8I7.A00(c8i7);
        c8i7.A04 = numA00;
        if (num != numA00) {
            for (AbstractC200789fr abstractC200789fr : c8i7.A0Q) {
                Integer num2 = c8i7.A04;
                if (abstractC200789fr instanceof C9RH) {
                    C9RH c9rh = (C9RH) abstractC200789fr;
                    A5W a5w = c9rh.A01;
                    AbstractC165627oS.A0f(a5w.A04).A0C(c9rh);
                    A5W.A03(c9rh.A00, a5w, c9rh.A02, c9rh.A04, c9rh.A05, c9rh.A03);
                } else if (abstractC200789fr instanceof C9RF) {
                    C9RF c9rf = (C9RF) abstractC200789fr;
                    C24750yX.A0G(num2, 1);
                    if (num2 == C0RG.A0N) {
                        C8IB c8ib = c9rf.A00;
                        if (C18N.A1V(C1DO.A0A, C273418w.A09(c8ib.A07), 36313901247176631L)) {
                            C273418w.A0E(c8ib.A0E).execute(RunnableC21664AVk.A00);
                        }
                    }
                }
            }
        }
        for (AbstractC200789fr abstractC200789fr2 : c8i7.A0Q) {
            if (abstractC200789fr2 instanceof C9RG) {
                C9RG c9rg = (C9RG) abstractC200789fr2;
                switch (c9rg.f691$t) {
                    case 2:
                        C197389Rl.A03((C197389Rl) c9rg.A00);
                        break;
                    case 5:
                        ((C8HU) AbstractC165617oR.A0n((C9AM) c9rg.A00, 66018)).A08();
                        break;
                }
            }
        }
    }
}
