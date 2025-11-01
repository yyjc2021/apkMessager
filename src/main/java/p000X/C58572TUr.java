package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.TUr */
/* loaded from: classes11.dex */
public final class C58572TUr {
    public C58572TUr A00;
    public boolean A01;
    public final int A02;
    public final AbstractC58722TbZ A03;
    public final C58734Tbl A04;
    public final C59567Tsa A05;
    public final boolean A06;

    public C58572TUr(AbstractC58722TbZ abstractC58722TbZ, C58734Tbl c58734Tbl, C59567Tsa c59567Tsa, boolean z) {
        this.A03 = abstractC58722TbZ;
        this.A06 = z;
        this.A04 = c58734Tbl;
        this.A05 = c59567Tsa;
        this.A02 = c58734Tbl.A02;
    }

    public static final TNO A00(InterfaceC60153UAx interfaceC60153UAx, C58572TUr c58572TUr) {
        C58572TUr c58572TUrA09 = c58572TUr.A09();
        if (c58572TUrA09 == null) {
            return TNO.A04;
        }
        AbstractC58722TbZ abstractC58722TbZ = c58572TUrA09.A04.A0a.A03;
        if ((abstractC58722TbZ.A00 & 8) != 0) {
            do {
                if ((abstractC58722TbZ.A01 & 8) != 0) {
                    AbstractC58722TbZ abstractC58722TbZA0W = abstractC58722TbZ;
                    C59779TxW c59779TxWA0V = null;
                    do {
                        if (abstractC58722TbZA0W instanceof InterfaceC50573Oao) {
                            if (((InterfaceC50573Oao) abstractC58722TbZA0W).BYF()) {
                                return TVU.A03(abstractC58722TbZA0W).BeX(interfaceC60153UAx, true);
                            }
                        } else if ((abstractC58722TbZA0W.A01 & 8) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                            int i = 0;
                            for (AbstractC58722TbZ abstractC58722TbZ2 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
                                if ((abstractC58722TbZ2.A01 & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC58722TbZA0W = abstractC58722TbZ2;
                                    } else {
                                        c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                        abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA0W);
                                        c59779TxWA0V.A0E(abstractC58722TbZ2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC58722TbZA0W = TVU.A00(c59779TxWA0V);
                    } while (abstractC58722TbZA0W != null);
                }
                if ((abstractC58722TbZ.A00 & 8) == 0) {
                    break;
                }
                abstractC58722TbZ = abstractC58722TbZ.A02;
            } while (abstractC58722TbZ != null);
        }
        return A00(interfaceC60153UAx, c58572TUrA09);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.Oao] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.TbZ] */
    public static final InterfaceC50573Oao A01(C58572TUr c58572TUr) {
        AbstractC58722TbZ abstractC58722TbZA0W;
        boolean z = c58572TUr.A05.A01;
        AbstractC58722TbZ abstractC58722TbZ = null;
        AbstractC58722TbZ abstractC58722TbZ2 = c58572TUr.A04.A0a.A03;
        int i = abstractC58722TbZ2.A00 & 8;
        if (z) {
            if (i != 0) {
                abstractC58722TbZA0W = null;
                do {
                    if ((abstractC58722TbZ2.A01 & 8) != 0) {
                        AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                        C59779TxW c59779TxWA0V = null;
                        do {
                            if (abstractC56408S5cA0W instanceof InterfaceC50573Oao) {
                                ?? r7 = (InterfaceC50573Oao) abstractC56408S5cA0W;
                                if (r7.BYF()) {
                                    if (r7.BDv()) {
                                        return r7;
                                    }
                                    if (abstractC58722TbZA0W == null) {
                                        abstractC58722TbZA0W = r7;
                                    }
                                }
                            } else if ((abstractC56408S5cA0W.A01 & 8) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                AbstractC58722TbZ abstractC58722TbZ3 = abstractC56408S5cA0W.A00;
                                int i2 = 0;
                                abstractC56408S5cA0W = abstractC56408S5cA0W;
                                while (abstractC58722TbZ3 != null) {
                                    if ((abstractC58722TbZ3.A01 & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            abstractC56408S5cA0W = abstractC58722TbZ3;
                                        } else {
                                            c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                            abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                            c59779TxWA0V.A0E(abstractC58722TbZ3);
                                        }
                                    }
                                    abstractC58722TbZ3 = abstractC58722TbZ3.A02;
                                    abstractC56408S5cA0W = abstractC56408S5cA0W;
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                        } while (abstractC56408S5cA0W != 0);
                    }
                    if ((abstractC58722TbZ2.A00 & 8) == 0) {
                        break;
                    }
                    abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                } while (abstractC58722TbZ2 != null);
                abstractC58722TbZ = abstractC58722TbZA0W;
            }
        } else if (i != 0) {
            loop3: do {
                if ((abstractC58722TbZ2.A01 & 8) != 0) {
                    abstractC58722TbZA0W = abstractC58722TbZ2;
                    C59779TxW c59779TxWA0V2 = null;
                    do {
                        if (abstractC58722TbZA0W instanceof InterfaceC50573Oao) {
                            if (((InterfaceC50573Oao) abstractC58722TbZA0W).BYF()) {
                                abstractC58722TbZ = abstractC58722TbZA0W;
                            }
                        } else if ((abstractC58722TbZA0W.A01 & 8) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                            int i3 = 0;
                            for (AbstractC58722TbZ abstractC58722TbZ4 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ4 != null; abstractC58722TbZ4 = abstractC58722TbZ4.A02) {
                                if ((abstractC58722TbZ4.A01 & 8) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        abstractC58722TbZA0W = abstractC58722TbZ4;
                                    } else {
                                        c59779TxWA0V2 = AbstractC56225RyY.A0V(c59779TxWA0V2);
                                        abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V2, abstractC58722TbZA0W);
                                        c59779TxWA0V2.A0E(abstractC58722TbZ4);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        abstractC58722TbZA0W = TVU.A00(c59779TxWA0V2);
                    } while (abstractC58722TbZA0W != null);
                }
                if ((abstractC58722TbZ2.A00 & 8) == 0) {
                    break;
                }
                abstractC58722TbZ2 = abstractC58722TbZ2.A02;
            } while (abstractC58722TbZ2 != null);
        }
        return (InterfaceC50573Oao) abstractC58722TbZ;
    }

    private final void A02(C58734Tbl c58734Tbl, List list) {
        C59779TxW c59779TxWA0D = c58734Tbl.A0D();
        Object[] objArr = c59779TxWA0D.A01;
        int i = c59779TxWA0D.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            if (c58734Tbl2.A0F != null && !c58734Tbl2.A0O) {
                if (c58734Tbl2.A0a.A09(8)) {
                    list.add(AbstractC57418Smw.A00(c58734Tbl2, this.A06));
                } else {
                    A02(c58734Tbl2, list);
                }
            }
        }
    }

    private final void A03(C59567Tsa c59567Tsa, List list) {
        if (this.A05.A00) {
            return;
        }
        if (!this.A01) {
            A02(this.A04, list);
        }
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            C58572TUr c58572TUr = (C58572TUr) list.get(size2);
            if (!c58572TUr.A06 || !c58572TUr.A05.A01) {
                c59567Tsa.A02(c58572TUr.A05);
                c58572TUr.A03(c59567Tsa, list);
            }
        }
    }

    private final void A04(List list, List list2) {
        if (!this.A01) {
            A02(this.A04, list);
        }
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            C58572TUr c58572TUr = (C58572TUr) list.get(size2);
            if (c58572TUr.A06 && c58572TUr.A05.A01) {
                list2.add(c58572TUr);
            } else if (!c58572TUr.A05.A00) {
                c58572TUr.A04(list, list2);
            }
        }
    }

    public final TNO A05() {
        S7C s7cA07 = A07();
        return (s7cA07 == null || !s7cA07.A0h().A09) ? TNO.A04 : AbstractC58464THi.A01(s7cA07).BeX(s7cA07, true);
    }

    public final TNO A06() {
        S7C s7cA07 = A07();
        return (s7cA07 == null || !s7cA07.A0h().A09) ? TNO.A04 : AbstractC58464THi.A00(s7cA07);
    }

    public final S7C A07() {
        if (!this.A01) {
            InterfaceC50573Oao interfaceC50573OaoA01 = A01(this);
            return interfaceC50573OaoA01 != null ? TVU.A03(interfaceC50573OaoA01) : this.A04.A0a.A05;
        }
        C58572TUr c58572TUrA09 = A09();
        if (c58572TUrA09 != null) {
            return c58572TUrA09.A07();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C59567Tsa A08() {
        boolean z;
        if (this.A06) {
            z = this.A05.A01;
        }
        C59567Tsa c59567Tsa = this.A05;
        if (!z) {
            return c59567Tsa;
        }
        C59567Tsa c59567Tsa2 = new C59567Tsa();
        c59567Tsa2.A01 = c59567Tsa.A01;
        c59567Tsa2.A00 = c59567Tsa.A00;
        c59567Tsa2.A03.A0C(c59567Tsa.A03);
        A03(c59567Tsa2, AnonymousClass001.A0t());
        return c59567Tsa2;
    }

    public final C58572TUr A09() {
        C58734Tbl c58734TblA0F;
        C58572TUr c58572TUr = this.A00;
        if (c58572TUr != null) {
            return c58572TUr;
        }
        boolean z = this.A06;
        if (z) {
            c58734TblA0F = this.A04;
            while (true) {
                c58734TblA0F = c58734TblA0F.A0F();
                if (c58734TblA0F == null) {
                    break;
                }
                C59567Tsa c59567TsaBCx = c58734TblA0F.BCx();
                if (c59567TsaBCx != null && c59567TsaBCx.A01) {
                    break;
                }
            }
        } else {
            c58734TblA0F = this.A04;
            do {
                c58734TblA0F = c58734TblA0F.A0F();
                if (c58734TblA0F == null) {
                    return null;
                }
            } while (!c58734TblA0F.A0a.A09(8));
        }
        return AbstractC57418Smw.A00(c58734TblA0F, z);
    }

    public final List A0A(boolean z, boolean z2) {
        List list;
        String str;
        if (z || !this.A05.A00) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (this.A06 && this.A05.A01) {
                List listA0t = AnonymousClass001.A0t();
                A04(arrayListA0t, listA0t);
                return listA0t;
            }
            if (!this.A01) {
                A02(this.A04, arrayListA0t);
                if (!z2) {
                    return arrayListA0t;
                }
                C59567Tsa c59567Tsa = this.A05;
                Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
                if (objA01 != null && c59567Tsa.A01 && !arrayListA0t.isEmpty()) {
                    U3P u3pA00 = U3P.A00(objA01, 40);
                    C59567Tsa c59567Tsa2 = new C59567Tsa();
                    c59567Tsa2.A01 = false;
                    c59567Tsa2.A00 = false;
                    u3pA00.invoke(c59567Tsa2);
                    C58572TUr c58572TUr = new C58572TUr(new S6F(u3pA00), new C58734Tbl(true, this.A02 + 1000000000), c59567Tsa2, false);
                    c58572TUr.A01 = true;
                    c58572TUr.A00 = this;
                    arrayListA0t.add(c58572TUr);
                }
                TS6 ts6 = T9h.A03;
                if (!C59567Tsa.A00(c59567Tsa, ts6) || arrayListA0t.isEmpty() || !c59567Tsa.A01 || (list = (List) AbstractC58467THl.A01(c59567Tsa, ts6)) == null || (str = (String) AbstractC12100Xa.A0V(list)) == null) {
                    return arrayListA0t;
                }
                C22373AkZ c22373AkZ = new C22373AkZ(str, 0);
                C59567Tsa c59567Tsa3 = new C59567Tsa();
                c59567Tsa3.A01 = false;
                c59567Tsa3.A00 = false;
                c22373AkZ.invoke(c59567Tsa3);
                C58572TUr c58572TUr2 = new C58572TUr(new S6F(c22373AkZ), new C58734Tbl(true, this.A02 + 2000000000), c59567Tsa3, false);
                c58572TUr2.A01 = true;
                c58572TUr2.A00 = this;
                arrayListA0t.add(0, c58572TUr2);
                return arrayListA0t;
            }
        }
        return C17700kr.A00;
    }

    public final boolean A0B() {
        if (!this.A01 && A0A(false, true).isEmpty()) {
            C58734Tbl c58734TblA0F = this.A04;
            while (true) {
                c58734TblA0F = c58734TblA0F.A0F();
                if (c58734TblA0F == null) {
                    return true;
                }
                C59567Tsa c59567TsaBCx = c58734TblA0F.BCx();
                if (c59567TsaBCx != null && c59567TsaBCx.A01) {
                    break;
                }
            }
        }
        return false;
    }
}
