package p000X;

/* renamed from: X.Tba, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58723Tba implements UAV {
    @Override // p000X.UAV
    public void AF1(C59767TxJ c59767TxJ, C58734Tbl c58734Tbl, int i, long j, boolean z) {
        TV7 tv7 = c58734Tbl.A0a;
        tv7.A09.A0t(c59767TxJ, S7C.A0N, i, S7C.A07(tv7.A09, j), z);
    }

    @Override // p000X.UAV
    public int AS2() {
        return 16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p000X.UAV
    public boolean BUR(AbstractC58722TbZ abstractC58722TbZ) {
        C59779TxW c59779TxWA0V = null;
        while (abstractC58722TbZ != 0) {
            if (abstractC58722TbZ instanceof InterfaceC60170UCa) {
                if (((InterfaceC60170UCa) abstractC58722TbZ).BUQ()) {
                    return true;
                }
            } else if ((abstractC58722TbZ.A01 & 16) != 0 && (abstractC58722TbZ instanceof AbstractC56408S5c)) {
                AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A00;
                int i = 0;
                abstractC58722TbZ = abstractC58722TbZ;
                while (abstractC58722TbZ2 != null) {
                    if ((abstractC58722TbZ2.A01 & 16) != 0) {
                        i++;
                        if (i == 1) {
                            abstractC58722TbZ = abstractC58722TbZ2;
                        } else {
                            c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                            abstractC58722TbZ = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZ);
                            c59779TxWA0V.A0E(abstractC58722TbZ2);
                        }
                    }
                    abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                    abstractC58722TbZ = abstractC58722TbZ;
                }
                if (i == 1) {
                }
            }
            abstractC58722TbZ = TVU.A00(c59779TxWA0V);
        }
        return false;
    }

    @Override // p000X.UAV
    public boolean D7x(C58734Tbl c58734Tbl) {
        return true;
    }
}
