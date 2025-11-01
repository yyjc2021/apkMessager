package p000X;

import android.net.Uri;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Date;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTH extends C0JW {

    /* renamed from: $t */
    public final int f1110$t = 1;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public BTH(P1A p1a, P1A p1a2, String str, String str2, String str3) {
        C18P.A1J(str, p1a);
        this.A04 = str;
        this.A03 = str2;
        this.A01 = p1a;
        this.A00 = p1a2;
        this.A02 = str3;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTH) && ((BTH) obj).f1110$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        BTH bth;
        String str;
        String str2;
        switch (this.f1110$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                BTH bth2 = (BTH) obj;
                if (!C24750yX.areEqual(this.A04, bth2.A04) || !C24750yX.areEqual(this.A03, bth2.A03) || !C24750yX.areEqual(this.A01, bth2.A01) || !C24750yX.areEqual(this.A00, bth2.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = bth2.A02;
                return C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                BTH bth3 = (BTH) obj;
                if (!C24750yX.areEqual(this.A00, bth3.A00) || !C24750yX.areEqual(this.A04, bth3.A04) || !C24750yX.areEqual(this.A02, bth3.A02) || !C24750yX.areEqual(this.A03, bth3.A03)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bth3.A01;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                BTH bth4 = (BTH) obj;
                if (!C24750yX.areEqual(this.A02, bth4.A02) || !C24750yX.areEqual(this.A00, bth4.A00) || !C24750yX.areEqual(this.A01, bth4.A01) || !C24750yX.areEqual(this.A04, bth4.A04)) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = bth4.A03;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                bth = (BTH) obj;
                if (!C24750yX.areEqual(this.A01, bth.A01) || !C24750yX.areEqual(this.A00, bth.A00) || !C24750yX.areEqual(this.A03, bth.A03)) {
                    return false;
                }
                str = this.A02;
                str2 = bth.A02;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = bth.A04;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                BTH bth5 = (BTH) obj;
                if (!C24750yX.areEqual(this.A02, bth5.A02) || !C24750yX.areEqual(this.A04, bth5.A04) || !C24750yX.areEqual(this.A03, bth5.A03) || !C24750yX.areEqual(this.A01, bth5.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bth5.A00;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                BTH bth6 = (BTH) obj;
                return C24750yX.areEqual(this.A04, bth6.A04) && C24750yX.areEqual(this.A02, bth6.A02) && C24750yX.areEqual(this.A03, bth6.A03) && C24750yX.areEqual(this.A01, bth6.A01) && this.A00 == bth6.A00;
            default:
                if (this == obj) {
                    return true;
                }
                if (!A00(6, obj)) {
                    return false;
                }
                bth = (BTH) obj;
                if (!C24750yX.areEqual(this.A01, bth.A01) || this.A00 != bth.A00 || !C24750yX.areEqual(this.A02, bth.A02)) {
                    return false;
                }
                str = this.A03;
                str2 = bth.A03;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA05;
        int iA04;
        Object obj;
        int iA00;
        String str;
        String str2;
        String str3;
        switch (this.f1110$t) {
            case 0:
                iA05 = AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04))));
                iA04 = C18P.A05(this.A02);
                break;
            case 1:
                iA04 = (((AnonymousClass001.A04(this.A04, AnonymousClass001.A00(this.A00) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31;
                obj = this.A01;
                iA05 = AbstractC93734aB.A02(obj);
                break;
            case 2:
                iA04 = (AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02))) + C18P.A05(this.A04)) * 31;
                str2 = this.A03;
                iA05 = AbstractC93734aB.A04(str2);
                break;
            case 3:
                iA00 = ((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31;
                str = this.A02;
                iA04 = (iA00 + C18P.A05(str)) * 31;
                str2 = this.A04;
                iA05 = AbstractC93734aB.A04(str2);
                break;
            case 4:
                iA04 = AnonymousClass002.A03(this.A01, (AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A03)) * 31);
                obj = this.A00;
                iA05 = AbstractC93734aB.A02(obj);
                break;
            case 5:
                iA05 = ((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31;
                int iA01 = AnonymousClass001.A01(this.A00);
                iA04 = AbstractC22353AkE.A04(1 != iA01 ? "DIGEST" : "LOOKUP", iA01);
                break;
            default:
                int iA002 = AnonymousClass001.A00(this.A01) * 31;
                int iA012 = AnonymousClass001.A01(this.A00);
                switch (iA012) {
                    case 1:
                        str3 = "MEDIUM";
                        break;
                    case 2:
                        str3 = "LARGE";
                        break;
                    default:
                        str3 = "SMALL";
                        break;
                }
                iA00 = (AbstractC93754aD.A05(str3, iA012, iA002) + C18P.A05(this.A02)) * 31;
                str = this.A03;
                iA04 = (iA00 + C18P.A05(str)) * 31;
                str2 = this.A04;
                iA05 = AbstractC93734aB.A04(str2);
                break;
        }
        return iA05 + iA04;
    }

    public BTH(Long l, Long l2, String str, String str2, String str3) {
        this.A01 = l;
        this.A00 = l2;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
    }

    public BTH(String str, String str2, String str3) {
        this((BT1) null, str, str2, str3, (List) null);
    }

    @NeverInline
    public BTH(UserKey userKey, Integer num, String str, String str2, String str3) {
        this.A01 = userKey;
        this.A00 = num;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
    }

    public BTH(Object obj, String str, String str2, String str3, Date date) {
        C18P.A1I(str, str2);
        this.A02 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A01 = date;
        this.A00 = obj;
    }

    public BTH(Uri uri, Integer num, String str, String str2, String str3) {
        C24750yX.A0G(num, 5);
        this.A04 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A01 = uri;
        this.A00 = num;
    }

    public BTH(BT1 bt1, String str, String str2, String str3, List list) {
        C24750yX.A0G(str, 2);
        this.A00 = bt1;
        this.A04 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A01 = list;
    }

    public BTH(String str, String str2, String str3, List list, List list2) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = list;
        this.A01 = list2;
        this.A04 = str2;
        this.A03 = str3;
    }
}
