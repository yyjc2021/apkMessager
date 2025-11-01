package p000X;

import com.facebook.graphservice.interfaces.PaginableList;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class BTJ extends C0JW {

    /* renamed from: $t */
    public final int f1112$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTJ) && ((BTJ) obj).f1112$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        BTJ btj;
        Object obj6;
        Object obj7;
        switch (this.f1112$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                BTJ btj2 = (BTJ) obj;
                if (this.A02 != btj2.A02 || !C24750yX.areEqual(this.A01, btj2.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = btj2.A00;
                return !C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                BTJ btj3 = (BTJ) obj;
                if (this.A02 != btj3.A02 || !C24750yX.areEqual(this.A00, btj3.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = btj3.A01;
                return obj4 != obj5;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (!A00(i, obj)) {
                    return false;
                }
                btj = (BTJ) obj;
                if (!C24750yX.areEqual(this.A01, btj.A01)) {
                    return false;
                }
                obj6 = this.A00;
                obj7 = btj.A00;
                return !C24750yX.areEqual(obj6, obj7) && this.A02 == btj.A02;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                BTJ btj4 = (BTJ) obj;
                if (this.A02 != btj4.A02 || !C24750yX.areEqual(this.A00, btj4.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = btj4.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                btj = (BTJ) obj;
                if (this.A00 != btj.A00) {
                    return false;
                }
                obj6 = this.A01;
                obj7 = btj.A01;
                if (C24750yX.areEqual(obj6, obj7)) {
                    return false;
                }
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (!A00(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                if (!A00(7, obj)) {
                    return false;
                }
                BTJ btj5 = (BTJ) obj;
                if (!C24750yX.areEqual(this.A01, btj5.A01) || this.A02 != btj5.A02) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btj5.A00;
                if (obj4 != obj5) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                if (!A00(8, obj)) {
                    return false;
                }
                btj = (BTJ) obj;
                if (!C24750yX.areEqual(this.A00, btj.A00)) {
                    return false;
                }
                obj6 = this.A01;
                obj7 = btj.A01;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA06;
        Object obj;
        int iA01;
        String str;
        int iA04;
        int iHashCode;
        switch (this.f1112$t) {
            case 0:
                iA01 = AnonymousClass002.A03(this.A01, AbstractC93734aB.A06(this.A02));
                iA04 = this.A00.hashCode();
                return iA04 + iA01;
            case 1:
                iA04 = (AbstractC93734aB.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31;
                iA01 = AbstractC93734aB.A02(this.A01);
                return iA04 + iA01;
            case 2:
                iHashCode = AnonymousClass001.A00(this.A01) * 31;
                iA06 = AbstractC93734aB.A02(this.A00);
                iA01 = (iHashCode + iA06) * 31;
                iA04 = AbstractC56782gY.A02(this.A02);
                return iA04 + iA01;
            case 3:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                iHashCode = obj.hashCode();
                iA01 = (iHashCode + iA06) * 31;
                iA04 = AbstractC56782gY.A02(this.A02);
                return iA04 + iA01;
            case 4:
                iA04 = (AbstractC93734aB.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31;
                iA01 = AbstractC93734aB.A02(this.A01);
                return iA04 + iA01;
            case 5:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                iHashCode = obj.hashCode();
                iA01 = (iHashCode + iA06) * 31;
                iA04 = AbstractC56782gY.A02(this.A02);
                return iA04 + iA01;
            case 6:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                iHashCode = obj.hashCode();
                iA01 = (iHashCode + iA06) * 31;
                iA04 = AbstractC56782gY.A02(this.A02);
                return iA04 + iA01;
            case 7:
                iA01 = AbstractC56782gY.A01(C18N.A06(this.A01), this.A02);
                int iA012 = AnonymousClass001.A01(this.A00);
                switch (iA012) {
                    case 1:
                        str = "ERROR";
                        break;
                    case 2:
                        str = "COMPLETE";
                        break;
                    default:
                        str = "LOADING";
                        break;
                }
                iA04 = AbstractC22353AkE.A04(str, iA012);
                return iA04 + iA01;
            case 8:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                iHashCode = obj.hashCode();
                iA01 = (iHashCode + iA06) * 31;
                iA04 = AbstractC56782gY.A02(this.A02);
                return iA04 + iA01;
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTJ(int i) {
        this(new BTJ(null, 7), new BSl(), false);
        this.f1112$t = i;
        switch (i) {
            case 0:
                this.f1112$t = 0;
                this((List) C17700kr.A00, (Set) AbstractC165607oQ.A1B(), false);
                break;
            case 7:
                this(null, 7);
                break;
            default:
                this.f1112$t = 8;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTJ(Integer num, int i) {
        this(PaginableList.withoutPaging(ImmutableList.m410of()), (i & 4) != 0 ? C0RG.A0C : num, false);
        this.f1112$t = 7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTJ() {
        this((List) C17700kr.A00, (Set) AbstractC165607oQ.A1B(), false);
        this.f1112$t = 0;
    }

    public BTJ(Set set, Set set2, boolean z) {
        this.f1112$t = 3;
        C18P.A1I(set, set2);
        this.A01 = set;
        this.A00 = set2;
        this.A02 = z;
    }

    public BTJ(C53062Yh c53062Yh, InterfaceC78183kB interfaceC78183kB, boolean z) {
        this.f1112$t = 6;
        this.A01 = interfaceC78183kB;
        this.A00 = c53062Yh;
        this.A02 = z;
    }

    public BTJ(List list, Set set, boolean z) {
        this.f1112$t = 0;
        this.A02 = z;
        this.A01 = set;
        this.A00 = list;
    }

    public BTJ(BTJ btj, BSl bSl, boolean z) {
        this.f1112$t = 8;
        this.A00 = btj;
        this.A01 = bSl;
        this.A02 = z;
    }

    public BTJ(CLL cll, CharSequence charSequence, boolean z) {
        this.f1112$t = 5;
        C24750yX.A0G(charSequence, 2);
        this.A00 = cll;
        this.A01 = charSequence;
        this.A02 = z;
    }

    public BTJ(PaginableList paginableList, Integer num, boolean z) {
        this.f1112$t = 7;
        C24750yX.A0G(num, 3);
        this.A01 = paginableList;
        this.A02 = z;
        this.A00 = num;
    }

    public BTJ(int i, Object obj, Object obj2, boolean z) {
        this.f1112$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = z;
    }
}
