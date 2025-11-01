package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DAV {
    public BRL A00;
    public C61Y A01;

    public DAV() {
        BRL brl = new BRL();
        brl.A05 = false;
        brl.A07 = false;
        brl.A03 = false;
        brl.A04 = true;
        brl.A06 = false;
        brl.A02 = null;
        brl.A01 = null;
        brl.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = brl;
    }

    @NeverInline
    public static BRL A00(BRL brl, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = brl.A06;
        String str = brl.A02;
        Long l = brl.A01;
        CQB cqb = brl.A00;
        BRL brl2 = new BRL();
        brl2.A05 = z;
        brl2.A07 = z2;
        brl2.A03 = z3;
        brl2.A04 = z4;
        brl2.A06 = z5;
        brl2.A02 = str;
        brl2.A01 = l;
        brl2.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return brl2;
    }

    public static BRL A01(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        BRL brl = new BRL();
        brl.A05 = z;
        brl.A07 = z2;
        brl.A03 = z3;
        brl.A04 = z4;
        brl.A06 = z5;
        return brl;
    }

    public static DAV A02(C28358DWb c28358DWb, boolean z) {
        ((DAV) c28358DWb.A0O.getValue()).A07(z);
        return (DAV) c28358DWb.A0O.getValue();
    }

    @NeverInline
    public static void A03(C28357DWa c28357DWa, boolean z) {
        ((DAV) c28357DWa.A0M.getValue()).A07(z);
        C28357DWa.A00(c28357DWa).A03(z);
    }

    public final void A04(CQB cqb) {
        C24750yX.A0G(cqb, 0);
        BRL brl = this.A00;
        boolean z = brl.A05;
        boolean z2 = brl.A07;
        boolean z3 = brl.A03;
        boolean z4 = brl.A04;
        boolean z5 = brl.A06;
        String str = brl.A02;
        Long l = brl.A01;
        BRL brlA01 = A01(z, z2, z3, z4, z5);
        brlA01.A02 = str;
        brlA01.A01 = l;
        brlA01.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = brlA01;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA01);
        }
    }

    public final void A05(Long l) {
        BRL brl = this.A00;
        boolean z = brl.A05;
        boolean z2 = brl.A07;
        boolean z3 = brl.A03;
        boolean z4 = brl.A04;
        boolean z5 = brl.A06;
        String str = brl.A02;
        CQB cqb = brl.A00;
        BRL brlA01 = A01(z, z2, z3, z4, z5);
        brlA01.A02 = str;
        brlA01.A01 = l;
        brlA01.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = brlA01;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA01);
        }
    }

    public final void A06(String str) {
        BRL brl = this.A00;
        boolean z = brl.A05;
        boolean z2 = brl.A07;
        boolean z3 = brl.A03;
        boolean z4 = brl.A04;
        boolean z5 = brl.A06;
        Long l = brl.A01;
        CQB cqb = brl.A00;
        BRL brlA01 = A01(z, z2, z3, z4, z5);
        brlA01.A02 = str;
        brlA01.A01 = l;
        brlA01.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = brlA01;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA01);
        }
    }

    public final void A07(boolean z) {
        BRL brl = this.A00;
        BRL brlA00 = A00(brl, z, brl.A07, brl.A03, brl.A04);
        this.A00 = brlA00;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA00);
        }
    }

    public final void A08(boolean z) {
        BRL brl = this.A00;
        boolean z2 = brl.A05;
        boolean z3 = brl.A07;
        boolean z4 = brl.A03;
        boolean z5 = brl.A04;
        String str = brl.A02;
        Long l = brl.A01;
        CQB cqb = brl.A00;
        BRL brlA01 = A01(z2, z3, z4, z5, z);
        brlA01.A02 = str;
        brlA01.A01 = l;
        brlA01.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = brlA01;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA01);
        }
    }

    public final void A09(boolean z) {
        BRL brl = this.A00;
        BRL brlA00 = A00(brl, brl.A05, z, brl.A03, brl.A04);
        this.A00 = brlA00;
        C61Y c61y = this.A01;
        if (c61y != null) {
            c61y.A00(brlA00);
        }
    }
}
