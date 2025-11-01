package p000X;

import android.text.SpannableString;
import java.util.List;

/* renamed from: X.BSv */
/* loaded from: classes6.dex */
public final class C23958BSv extends C0JW {

    /* renamed from: $t */
    public final int f1093$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23958BSv(BTR btr, Integer num, List list, int i, int i2) {
        BTR btr2 = btr;
        this.f1093$t = 1;
        this((i2 & 1) != 0 ? null : btr2, num, C0RG.A00, null, list, i, false);
    }

    public static /* synthetic */ C23958BSv A00(BTR btr, C23958BSv c23958BSv, Integer num, String str, int i, boolean z) {
        Integer num2 = num;
        boolean z2 = z;
        String str2 = str;
        BTR btr2 = btr;
        if ((i & 1) != 0) {
            btr2 = (BTR) c23958BSv.A02;
        }
        if ((i & 2) != 0) {
            str2 = c23958BSv.A05;
        }
        List list = (List) c23958BSv.A04;
        Integer num3 = (Integer) c23958BSv.A03;
        if ((i & 16) != 0) {
            z2 = c23958BSv.A06;
        }
        if ((i & 32) != 0) {
            num2 = (Integer) c23958BSv.A01;
        }
        int i2 = c23958BSv.A00;
        C24750yX.A0J(list, num3);
        C24750yX.A0G(num2, 5);
        return new C23958BSv(btr2, num3, num2, str2, list, i2, z2);
    }

    public boolean equals(Object obj) {
        if (this.f1093$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C23958BSv)) {
                return false;
            }
            C23958BSv c23958BSv = (C23958BSv) obj;
            return c23958BSv.f1093$t == 1 && C24750yX.areEqual(this.A02, c23958BSv.A02) && C24750yX.areEqual(this.A05, c23958BSv.A05) && C24750yX.areEqual(this.A04, c23958BSv.A04) && this.A03 == c23958BSv.A03 && this.A06 == c23958BSv.A06 && this.A01 == c23958BSv.A01 && this.A00 == c23958BSv.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23958BSv)) {
            return false;
        }
        C23958BSv c23958BSv2 = (C23958BSv) obj;
        return c23958BSv2.f1093$t == 0 && C24750yX.areEqual(this.A05, c23958BSv2.A05) && C24750yX.areEqual(this.A04, c23958BSv2.A04) && this.A00 == c23958BSv2.A00 && C24750yX.areEqual(this.A03, c23958BSv2.A03) && C24750yX.areEqual(this.A02, c23958BSv2.A02) && this.A06 == c23958BSv2.A06 && C24750yX.areEqual(this.A01, c23958BSv2.A01);
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        if (this.f1093$t != 0) {
            int iA03 = AnonymousClass002.A03(this.A04, ((AnonymousClass001.A00(this.A02) * 31) + AbstractC93734aB.A04(this.A05)) * 31);
            int iA012 = AnonymousClass001.A01(this.A03);
            iA01 = (AbstractC56782gY.A01(AbstractC93754aD.A05(1 != iA012 ? "PILLS_ABOVE_COMPOSER" : "DICE", iA012, iA03), this.A06) + AbstractC26452Cdj.A00((Integer) this.A01)) * 31;
            iHashCode = this.A00;
        } else {
            iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, (((((AbstractC93734aB.A03(this.A05) + AnonymousClass001.A00(this.A04)) * 31) + this.A00) * 31) + AbstractC93734aB.A02(this.A03)) * 31), this.A06);
            iHashCode = this.A01.hashCode();
        }
        return iA01 + iHashCode;
    }

    public C23958BSv(BTR btr, Integer num, Integer num2, String str, List list, int i, boolean z) {
        this.f1093$t = 1;
        C24750yX.A0G(list, 3);
        this.A02 = btr;
        this.A05 = str;
        this.A04 = list;
        this.A03 = num;
        this.A06 = z;
        this.A01 = num2;
        this.A00 = i;
    }

    public C23958BSv(SpannableString spannableString, BSa bSa, Integer num, String str, List list, boolean z) {
        this.f1093$t = 0;
        this.A05 = str;
        this.A04 = num;
        this.A00 = 2132026276;
        this.A03 = bSa;
        this.A02 = list;
        this.A06 = z;
        this.A01 = spannableString;
    }
}
