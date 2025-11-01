package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes8.dex */
public final class IFB extends C0JW {
    public final int A00;
    public final EKZ A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    @NeverInline
    public IFB(EKZ ekz, Integer num, String str, String str2, String str3, List list, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0J(str, list);
        C24750yX.A0G(num, 7);
        this.A09 = z;
        this.A05 = str;
        this.A06 = list;
        this.A01 = ekz;
        this.A00 = i;
        this.A07 = z2;
        this.A02 = num;
        this.A04 = str2;
        this.A03 = str3;
        this.A08 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFB) {
                IFB ifb = (IFB) obj;
                if (this.A09 != ifb.A09 || !C24750yX.areEqual(this.A05, ifb.A05) || !C24750yX.areEqual(this.A06, ifb.A06) || !C24750yX.areEqual(this.A01, ifb.A01) || this.A00 != ifb.A00 || this.A07 != ifb.A07 || this.A02 != ifb.A02 || !C24750yX.areEqual(this.A04, ifb.A04) || !C24750yX.areEqual(this.A03, ifb.A03) || this.A08 != ifb.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01((((AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A05, AbstractC93734aB.A06(this.A09))) + AnonymousClass001.A00(this.A01)) * 31) + this.A00) * 31, this.A07);
        int iIntValue = this.A02.intValue();
        return AbstractC93734aB.A00((((AbstractC93754aD.A05(1 != iIntValue ? "FB_MSGR" : "INSTAGRAM", iIntValue, iA01) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03)) * 31, this.A08);
    }

    public IFB() {
        this(null, C0RG.A00, "", null, null, AnonymousClass001.A0t(), 0, false, false, false);
    }
}
