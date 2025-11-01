package p000X;

/* loaded from: classes11.dex */
public abstract class TSR {
    public static final C56410S5e A00(C56410S5e c56410S5e) {
        C56410S5e c56410S5e2 = TVU.A01(c56410S5e).A04;
        if (c56410S5e2 == null || !c56410S5e2.A09) {
            return null;
        }
        return c56410S5e2;
    }

    public static final C56410S5e A01(C56410S5e c56410S5e) {
        C56410S5e c56410S5e2;
        int iA00;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
        if (!abstractC58722TbZ.A09) {
            return null;
        }
        C59779TxW c59779TxWA02 = C59779TxW.A02(new AbstractC58722TbZ[16]);
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
        if (abstractC58722TbZ2 == null) {
            TVU.A06(c59779TxWA02, abstractC58722TbZ);
        } else {
            c59779TxWA02.A0E(abstractC58722TbZ2);
        }
        loop0: while (true) {
            int i = c59779TxWA02.A00;
            if (i == 0) {
                return null;
            }
            AbstractC58722TbZ abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA02, i);
            if ((abstractC58722TbZA03.A00 & 1024) == 0) {
                TVU.A06(c59779TxWA02, abstractC58722TbZA03);
            } else {
                while (true) {
                    if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                        C59779TxW c59779TxWA0V = null;
                        do {
                            if (abstractC58722TbZA03 instanceof C56410S5e) {
                                c56410S5e2 = (C56410S5e) abstractC58722TbZA03;
                                if (((AbstractC58722TbZ) c56410S5e2).A03.A09 && ((iA00 = C56410S5e.A00(c56410S5e2)) == 0 || iA00 == 1 || iA00 == 2)) {
                                    break loop0;
                                }
                            } else if ((abstractC58722TbZA03.A01 & 1024) != 0 && (abstractC58722TbZA03 instanceof AbstractC56408S5c)) {
                                int i2 = 0;
                                for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA03).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                    if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            abstractC58722TbZA03 = abstractC58722TbZ3;
                                        } else {
                                            c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                            abstractC58722TbZA03 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA03);
                                            c59779TxWA0V.A0E(abstractC58722TbZ3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC58722TbZA03 = TVU.A00(c59779TxWA0V);
                        } while (abstractC58722TbZA03 != null);
                    } else {
                        abstractC58722TbZA03 = abstractC58722TbZA03.A02;
                        if (abstractC58722TbZA03 != null) {
                        }
                    }
                }
            }
        }
        return c56410S5e2;
    }

    public static final TNO A02(C56410S5e c56410S5e) {
        S7C s7c = c56410S5e.A05;
        return s7c != null ? AbstractC58464THi.A01(s7c).BeX(s7c, false) : TNO.A04;
    }

    public static final boolean A03(C56410S5e c56410S5e) {
        C58734Tbl c58734Tbl;
        S7C s7c = c56410S5e.A05;
        return (s7c == null || (c58734Tbl = s7c.A0K) == null || !c58734Tbl.A0Y.A06.A0L || c58734Tbl.A0F == null) ? false : true;
    }
}
