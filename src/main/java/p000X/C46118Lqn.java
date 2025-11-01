package p000X;

import com.facebook.iabbwpextension.IABBwPExtension;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableMap;
import java.util.List;

/* renamed from: X.Lqn */
/* loaded from: classes9.dex */
public final class C46118Lqn extends C0JW {

    /* renamed from: $t */
    public final int f2765$t = 3;
    public final Object A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C46118Lqn(IABBwPExtension iABBwPExtension) {
        this(iABBwPExtension.A01, iABBwPExtension.A05, iABBwPExtension.A03, iABBwPExtension.A04, iABBwPExtension.A06);
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C46118Lqn) && ((C46118Lqn) obj).f2765$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        C46118Lqn c46118Lqn;
        String str;
        String str2;
        switch (this.f2765$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                C46118Lqn c46118Lqn2 = (C46118Lqn) obj;
                if (this.A00 != c46118Lqn2.A00 || !C24750yX.areEqual(this.A03, c46118Lqn2.A03) || !C24750yX.areEqual(this.A01, c46118Lqn2.A01) || !C24750yX.areEqual(this.A02, c46118Lqn2.A02)) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = c46118Lqn2.A04;
                return !C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                c46118Lqn = (C46118Lqn) obj;
                if (!C24750yX.areEqual(this.A02, c46118Lqn.A02) || !C24750yX.areEqual(this.A03, c46118Lqn.A03)) {
                    return false;
                }
                str = this.A01;
                str2 = c46118Lqn.A01;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c46118Lqn.A00;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                C46118Lqn c46118Lqn3 = (C46118Lqn) obj;
                if (!C24750yX.areEqual(this.A01, c46118Lqn3.A01) || !C24750yX.areEqual(this.A02, c46118Lqn3.A02) || !C24750yX.areEqual(this.A04, c46118Lqn3.A04) || !C24750yX.areEqual(this.A00, c46118Lqn3.A00)) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c46118Lqn3.A03;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 3:
            default:
                return super.equals(obj);
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                C46118Lqn c46118Lqn4 = (C46118Lqn) obj;
                if (!C24750yX.areEqual(this.A00, c46118Lqn4.A00) || !C24750yX.areEqual(this.A04, c46118Lqn4.A04) || !C24750yX.areEqual(this.A03, c46118Lqn4.A03) || !C24750yX.areEqual(this.A01, c46118Lqn4.A01)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c46118Lqn4.A02;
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
                c46118Lqn = (C46118Lqn) obj;
                if (!C24750yX.areEqual(this.A03, c46118Lqn.A03) || !C24750yX.areEqual(this.A01, c46118Lqn.A01) || !C24750yX.areEqual(this.A02, c46118Lqn.A02)) {
                    return false;
                }
                str = this.A04;
                str2 = c46118Lqn.A04;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iA04;
        int iA00;
        String str;
        switch (this.f2765$t) {
            case 0:
                Integer num = (Integer) this.A00;
                iA00 = ((((((C18Q.A03(num, PxM.A00(num)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31;
                str = this.A04;
                return iA00 + AbstractC93734aB.A04(str);
            case 1:
                iA04 = AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02));
                iA03 = C18P.A05(this.A01);
                return C18N.A07(this.A00, (iA04 + iA03) * 31);
            case 2:
                iA00 = (AnonymousClass001.A04(this.A04, (AbstractC93734aB.A03(this.A01) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
                str = this.A03;
                return iA00 + AbstractC93734aB.A04(str);
            case 3:
            default:
                return super.hashCode();
            case 4:
                iA00 = ((((((AnonymousClass001.A00(this.A00) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A01)) * 31;
                str = this.A02;
                return iA00 + AbstractC93734aB.A04(str);
            case 5:
                iA03 = (((AbstractC93734aB.A03(this.A03) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31;
                iA04 = AbstractC93734aB.A04(this.A04);
                return C18N.A07(this.A00, (iA04 + iA03) * 31);
        }
    }

    public String toString() {
        if (this.f2765$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BwPAdsInfo(bwPType=");
        Integer num = (Integer) this.A00;
        sbA0k.append(num != null ? PxM.A00(num) : StrictModeDI.empty);
        sbA0k.append(", initialUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", apiKey=");
        sbA0k.append(this.A01);
        sbA0k.append(", bauProductUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", pageName=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }

    public C46118Lqn(ImmutableMap immutableMap, String str, String str2, String str3, String str4) {
        C18P.A1J(str, str3);
        this.A01 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A00 = immutableMap;
        this.A03 = str4;
    }

    public C46118Lqn(Integer num, String str, String str2, String str3, String str4) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A04 = str4;
    }

    public C46118Lqn(ImmutableMap immutableMap, String str, String str2, String str3) {
        this(immutableMap, str, str2, str3, (String) null);
    }

    public C46118Lqn(String str, String str2, String str3, List list) {
        AbstractC165637oT.A11(1, str, str2, list);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A00 = list;
        this.A04 = C18O.A0j(";", list, null);
    }

    public C46118Lqn(String str, String str2, String str3, String str4, List list) {
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A04 = str4;
        this.A00 = list;
    }

    public C46118Lqn(C27122CpE c27122CpE, String str, String str2, String str3, String str4) {
        this.A00 = c27122CpE;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A01 = str4;
    }

    public C46118Lqn(Long l, String str, String str2, String str3, String str4) {
        this.A00 = l;
        this.A04 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A02 = str4;
    }
}
