package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.Akh */
/* loaded from: classes6.dex */
public final class C22381Akh extends C0JW {

    /* renamed from: $t */
    public final int f862$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final boolean A08;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22381Akh(int i) {
        this((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        this.f862$t = i;
    }

    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "GENERATING";
                break;
            case 2:
                str = "GENERATED_IMAGE_SELECTION";
                break;
            default:
                str = "ENTER_PROMPT";
                break;
        }
        return AbstractC22353AkE.A04(str, iIntValue);
    }

    public static /* synthetic */ C22381Akh A01(C22685Apl c22685Apl, BTL btl, C23958BSv c23958BSv, C22381Akh c22381Akh, Integer num, Integer num2, String str, int i, boolean z) {
        String str2 = str;
        boolean z2 = z;
        C23958BSv c23958BSv2 = c23958BSv;
        C22685Apl c22685Apl2 = c22685Apl;
        Integer num3 = num2;
        BTL btl2 = btl;
        Integer num4 = num;
        if ((i & 1) != 0) {
            num4 = (Integer) c22381Akh.A05;
        }
        if ((i & 2) != 0) {
            num3 = (Integer) c22381Akh.A06;
        }
        Integer num5 = (Integer) c22381Akh.A03;
        BTR btr = (BTR) c22381Akh.A02;
        if ((i & 16) != 0) {
            c23958BSv2 = (C23958BSv) c22381Akh.A00;
        }
        if ((i & 32) != 0) {
            btl2 = (BTL) c22381Akh.A01;
        }
        if ((i & 64) != 0) {
            c22685Apl2 = (C22685Apl) c22381Akh.A04;
        }
        if ((i & 128) != 0) {
            z2 = c22381Akh.A08;
        }
        if ((i & 256) != 0) {
            str2 = c22381Akh.A07;
        }
        C18O.A1M(num4, 0, c23958BSv2);
        return new C22381Akh(c22685Apl2, btr, btl2, c23958BSv2, num4, num3, num5, str2, z2);
    }

    public boolean equals(Object obj) {
        switch (this.f862$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22381Akh)) {
                    return false;
                }
                C22381Akh c22381Akh = (C22381Akh) obj;
                return c22381Akh.f862$t == 0 && this.A06 == c22381Akh.A06 && C24750yX.areEqual(this.A01, c22381Akh.A01) && C24750yX.areEqual(this.A00, c22381Akh.A00) && C24750yX.areEqual(this.A05, c22381Akh.A05) && C24750yX.areEqual(this.A03, c22381Akh.A03) && C24750yX.areEqual(this.A02, c22381Akh.A02) && C24750yX.areEqual(this.A07, c22381Akh.A07) && C24750yX.areEqual(this.A04, c22381Akh.A04) && this.A08 == c22381Akh.A08;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22381Akh)) {
                    return false;
                }
                C22381Akh c22381Akh2 = (C22381Akh) obj;
                return c22381Akh2.f862$t == 1 && this.A05 == c22381Akh2.A05 && this.A06 == c22381Akh2.A06 && this.A03 == c22381Akh2.A03 && C24750yX.areEqual(this.A02, c22381Akh2.A02) && C24750yX.areEqual(this.A00, c22381Akh2.A00) && C24750yX.areEqual(this.A01, c22381Akh2.A01) && C24750yX.areEqual(this.A04, c22381Akh2.A04) && this.A08 == c22381Akh2.A08 && C24750yX.areEqual(this.A07, c22381Akh2.A07);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f862$t) {
            case 0:
                return AbstractC93734aB.A00(AnonymousClass002.A03(this.A04, (AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A00(this.A06) * 31))))) + AbstractC93734aB.A04(this.A07)) * 31), this.A08);
            case 1:
                int iA00 = A00((Integer) this.A05) * 31;
                Integer num = (Integer) this.A06;
                int iA002 = (iA00 + (num == null ? 0 : A00(num))) * 31;
                Integer num2 = (Integer) this.A03;
                return AbstractC56782gY.A01((((AnonymousClass002.A03(this.A00, (((iA002 + (num2 == null ? 0 : A00(num2))) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A08) + AbstractC93734aB.A04(this.A07);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22381Akh(C22685Apl c22685Apl, BTR btr, C23958BSv c23958BSv, Integer num, int i) {
        C22685Apl c22685Apl2 = c22685Apl;
        BTR btr2 = btr;
        this.f862$t = 1;
        this((i & 64) != 0 ? null : c22685Apl2, (i & 8) != 0 ? null : btr2, (BTL) null, c23958BSv, num, (Integer) null, (Integer) null, (String) null, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22381Akh(EnumC25983CMd enumC25983CMd, String str, List list, List list2, List list3, List list4, List list5, Map map, int i) {
        List list6 = list5;
        String str2 = str;
        List list7 = list4;
        List list8 = list3;
        List list9 = list2;
        List list10 = list;
        Map mapA0E = map;
        EnumC25983CMd enumC25983CMd2 = enumC25983CMd;
        this.f862$t = 0;
        enumC25983CMd2 = (i & 1) != 0 ? EnumC25983CMd.ONLY_ME : enumC25983CMd2;
        mapA0E = (i & 2) != 0 ? C05A.A0E() : mapA0E;
        this(enumC25983CMd2, (i & 64) != 0 ? null : str2, (i & 4) != 0 ? C17700kr.A00 : list10, (i & 8) != 0 ? C17700kr.A00 : list9, (i & 16) != 0 ? C17700kr.A00 : list8, (i & 32) != 0 ? C17700kr.A00 : list7, (i & 128) != 0 ? C17700kr.A00 : list6, mapA0E, false);
    }

    public C22381Akh(EnumC25983CMd enumC25983CMd, String str, List list, List list2, List list3, List list4, List list5, Map map, boolean z) {
        this.f862$t = 0;
        AbstractC22363AkO.A1V(map, list, list2, list3, list4);
        C24750yX.A0G(list5, 8);
        this.A06 = enumC25983CMd;
        this.A01 = map;
        this.A00 = list;
        this.A05 = list2;
        this.A03 = list3;
        this.A02 = list4;
        this.A07 = str;
        this.A04 = list5;
        this.A08 = z;
    }

    public C22381Akh(C22685Apl c22685Apl, BTR btr, BTL btl, C23958BSv c23958BSv, Integer num, Integer num2, Integer num3, String str, boolean z) {
        this.f862$t = 1;
        this.A05 = num;
        this.A06 = num2;
        this.A03 = num3;
        this.A02 = btr;
        this.A00 = c23958BSv;
        this.A01 = btl;
        this.A04 = c22685Apl;
        this.A08 = z;
        this.A07 = str;
    }
}
