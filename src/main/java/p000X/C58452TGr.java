package p000X;

/* renamed from: X.TGr */
/* loaded from: classes11.dex */
public final class C58452TGr {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C58734Tbl A04;
    public C56444S6t A05;
    public C56445S6u A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public static final void A00(C58452TGr c58452TGr, int i) {
        C58734Tbl c58734TblA0F;
        C58452TGr c58452TGr2;
        int i2 = c58452TGr.A01;
        c58452TGr.A01 = i;
        if (AnonymousClass001.A1O(i2) == (i == 0) || (c58734TblA0F = c58452TGr.A04.A0F()) == null || (c58452TGr2 = c58734TblA0F.A0Y) == null) {
            return;
        }
        int i3 = c58452TGr2.A01;
        int i4 = i3 + 1;
        if (i == 0) {
            i4 = i3 - 1;
        }
        A00(c58452TGr2, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        boolean z;
        boolean z2;
        Integer num = this.A04.A0Y.A07;
        if (num == C0RG.A0C || num == C0RG.A0N) {
            if (this.A06.A0N) {
                if (!this.A09) {
                    this.A09 = true;
                    z = this.A08;
                    if (!z) {
                        A03(this.A00 + 1);
                    }
                }
            } else if (!this.A08) {
                this.A08 = true;
                z = this.A09;
                if (!z) {
                }
            }
        }
        if (num == C0RG.A0N) {
            C56444S6t c56444S6t = this.A05;
            if (c56444S6t == null || !c56444S6t.A0D) {
                if (this.A0C) {
                    return;
                }
                this.A0C = true;
                z2 = this.A0D;
            } else {
                if (this.A0D) {
                    return;
                }
                this.A0D = true;
                z2 = this.A0C;
            }
            if (z2) {
                return;
            }
            A00(this, this.A01 + 1);
        }
    }

    public final void A02() {
        C56445S6u c56445S6u = this.A06;
        if ((c56445S6u.A0E != null || TUX.A0Q(c56445S6u).B4Q() != null) && c56445S6u.A0T) {
            c56445S6u.A0T = false;
            c56445S6u.A0E = TUX.A0Q(c56445S6u).B4Q();
            C58734Tbl c58734TblA0F = this.A04.A0F();
            if (c58734TblA0F != null) {
                C58734Tbl.A0C(c58734TblA0F, false, true, true);
            }
        }
        C56444S6t c56444S6t = this.A05;
        if (c56444S6t != null) {
            if (!(c56444S6t.A0A == null && TUX.A0O(c56444S6t).B4Q() == null) && c56444S6t.A0F) {
                c56444S6t.A0F = false;
                c56444S6t.A0A = TUX.A0O(c56444S6t).B4Q();
                C58734Tbl c58734Tbl = this.A04;
                boolean zA00 = AbstractC57410Smo.A00(c58734Tbl);
                C58734Tbl c58734TblA0F2 = c58734Tbl.A0F();
                if (zA00) {
                    if (c58734TblA0F2 != null) {
                        C58734Tbl.A0C(c58734TblA0F2, false, true, true);
                    }
                } else if (c58734TblA0F2 != null) {
                    C58734Tbl.A0B(c58734TblA0F2, false, true, true);
                }
            }
        }
    }

    public final void A03(int i) {
        C58734Tbl c58734TblA0F;
        C58452TGr c58452TGr;
        int i2 = this.A00;
        this.A00 = i;
        if (AnonymousClass001.A1O(i2) == (i == 0) || (c58734TblA0F = this.A04.A0F()) == null || (c58452TGr = c58734TblA0F.A0Y) == null) {
            return;
        }
        int i3 = c58452TGr.A00;
        int i4 = i3 + 1;
        if (i == 0) {
            i4 = i3 - 1;
        }
        c58452TGr.A03(i4);
    }
}
