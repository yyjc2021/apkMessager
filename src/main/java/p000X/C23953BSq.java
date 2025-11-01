package p000X;

import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.BSq */
/* loaded from: classes6.dex */
public final class C23953BSq extends C0JW {

    /* renamed from: $t */
    public final int f1088$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23953BSq(int i) {
        this((P1N) null, (Integer) null, (LinkedHashMap) null, (List) null, 31);
        this.f1088$t = i;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f1088$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23953BSq)) {
                    return false;
                }
                C23953BSq c23953BSq = (C23953BSq) obj;
                if (c23953BSq.f1088$t != 0 || !C24750yX.areEqual(this.A01, c23953BSq.A01) || !C24750yX.areEqual(this.A00, c23953BSq.A00) || !C24750yX.areEqual(this.A02, c23953BSq.A02) || !C24750yX.areEqual(this.A03, c23953BSq.A03)) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = c23953BSq.A04;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23953BSq)) {
                    return false;
                }
                C23953BSq c23953BSq2 = (C23953BSq) obj;
                if (c23953BSq2.f1088$t != 1 || !C24750yX.areEqual(this.A04, c23953BSq2.A04) || !C24750yX.areEqual(this.A01, c23953BSq2.A01) || !C24750yX.areEqual(this.A02, c23953BSq2.A02) || this.A00 != c23953BSq2.A00) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c23953BSq2.A03;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        Object obj;
        switch (this.f1088$t) {
            case 0:
                iA03 = AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, ((AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00)) * 31));
                obj = this.A04;
                break;
            case 1:
                iA03 = AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A04))));
                obj = this.A03;
                break;
            default:
                return super.hashCode();
        }
        return C18N.A07(obj, iA03);
    }

    public C23953BSq(C22571Anq c22571Anq, BTN btn, BSb bSb, CLL cll, List list) {
        this.f1088$t = 1;
        AbstractC22361AkM.A0y(3, list, cll, btn);
        this.A04 = c22571Anq;
        this.A01 = bSb;
        this.A02 = list;
        this.A00 = cll;
        this.A03 = btn;
    }

    public C23953BSq(P1N p1n, Integer num, LinkedHashMap linkedHashMap, List list, int i) {
        this.f1088$t = 0;
        p1n = (i & 1) != 0 ? null : p1n;
        Integer num2 = (i & 2) == 0 ? num : null;
        C17700kr c17700kr = C17700kr.A00;
        list = (i & 8) != 0 ? c17700kr : list;
        linkedHashMap = (i & 16) != 0 ? C18N.A10() : linkedHashMap;
        this.f1088$t = 0;
        AbstractC22361AkM.A0y(3, c17700kr, list, linkedHashMap);
        this.A01 = p1n;
        this.A00 = num2;
        this.A02 = c17700kr;
        this.A03 = list;
        this.A04 = linkedHashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23953BSq(C22571Anq c22571Anq, BSb bSb, CLL cll, List list) {
        this(c22571Anq, new BTN(3, false), bSb, cll, list);
        this.f1088$t = 1;
    }
}
