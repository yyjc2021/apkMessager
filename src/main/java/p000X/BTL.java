package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BTL extends C0JW {

    /* renamed from: $t */
    public final int f1114$t;
    public String A00;
    public boolean A01;
    public final Object A02;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTL) && ((BTL) obj).f1114$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        BTL btl;
        BTL btl2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        int i3;
        switch (this.f1114$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (A00(i, obj)) {
                    return false;
                }
                btl = (BTL) obj;
                if (!C24750yX.areEqual(this.A00, btl.A00) || this.A01 != btl.A01) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = btl.A02;
                return C24750yX.areEqual(obj4, obj5);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                btl2 = (BTL) obj;
                if (!C24750yX.areEqual(this.A00, btl2.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btl2.A02;
                if (!C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                return this.A01 == btl2.A01;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                btl = (BTL) obj;
                if (this.A01 != btl.A01 || !C24750yX.areEqual(this.A00, btl.A00)) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = btl.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                btl2 = (BTL) obj;
                if (!C24750yX.areEqual(this.A00, btl2.A00) || this.A02 != btl2.A02) {
                    return false;
                }
                if (this.A01 == btl2.A01) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (!A00(i2, obj)) {
                    return false;
                }
                BTL btl3 = (BTL) obj;
                if (!C24750yX.areEqual(this.A02, btl3.A02) || this.A01 != btl3.A01) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btl3.A00;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (!A00(i2, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i3 = 7;
                if (A00(i3, obj)) {
                    return false;
                }
                btl2 = (BTL) obj;
                if (!C24750yX.areEqual(this.A02, btl2.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = btl2.A00;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                if (this.A01 == btl2.A01) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i3 = 8;
                if (A00(i3, obj)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i2 = 9;
                if (!A00(i2, obj)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA00;
        int iA04;
        int iA01;
        int iHashCode;
        switch (this.f1114$t) {
            case 0:
            case 1:
                iA01 = AbstractC56782gY.A01(AbstractC93734aB.A03(this.A00), this.A01);
                iHashCode = this.A02.hashCode();
                return iHashCode + iA01;
            case 2:
                iA04 = AbstractC93734aB.A03(this.A00);
                iA00 = this.A02.hashCode();
                iA01 = (iA00 + iA04) * 31;
                iHashCode = AbstractC56782gY.A02(this.A01);
                return iHashCode + iA01;
            case 3:
                iHashCode = (AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00)) * 31;
                iA01 = AbstractC93734aB.A02(this.A02);
                return iHashCode + iA01;
            case 4:
                iA04 = AbstractC93734aB.A03(this.A00);
                iA00 = AbstractC26452Cdj.A00((Integer) this.A02);
                iA01 = (iA00 + iA04) * 31;
                iHashCode = AbstractC56782gY.A02(this.A01);
                return iHashCode + iA01;
            case 5:
            case 6:
            case 9:
                iA01 = AbstractC56782gY.A01(C18N.A06(this.A02), this.A01);
                iHashCode = this.A00.hashCode();
                return iHashCode + iA01;
            case 7:
                iA04 = C18N.A06(this.A02);
                iA00 = this.A00.hashCode();
                iA01 = (iA00 + iA04) * 31;
                iHashCode = AbstractC56782gY.A02(this.A01);
                return iHashCode + iA01;
            case 8:
                iA00 = AnonymousClass001.A00(this.A02) * 31;
                iA04 = AbstractC93734aB.A04(this.A00);
                iA01 = (iA00 + iA04) * 31;
                iHashCode = AbstractC56782gY.A02(this.A01);
                return iHashCode + iA01;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        if (2 - this.f1114$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityWithNotificationSettingData(communityName=");
        sbA0k.append(this.A00);
        sbA0k.append(", notificationSettingData=");
        sbA0k.append(this.A02);
        sbA0k.append(", isCommunityHidden=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTL() {
        this((Object) null, (String) null, 8, false);
        this.f1114$t = 8;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTL(int i) {
        this((Object) null, (String) null, 8, false);
        this.f1114$t = i;
        if (5 - i != 0) {
            this.f1114$t = 8;
        } else {
            this.f1114$t = 5;
            this("", (List) C17700kr.A00, 5, false);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTL(String str, List list, DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z) {
        this("", (List) C17700kr.A00, 5, false);
        this.f1114$t = 5;
    }

    public BTL(BTF btf, String str, boolean z) {
        this.f1114$t = 2;
        C24750yX.A0G(btf, 2);
        this.A00 = str;
        this.A02 = btf;
        this.A01 = z;
    }

    public BTL(String str, Function0 function0, boolean z) {
        this.f1114$t = 0;
        C18P.A1J(str, function0);
        this.A00 = str;
        this.A01 = z;
        this.A02 = function0;
    }

    public BTL(Integer num, String str, boolean z) {
        this.f1114$t = 4;
        this.A00 = str;
        this.A02 = num;
        this.A01 = z;
    }

    public BTL(String str, List list, int i, boolean z) {
        this.f1114$t = 5;
        this.A02 = list;
        this.A01 = z;
        this.A00 = str;
    }

    public BTL(String str, Function0 function0, int i, boolean z) {
        this.f1114$t = 9;
        this.A02 = function0;
        this.A01 = z;
        this.A00 = str;
    }

    public BTL(Number number, String str, boolean z) {
        this.f1114$t = 1;
        C24750yX.A0G(number, 3);
        this.A00 = str;
        this.A01 = z;
        this.A02 = number;
    }

    @NeverInline
    public BTL(String str, List list, boolean z) {
        this.f1114$t = 7;
        C24750yX.A0G(str, 2);
        this.A02 = list;
        this.A00 = str;
        this.A01 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTL(String str, List list) {
        this(str, list, false);
        this.f1114$t = 7;
    }

    public BTL(Object obj, String str, int i, boolean z) {
        this.f1114$t = i;
        this.A02 = obj;
        this.A01 = z;
        this.A00 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTL(String str, Function0 function0) {
        this(str, function0, true);
        this.f1114$t = 0;
    }
}
