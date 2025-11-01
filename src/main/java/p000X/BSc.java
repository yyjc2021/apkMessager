package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSc extends C0JW {
    public EnumC81693qi A00;
    public EnumC131656Hr A01;
    public C23943BRu A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static /* synthetic */ BSc A00(C23943BRu c23943BRu, BSc bSc, List list, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i & 1) != 0) {
            c23943BRu = bSc.A02;
        }
        boolean z5 = bSc.A05;
        boolean z6 = bSc.A06;
        boolean z7 = bSc.A04;
        if ((i & 16) != 0) {
            z = bSc.A08;
        }
        if ((i & 32) != 0) {
            list = bSc.A03;
        }
        if ((i & 64) != 0) {
            z2 = bSc.A09;
        }
        if ((i & 128) != 0) {
            z3 = bSc.A0A;
        }
        EnumC131656Hr enumC131656Hr = bSc.A01;
        EnumC81693qi enumC81693qi = bSc.A00;
        if ((i & 1024) != 0) {
            z4 = bSc.A07;
        }
        C24750yX.A0G(c23943BRu, 0);
        BSc bSc2 = new BSc();
        bSc2.A02 = c23943BRu;
        bSc2.A05 = z5;
        bSc2.A06 = z6;
        bSc2.A04 = z7;
        bSc2.A08 = z;
        bSc2.A03 = list;
        bSc2.A09 = z2;
        bSc2.A0A = z3;
        bSc2.A01 = enumC131656Hr;
        bSc2.A00 = enumC81693qi;
        bSc2.A07 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bSc2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSc) {
                BSc bSc = (BSc) obj;
                if (!C24750yX.areEqual(this.A02, bSc.A02) || this.A05 != bSc.A05 || this.A06 != bSc.A06 || this.A04 != bSc.A04 || this.A08 != bSc.A08 || !C24750yX.areEqual(this.A03, bSc.A03) || this.A09 != bSc.A09 || this.A0A != bSc.A0A || this.A01 != bSc.A01 || this.A00 != bSc.A00 || this.A07 != bSc.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A02), this.A05), this.A06), this.A04), this.A08) + AnonymousClass001.A00(this.A03)) * 31, this.A09), this.A0A) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A07);
    }
}
