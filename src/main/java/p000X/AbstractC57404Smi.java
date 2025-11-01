package p000X;

/* renamed from: X.Smi */
/* loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC57404Smi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.U6A, X.UCK] */
    public static Object A00(UCK uck, C57099Sdq c57099Sdq) {
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) uck).A03;
        if (!abstractC58722TbZ.A09) {
            throw AnonymousClass001.A0L("ModifierLocal accessed from an unattached node");
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
        C58734Tbl c58734TblA02 = TVU.A02(uck);
        if (c58734TblA02 != null) {
            while (true) {
                if ((c58734TblA02.A0a.A03.A00 & 32) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        if ((abstractC58722TbZ2.A01 & 32) != 0) {
                            AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                            C59779TxW c59779TxWA0V = null;
                            do {
                                if (abstractC56408S5cA0W instanceof UCK) {
                                    UCK uck2 = (UCK) abstractC56408S5cA0W;
                                    if (uck2.B83().A01(c57099Sdq)) {
                                        return uck2.B83().A00(c57099Sdq);
                                    }
                                } else if ((abstractC56408S5cA0W.A01 & 32) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                    AbstractC58722TbZ abstractC58722TbZ3 = abstractC56408S5cA0W.A00;
                                    int i = 0;
                                    abstractC56408S5cA0W = abstractC56408S5cA0W;
                                    while (abstractC58722TbZ3 != null) {
                                        if ((abstractC58722TbZ3.A01 & 32) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC56408S5cA0W = abstractC58722TbZ3;
                                            } else {
                                                c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                                c59779TxWA0V.A0E(abstractC58722TbZ3);
                                            }
                                        }
                                        abstractC58722TbZ3 = abstractC58722TbZ3.A02;
                                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                            } while (abstractC56408S5cA0W != 0);
                        }
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    }
                }
                c58734TblA02 = c58734TblA02.A0F();
                if (c58734TblA02 == null) {
                    break;
                }
                TV7 tv7 = c58734TblA02.A0a;
                abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
            }
        }
        return c57099Sdq.A00.invoke();
    }
}
