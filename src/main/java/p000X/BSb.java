package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSb extends C0JW {
    public CWH A00;
    public Boolean A01;
    public Boolean A02;
    public Boolean A03;
    public List A04;
    public List A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public /* synthetic */ BSb(CWH cwh, Boolean bool, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        list = (i & 1) != 0 ? C17700kr.A00 : list;
        z = (i & 2) != 0 ? true : z;
        C17700kr c17700kr = C17700kr.A00;
        bool = (i & 32) != 0 ? false : bool;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? false : z3;
        if ((i & 256) != 0) {
            cwh = new CWH();
            cwh.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        z4 = (i & 512) != 0 ? false : z4;
        boolean z6 = (i & 1024) == 0 ? z5 : false;
        C18O.A1Q(list, 1, cwh);
        this.A04 = list;
        this.A08 = z;
        this.A02 = false;
        this.A05 = c17700kr;
        this.A03 = true;
        this.A01 = bool;
        this.A09 = z2;
        this.A06 = z3;
        this.A00 = cwh;
        this.A0A = z4;
        this.A07 = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ BSb A00(BSb bSb, Boolean bool, List list, int i, boolean z, boolean z2) {
        if ((i & 1) != 0) {
            list = bSb.A04;
        }
        if ((i & 2) != 0) {
            z = bSb.A08;
        }
        if ((i & 4) != 0) {
            bool = bSb.A02;
        }
        List list2 = bSb.A05;
        Boolean bool2 = bSb.A03;
        Boolean bool3 = bSb.A01;
        boolean z3 = bSb.A09;
        if ((i & 128) != 0) {
            z2 = bSb.A06;
        }
        CWH cwh = bSb.A00;
        boolean z4 = bSb.A0A;
        boolean z5 = bSb.A07;
        AbstractC165617oR.A1U(list, 0, cwh);
        BSb bSb2 = new BSb();
        bSb2.A04 = list;
        bSb2.A08 = z;
        bSb2.A02 = bool;
        bSb2.A05 = list2;
        bSb2.A03 = bool2;
        bSb2.A01 = bool3;
        bSb2.A09 = z3;
        bSb2.A06 = z2;
        bSb2.A00 = cwh;
        bSb2.A0A = z4;
        bSb2.A07 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bSb2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSb) {
                BSb bSb = (BSb) obj;
                if (!C24750yX.areEqual(this.A04, bSb.A04) || this.A08 != bSb.A08 || !C24750yX.areEqual(this.A02, bSb.A02) || !C24750yX.areEqual(this.A05, bSb.A05) || !C24750yX.areEqual(this.A03, bSb.A03) || !C24750yX.areEqual(this.A01, bSb.A01) || this.A09 != bSb.A09 || this.A06 != bSb.A06 || !C24750yX.areEqual(this.A00, bSb.A00) || this.A0A != bSb.A0A || this.A07 != bSb.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01((((((((AbstractC56782gY.A01(C18N.A06(this.A04), this.A08) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A09), this.A06)), this.A0A), this.A07);
    }

    public BSb() {
        this(null, null, null, 2047, false, false, false, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
