package p000X;

import java.util.List;
import java.util.Set;

/* renamed from: X.BSx */
/* loaded from: classes6.dex */
public final class C23960BSx extends C0JW {
    public final BSQ A00;
    public final BSQ A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final List A07;
    public final Set A08;
    public final Set A09;
    public final boolean A0A;

    public C23960BSx(BSQ bsq, BSQ bsq2, String str, String str2, String str3, String str4, List list, List list2, Set set, Set set2, boolean z) {
        this.A02 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A01 = bsq;
        this.A07 = list;
        this.A06 = list2;
        this.A08 = set;
        this.A09 = set2;
        this.A00 = bsq2;
        this.A0A = z;
        this.A03 = str4;
    }

    public static final C23960BSx A00(BSQ bsq, BSQ bsq2, String str, String str2, String str3, String str4, List list, List list2, Set set, Set set2, boolean z) {
        C24750yX.A0G(list, 4);
        AbstractC93764aE.A14(list2, set, set2);
        return new C23960BSx(bsq, bsq2, str, str2, str3, str4, list, list2, set, set2, z);
    }

    public static C23960BSx A01(BSQ bsq, C23960BSx c23960BSx, String str, String str2, List list) {
        String str3 = c23960BSx.A05;
        Set set = c23960BSx.A08;
        Set set2 = c23960BSx.A09;
        return A00(bsq, c23960BSx.A00, str, str2, str3, c23960BSx.A03, list, list, set, set2, c23960BSx.A0A);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23960BSx) {
                C23960BSx c23960BSx = (C23960BSx) obj;
                if (!C24750yX.areEqual(this.A02, c23960BSx.A02) || !C24750yX.areEqual(this.A04, c23960BSx.A04) || !C24750yX.areEqual(this.A05, c23960BSx.A05) || !C24750yX.areEqual(this.A01, c23960BSx.A01) || !C24750yX.areEqual(this.A07, c23960BSx.A07) || !C24750yX.areEqual(this.A06, c23960BSx.A06) || !C24750yX.areEqual(this.A08, c23960BSx.A08) || !C24750yX.areEqual(this.A09, c23960BSx.A09) || !C24750yX.areEqual(this.A00, c23960BSx.A00) || this.A0A != c23960BSx.A0A || !C24750yX.areEqual(this.A03, c23960BSx.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A07, ((((((C18P.A05(this.A02) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31)))) + AnonymousClass001.A00(this.A00)) * 31, this.A0A) + AbstractC93734aB.A04(this.A03);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23960BSx() {
        C17700kr c17700kr = C17700kr.A00;
        C18170lm c18170lm = C18170lm.A00;
        this(null, null, null, null, null, null, c17700kr, c17700kr, c18170lm, c18170lm, false);
    }
}
