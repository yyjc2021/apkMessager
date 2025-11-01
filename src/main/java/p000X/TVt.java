package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.unit.Constraints;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TVt {
    public C59779TxW A00;
    public C59779TxW A01;
    public TFj A02;
    public C58734Tbl A03;
    public C58524TKv A04;
    public Constraints A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(C58734Tbl c58734Tbl, TVt tVt) {
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            if (AbstractC22359AkK.A1Y(c58734Tbl2.A0G()) && !c58734Tbl2.A0O) {
                if (tVt.A02.A02(c58734Tbl2)) {
                    c58734Tbl2.A0N();
                }
                A00(c58734Tbl2, tVt);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C58734Tbl c58734Tbl, TVt tVt) {
        Constraints constraints;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            C56445S6u c56445S6u = c58734Tbl2.A0Y.A06;
            if (c56445S6u.A0D != C0RG.A00) {
                TH1 th1 = c56445S6u.A0B;
                th1.A04();
                if (th1.A01 != null) {
                    if (!AbstractC57410Smo.A00(c58734Tbl2)) {
                        A01(c58734Tbl2, tVt);
                    } else if (!c58734Tbl2.A0O) {
                        if (c58734Tbl2 == tVt.A03) {
                            constraints = tVt.A05;
                            C24750yX.A0F(constraints);
                        } else {
                            constraints = null;
                        }
                        A07(c58734Tbl2, constraints);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C58734Tbl c58734Tbl, boolean z) {
        Integer num;
        TH1 th1;
        boolean z2;
        C58452TGr c58452TGr;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            C58452TGr c58452TGr2 = c58734Tbl2.A0Y;
            if (z) {
                C56444S6t c56444S6t = c58452TGr2.A05;
                if (c56444S6t == null || (num = c56444S6t.A09) == null) {
                    num = C0RG.A0C;
                }
                if (num == C0RG.A00) {
                    if (AbstractC57410Smo.A00(c58734Tbl2)) {
                    }
                    if (z2) {
                    }
                    c58452TGr = c58734Tbl2.A0Y;
                    if (!z ? c58452TGr.A0G : c58452TGr.A06.A0Q) {
                    }
                } else if (c56444S6t != null && (th1 = c56444S6t.A05) != null) {
                    th1.A04();
                    if (th1.A01 == null) {
                    }
                }
            } else {
                C56445S6u c56445S6u = c58452TGr2.A06;
                if (c56445S6u.A0D != C0RG.A00) {
                    th1 = c56445S6u.A0B;
                    th1.A04();
                    if (th1.A01 == null) {
                    }
                }
                if (AbstractC57410Smo.A00(c58734Tbl2)) {
                    z2 = z ? c58734Tbl2.A0Y.A0G : c58734Tbl2.A0Y.A06.A0Q;
                } else if (!z) {
                    if (c58734Tbl2.A0Y.A0G && this.A02.A02(c58734Tbl2)) {
                        A09(c58734Tbl2, true, false);
                    } else {
                        A0A(c58734Tbl2, true);
                    }
                }
                if (z2) {
                    A09(c58734Tbl2, z, false);
                }
                c58452TGr = c58734Tbl2.A0Y;
                if (!z ? c58452TGr.A0G : c58452TGr.A06.A0Q) {
                    A02(c58734Tbl2, z);
                }
            }
        }
        C58452TGr c58452TGr3 = c58734Tbl.A0Y;
        if (z ? c58452TGr3.A0G : c58452TGr3.A06.A0Q) {
            A09(c58734Tbl, z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void A03(TVt tVt) {
        C59779TxW c59779TxW = tVt.A00;
        Object[] objArr = c59779TxW.A01;
        int i = c59779TxW.A00;
        for (int i2 = 0; i2 < i; i2++) {
            S80 s80 = ((C58734Tbl) ((U6B) objArr[i2])).A0a.A05;
            C56375S3u c56375S3u = TVb.A00;
            C56407S5b c56407S5b = s80.A01;
            for (AbstractC58722TbZ abstractC58722TbZA0C = S7C.A0C(s80, true); abstractC58722TbZA0C != null && (abstractC58722TbZA0C.A00 & 128) != 0; abstractC58722TbZA0C = abstractC58722TbZA0C.A02) {
                if ((abstractC58722TbZA0C.A01 & 128) != 0) {
                    C59779TxW c59779TxWA0V = null;
                    AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZA0C;
                    do {
                        if (abstractC56408S5cA0W instanceof UCX) {
                            ((UCX) abstractC56408S5cA0W).CKD(s80);
                        } else {
                            if ((abstractC56408S5cA0W.A01 & 128) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA0W.A00;
                                int i3 = 0;
                                abstractC56408S5cA0W = abstractC56408S5cA0W;
                                while (abstractC58722TbZ != null) {
                                    if ((abstractC58722TbZ.A01 & 128) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC56408S5cA0W = abstractC58722TbZ;
                                        } else {
                                            c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                            abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                            c59779TxWA0V.A0E(abstractC58722TbZ);
                                        }
                                    }
                                    abstractC58722TbZ = abstractC58722TbZ.A02;
                                    abstractC56408S5cA0W = abstractC56408S5cA0W;
                                }
                                if (i3 == 1) {
                                }
                            }
                        }
                        abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                    } while (abstractC56408S5cA0W != 0);
                }
                if (abstractC58722TbZA0C != c56407S5b) {
                }
            }
        }
        c59779TxW.A08();
    }

    public static final void A04(TVt tVt) {
        C59779TxW c59779TxW = tVt.A01;
        int i = c59779TxW.A00;
        if (i != 0) {
            Object[] objArr = c59779TxW.A01;
            for (int i2 = 0; i2 < i; i2++) {
                Sg3 sg3 = (Sg3) objArr[i2];
                if (sg3.A00.A0F != null) {
                    boolean z = sg3.A02;
                    C58734Tbl c58734Tbl = sg3.A00;
                    if (z) {
                        C58734Tbl.A0B(c58734Tbl, sg3.A01, true, false);
                    } else {
                        C58734Tbl.A0C(c58734Tbl, sg3.A01, true, false);
                    }
                }
            }
            c59779TxW.A08();
        }
    }

    public static final boolean A05(C58734Tbl c58734Tbl) {
        Integer num;
        TH1 th1;
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        if (!c58452TGr.A0G) {
            return false;
        }
        C56444S6t c56444S6t = c58452TGr.A05;
        if (c56444S6t == null || (num = c56444S6t.A09) == null) {
            num = C0RG.A0C;
        }
        if (num == C0RG.A0C) {
            if (c56444S6t == null || (th1 = c56444S6t.A05) == null) {
                return false;
            }
            th1.A04();
            if (th1.A01 == null) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A06(C58734Tbl c58734Tbl) {
        if (!c58734Tbl.A0Y.A06.A0Q) {
            return false;
        }
        do {
            if (c58734Tbl.A0Y.A06.A0D == C0RG.A0C) {
                TH1 th1 = c58734Tbl.A0Y.A06.A0B;
                th1.A04();
                if (th1.A01 == null) {
                    C58734Tbl c58734TblA0F = c58734Tbl.A0F();
                    if ((c58734TblA0F != null ? c58734TblA0F.A0Y.A07 : null) != C0RG.A00) {
                        return false;
                    }
                }
            }
            c58734Tbl = c58734Tbl.A0F();
            if (c58734Tbl == null) {
                return false;
            }
        } while (!c58734Tbl.A0Y.A06.A0L);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(C58734Tbl c58734Tbl, Constraints constraints) {
        boolean zA0b;
        C58734Tbl c58734TblA0F;
        Integer num;
        if (c58734Tbl.A0D == null) {
            return false;
        }
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        C56444S6t c56444S6t = c58452TGr.A05;
        if (constraints == null) {
            if (c56444S6t == null || (constraints = c56444S6t.A07) == null) {
                zA0b = false;
            }
            c58734TblA0F = c58734Tbl.A0F();
            if (zA0b && c58734TblA0F != null) {
                if (c58734TblA0F.A0D != null) {
                    C58734Tbl.A0C(c58734TblA0F, false, true, false);
                } else {
                    C56444S6t c56444S6t2 = c58452TGr.A05;
                    if (c56444S6t2 == null || (num = c56444S6t2.A09) == null) {
                        num = C0RG.A0C;
                    }
                    if (num == C0RG.A00) {
                        C58734Tbl.A0B(c58734TblA0F, false, true, false);
                        return zA0b;
                    }
                    if (num == C0RG.A01) {
                        c58734TblA0F.A0c(false);
                        return zA0b;
                    }
                }
            }
            return zA0b;
        }
        C24750yX.A0F(c56444S6t);
        zA0b = c56444S6t.A0b(constraints.A00);
        c58734TblA0F = c58734Tbl.A0F();
        if (zA0b) {
            if (c58734TblA0F.A0D != null) {
            }
        }
        return zA0b;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A08(C58734Tbl c58734Tbl, Constraints constraints) {
        boolean zA0b;
        if (constraints == null) {
            C56445S6u c56445S6u = c58734Tbl.A0Y.A06;
            if (c56445S6u.A0R) {
                constraints = new Constraints(((TUX) c56445S6u).A04);
                if (c58734Tbl.A0J == C0RG.A0C) {
                    c58734Tbl.A0I();
                }
                zA0b = c58734Tbl.A0Y.A06.A0b(constraints.A00);
            } else {
                zA0b = false;
            }
        } else {
            if (c58734Tbl.A0J == C0RG.A0C) {
            }
            zA0b = c58734Tbl.A0Y.A06.A0b(constraints.A00);
        }
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        if (zA0b && c58734TblA0F != null) {
            Integer num = c58734Tbl.A0Y.A06.A0D;
            if (num == C0RG.A00) {
                C58734Tbl.A0C(c58734TblA0F, false, true, false);
            } else if (num == C0RG.A01) {
                c58734TblA0F.A0d(false);
                return zA0b;
            }
        }
        return zA0b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0042  */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.TcA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A09(C58734Tbl c58734Tbl, boolean z, boolean z2) {
        Constraints constraints;
        C56440S6p c56440S6p;
        S80 s80;
        C58734Tbl c58734TblA0F;
        TH1 th1;
        if (!c58734Tbl.A0O) {
            C58452TGr c58452TGr = c58734Tbl.A0Y;
            C56445S6u c56445S6u = c58452TGr.A06;
            if (c56445S6u.A0L || c56445S6u.A0M || A06(c58734Tbl) || C18O.A1Y(c58734Tbl.A0G(), true) || A05(c58734Tbl)) {
                C58734Tbl c58734Tbl2 = this.A03;
                if (c58734Tbl == c58734Tbl2) {
                    constraints = this.A05;
                    C24750yX.A0F(constraints);
                } else {
                    constraints = null;
                }
                if (z) {
                    zA07 = c58452TGr.A0G ? A07(c58734Tbl, constraints) : false;
                    if (z2 && ((zA07 || c58452TGr.A0E) && C18O.A1Y(c58734Tbl.A0G(), true))) {
                        c58734Tbl.A0N();
                    }
                } else {
                    boolean zA08 = c58452TGr.A06.A0Q ? A08(c58734Tbl, constraints) : false;
                    if (z2) {
                        C56445S6u c56445S6u2 = c58452TGr.A06;
                        if (c56445S6u2.A0O && (c58734Tbl == c58734Tbl2 || ((c58734TblA0F = c58734Tbl.A0F()) != null && c58734TblA0F.A0Y.A06.A0L && c56445S6u2.A0M))) {
                            if (c58734Tbl == c58734Tbl2) {
                                if (c58734Tbl.A0J == C0RG.A0C) {
                                    C58734Tbl.A08(c58734Tbl);
                                }
                                C58734Tbl c58734TblA0F2 = c58734Tbl.A0F();
                                if (c58734TblA0F2 == null || (s80 = c58734TblA0F2.A0a.A05) == null) {
                                    UCE uceA00 = TIq.A00(c58734Tbl);
                                    C56440S6p c56440S6p2 = new C56440S6p();
                                    c56440S6p2.A00 = uceA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c56440S6p = c56440S6p2;
                                    AbstractC58758TcA.A01(c56440S6p, c58452TGr.A06, 0, 0);
                                } else {
                                    ?? r1 = ((AbstractC56446S6v) s80).A08;
                                    c56440S6p = r1;
                                    if (r1 == 0) {
                                    }
                                    AbstractC58758TcA.A01(c56440S6p, c58452TGr.A06, 0, 0);
                                }
                            } else {
                                c58734Tbl.A0R();
                            }
                            C58524TKv c58524TKv = this.A04;
                            if (c58734Tbl.A01 > 0) {
                                c58524TKv.A01.A0E(c58734Tbl);
                                c58734Tbl.A0Q = true;
                            }
                            ((AndroidComposeView) TIq.A00(c58734Tbl)).A0w.A05(c58734Tbl);
                        }
                    }
                    zA07 = zA08;
                }
                A04(this);
            } else {
                TH1 th12 = c58452TGr.A06.A0B;
                th12.A04();
                if (th12.A01 == null) {
                    C56444S6t c56444S6t = c58452TGr.A05;
                    if (c56444S6t != null && (th1 = c56444S6t.A05) != null) {
                        th1.A04();
                        if (th1.A01 != null) {
                        }
                    }
                }
            }
        }
        return zA07;
    }

    public final void A0A(C58734Tbl c58734Tbl, boolean z) {
        if (!this.A07) {
            AbstractC58463THh.A01("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw C0RU.createAndThrow();
        }
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        if (z ? c58452TGr.A0G : c58452TGr.A06.A0Q) {
            throw AnonymousClass001.A0L("node not yet measured");
        }
        A02(c58734Tbl, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0B(boolean z) {
        C58734Tbl[] c58734TblArr;
        if (z) {
            C58524TKv c58524TKv = this.A04;
            C58734Tbl c58734Tbl = this.A03;
            if (c58734Tbl.A01 > 0) {
                C59779TxW c59779TxW = c58524TKv.A01;
                c59779TxW.A08();
                c59779TxW.A0E(c58734Tbl);
                c58734Tbl.A0Q = true;
            }
        }
        C58524TKv c58524TKv2 = this.A04;
        C59779TxW c59779TxW2 = c58524TKv2.A01;
        if (c59779TxW2.A00 == 0) {
            return;
        }
        c59779TxW2.A0C(C59755Twq.A00);
        int i = c59779TxW2.A00;
        C58734Tbl[] c58734TblArr2 = c58524TKv2.A00;
        if (c58734TblArr2 != null) {
            int length = c58734TblArr2.length;
            c58734TblArr = c58734TblArr2;
            if (length < i) {
                c58734TblArr = new C58734Tbl[Math.max(16, i)];
            }
        }
        c58524TKv2.A00 = null;
        for (int i2 = 0; i2 < i; i2++) {
            c58734TblArr[i2] = c59779TxW2.A01[i2];
        }
        c59779TxW2.A08();
        while (true) {
            i--;
            if (-1 >= i) {
                c58524TKv2.A00 = c58734TblArr;
                return;
            }
            C58734Tbl c58734Tbl2 = c58734TblArr[i];
            C24750yX.A0F(c58734Tbl2);
            if (c58734Tbl2.A0Q) {
                C58524TKv.A00(c58734Tbl2, c58524TKv2);
            }
            c58734TblArr[i] = 0;
        }
    }

    public final boolean A0C(C58734Tbl c58734Tbl, boolean z) {
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        int iIntValue = c58452TGr.A07.intValue();
        if (iIntValue != 1 && iIntValue != 0) {
            if (iIntValue == 3 || iIntValue == 2) {
                C59779TxW c59779TxW = this.A01;
                Sg3 sg3 = new Sg3();
                sg3.A00 = c58734Tbl;
                sg3.A02 = false;
                sg3.A01 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59779TxW.A0E(sg3);
                return false;
            }
            if (iIntValue != 4) {
                throw C18N.A16();
            }
            C56445S6u c56445S6u = c58452TGr.A06;
            if (!c56445S6u.A0Q || z) {
                c56445S6u.A0Q = true;
                if (!c58734Tbl.A0O && (c56445S6u.A0L || A06(c58734Tbl))) {
                    C58734Tbl c58734TblA0F = c58734Tbl.A0F();
                    if (c58734TblA0F == null || !c58734TblA0F.A0Y.A06.A0Q) {
                        this.A02.A01(c58734Tbl, C0RG.A0C);
                    }
                    if (!this.A06) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A0D(Function0 function0) {
        int i;
        C58734Tbl c58734Tbl;
        boolean zA1S;
        boolean z;
        C58734Tbl c58734Tbl2 = this.A03;
        if (c58734Tbl2.A0F == null) {
            i = 680;
        } else if (!c58734Tbl2.A0Y.A06.A0L) {
            i = 681;
        } else {
            if (!this.A07) {
                boolean z2 = false;
                if (this.A05 != null) {
                    this.A07 = true;
                    this.A06 = true;
                    try {
                        TFj tFj = this.A02;
                        boolean z3 = false;
                        if (!TFj.A00(tFj)) {
                            while (true) {
                                TFU tfu = tFj.A01;
                                if (tfu.A00.isEmpty()) {
                                    TFU tfu2 = tFj.A02;
                                    if (tfu2.A00.isEmpty()) {
                                        TFU tfu3 = tFj.A00;
                                        if (tfu3.A00.isEmpty()) {
                                            break;
                                        }
                                        c58734Tbl = (C58734Tbl) tfu3.A00.first();
                                        tfu3.A00(c58734Tbl);
                                    } else {
                                        c58734Tbl = (C58734Tbl) tfu2.A00.first();
                                        tfu2.A00(c58734Tbl);
                                        zA1S = true;
                                        if (c58734Tbl.A0D == null) {
                                        }
                                        z = true;
                                    }
                                    zA1S = false;
                                    z = true;
                                } else {
                                    c58734Tbl = (C58734Tbl) tfu.A00.first();
                                    tfu.A00(c58734Tbl);
                                    zA1S = AnonymousClass001.A1S(c58734Tbl.A0D);
                                    z = false;
                                }
                                boolean zA09 = A09(c58734Tbl, zA1S, z);
                                if (!z) {
                                    C58452TGr c58452TGr = c58734Tbl.A0Y;
                                    if (c58452TGr.A0E) {
                                        tFj.A01(c58734Tbl, C0RG.A01);
                                    }
                                    if (c58452TGr.A06.A0O) {
                                        tFj.A01(c58734Tbl, C0RG.A0N);
                                    }
                                }
                                if (c58734Tbl == c58734Tbl2 && zA09) {
                                    z3 = true;
                                }
                            }
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                        this.A07 = false;
                        this.A06 = false;
                        z2 = z3;
                    } finally {
                    }
                }
                A03(this);
                return z2;
            }
            i = 679;
        }
        throw AnonymousClass001.A0L(AbstractC165597oP.A00(i));
    }
}
