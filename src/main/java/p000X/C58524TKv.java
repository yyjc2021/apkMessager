package p000X;

/* renamed from: X.TKv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58524TKv {
    public C58734Tbl[] A00;
    public final C59779TxW A01 = C59779TxW.A02(new C58734Tbl[16]);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void A00(C58734Tbl c58734Tbl, C58524TKv c58524TKv) {
        if (c58734Tbl.A01 > 0) {
            C58452TGr c58452TGr = c58734Tbl.A0Y;
            if (c58452TGr.A07 == C0RG.A0Y) {
                C56445S6u c56445S6u = c58452TGr.A06;
                if (!c56445S6u.A0O && !c56445S6u.A0Q && !c58734Tbl.A0O && c56445S6u.A0L) {
                    AbstractC58722TbZ abstractC58722TbZ = c58734Tbl.A0a.A03;
                    if ((abstractC58722TbZ.A00 & 256) != 0) {
                        do {
                            if ((abstractC58722TbZ.A01 & 256) != 0) {
                                C59779TxW c59779TxWA0V = null;
                                AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ;
                                do {
                                    if (abstractC56408S5cA0W instanceof UCS) {
                                        UCS ucs = (UCS) abstractC56408S5cA0W;
                                        ucs.C87(TVU.A03(ucs));
                                    } else if ((abstractC56408S5cA0W.A01 & 256) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                                        int i = 0;
                                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        while (abstractC58722TbZ2 != null) {
                                            if ((abstractC58722TbZ2.A01 & 256) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC56408S5cA0W = abstractC58722TbZ2;
                                                } else {
                                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ2);
                                                }
                                            }
                                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                                } while (abstractC56408S5cA0W != 0);
                            }
                            if ((abstractC58722TbZ.A00 & 256) == 0) {
                                break;
                            } else {
                                abstractC58722TbZ = abstractC58722TbZ.A02;
                            }
                        } while (abstractC58722TbZ != null);
                    }
                }
            }
            c58734Tbl.A0Q = false;
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i2 = c59779TxWA0E.A00;
            for (int i3 = 0; i3 < i2; i3++) {
                A00((C58734Tbl) objArr[i3], c58524TKv);
            }
        }
    }
}
