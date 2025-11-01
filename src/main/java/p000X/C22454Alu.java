package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.Alu */
/* loaded from: classes6.dex */
public final class C22454Alu extends C0JW {

    /* renamed from: $t */
    public final int f926$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22454Alu(int i) {
        this();
        this.f926$t = i;
        if (i != 0) {
        } else {
            this((String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        }
    }

    public static /* synthetic */ C22454Alu A00(C22454Alu c22454Alu, String str, String str2, List list, List list2, List list3, List list4, List list5, int i) {
        List list6 = list5;
        String str3 = str2;
        List list7 = list4;
        List list8 = list3;
        List list9 = list2;
        List list10 = list;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c22454Alu.A06;
        }
        Map map = (Map) c22454Alu.A00;
        if ((i & 4) != 0) {
            list10 = (List) c22454Alu.A02;
        }
        if ((i & 8) != 0) {
            list9 = (List) c22454Alu.A05;
        }
        if ((i & 16) != 0) {
            list8 = (List) c22454Alu.A03;
        }
        if ((i & 32) != 0) {
            list7 = (List) c22454Alu.A01;
        }
        if ((i & 64) != 0) {
            str3 = c22454Alu.A07;
        }
        if ((i & 128) != 0) {
            list6 = (List) c22454Alu.A04;
        }
        boolean z = c22454Alu.A08;
        C24750yX.A0G(str4, 0);
        AbstractC22363AkO.A1U(map, list10, list9, list8);
        C18O.A1P(list7, 5, list6);
        return new C22454Alu(str4, str3, list10, list9, list8, list7, list6, map, z);
    }

    public boolean equals(Object obj) {
        switch (this.f926$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22454Alu)) {
                    return false;
                }
                C22454Alu c22454Alu = (C22454Alu) obj;
                return c22454Alu.f926$t == 0 && C24750yX.areEqual(this.A06, c22454Alu.A06) && C24750yX.areEqual(this.A00, c22454Alu.A00) && C24750yX.areEqual(this.A02, c22454Alu.A02) && C24750yX.areEqual(this.A05, c22454Alu.A05) && C24750yX.areEqual(this.A03, c22454Alu.A03) && C24750yX.areEqual(this.A01, c22454Alu.A01) && C24750yX.areEqual(this.A07, c22454Alu.A07) && C24750yX.areEqual(this.A04, c22454Alu.A04) && this.A08 == c22454Alu.A08;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22454Alu)) {
                    return false;
                }
                C22454Alu c22454Alu2 = (C22454Alu) obj;
                return c22454Alu2.f926$t == 1 && C24750yX.areEqual(this.A07, c22454Alu2.A07) && C24750yX.areEqual(this.A02, c22454Alu2.A02) && C24750yX.areEqual(this.A04, c22454Alu2.A04) && C24750yX.areEqual(this.A03, c22454Alu2.A03) && C24750yX.areEqual(this.A05, c22454Alu2.A05) && C24750yX.areEqual(this.A00, c22454Alu2.A00) && C24750yX.areEqual(this.A01, c22454Alu2.A01) && this.A08 == c22454Alu2.A08 && C24750yX.areEqual(this.A06, c22454Alu2.A06);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f926$t) {
            case 0:
                return AbstractC93734aB.A00(AnonymousClass002.A03(this.A04, (AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A06)))))) + C18P.A05(this.A07)) * 31), this.A08);
            case 1:
                return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, C18P.A05(this.A07) * 31)))))), this.A08) + AbstractC93734aB.A04(this.A06);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22454Alu(String str, String str2, List list, List list2, List list3, List list4, List list5, Map map, int i) {
        List list6 = list5;
        String str3 = str2;
        List list7 = list4;
        List list8 = list3;
        List list9 = list2;
        List list10 = list;
        Map mapA0E = map;
        String str4 = str;
        this.f926$t = 0;
        str4 = (i & 1) != 0 ? "ONLY_ME" : str4;
        mapA0E = (i & 2) != 0 ? C05A.A0E() : mapA0E;
        this(str4, (i & 64) != 0 ? null : str3, (i & 4) != 0 ? C17700kr.A00 : list10, (i & 8) != 0 ? C17700kr.A00 : list9, (i & 16) != 0 ? C17700kr.A00 : list8, (i & 32) != 0 ? C17700kr.A00 : list7, (i & 128) != 0 ? C17700kr.A00 : list6, mapA0E, false);
    }

    public C22454Alu(String str, String str2, List list, List list2, List list3, List list4, List list5, Map map, boolean z) {
        this.f926$t = 0;
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A1V(map, list, list2, list3, list4);
        C24750yX.A0G(list5, 8);
        this.A06 = str;
        this.A00 = map;
        this.A02 = list;
        this.A05 = list2;
        this.A03 = list3;
        this.A01 = list4;
        this.A07 = str2;
        this.A04 = list5;
        this.A08 = z;
    }

    public C22454Alu(String str, String str2, List list, List list2, List list3, List list4, List list5, List list6, boolean z) {
        this.f926$t = 1;
        AbstractC93764aE.A0k(2, list, list2, list3);
        C24750yX.A0G(list4, 5);
        this.A07 = str;
        this.A02 = list;
        this.A04 = list2;
        this.A03 = list3;
        this.A05 = list4;
        this.A00 = list5;
        this.A01 = list6;
        this.A08 = z;
        this.A06 = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22454Alu() {
        this.f926$t = 1;
        C17700kr c17700kr = C17700kr.A00;
        this((String) null, (String) null, (List) c17700kr, (List) c17700kr, (List) c17700kr, (List) c17700kr, (List) AnonymousClass001.A0t(), (List) AnonymousClass001.A0t(), false);
    }
}
