package p000X;

/* renamed from: X.Smw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57418Smw {
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[PHI: r6
      0x005b: PHI (r6v2 X.TxW) = (r6v1 X.TxW), (r6v1 X.TxW), (r6v4 X.TxW) binds: [B:16:0x0032, B:18:0x0036, B:30:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[LOOP:1: B:7:0x0013->B:45:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C58572TUr A00(C58734Tbl c58734Tbl, boolean z) {
        AbstractC58722TbZ abstractC58722TbZ = c58734Tbl.A0a.A03;
        AbstractC58722TbZ abstractC58722TbZ2 = null;
        if ((abstractC58722TbZ.A00 & 8) != 0) {
            loop0: while (true) {
                if ((abstractC58722TbZ.A01 & 8) == 0) {
                    if ((abstractC58722TbZ.A00 & 8) == 0) {
                        break;
                    }
                    break;
                    break;
                }
                AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ;
                C59779TxW c59779TxWA0V = null;
                while (!(abstractC58722TbZA00 instanceof InterfaceC50573Oao)) {
                    if ((abstractC58722TbZA00.A01 & 8) == 0 || !(abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                        abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                        if (abstractC58722TbZA00 != null) {
                            if ((abstractC58722TbZ.A00 & 8) == 0 || (abstractC58722TbZ = abstractC58722TbZ.A02) == null) {
                                break;
                            }
                        }
                    } else {
                        int i = 0;
                        for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                            if ((abstractC58722TbZ3.A01 & 8) != 0) {
                                i++;
                                if (i == 1) {
                                    abstractC58722TbZA00 = abstractC58722TbZ3;
                                } else {
                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                    abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                }
                            }
                        }
                        if (i == 1) {
                        }
                        if (abstractC58722TbZA00 != null) {
                        }
                    }
                }
                abstractC58722TbZ2 = abstractC58722TbZA00;
                break loop0;
            }
        }
        C24750yX.A0F(abstractC58722TbZ2);
        AbstractC58722TbZ abstractC58722TbZ4 = abstractC58722TbZ2.A03;
        C59567Tsa c59567TsaBCx = c58734Tbl.BCx();
        if (c59567TsaBCx == null) {
            c59567TsaBCx = new C59567Tsa();
        }
        return new C58572TUr(abstractC58722TbZ4, c58734Tbl, c59567TsaBCx, z);
    }
}
