package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTD extends C0JW {

    /* renamed from: $t */
    public final int f1106$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTD(int i) {
        String str;
        int i2;
        this(null, null, 15);
        this.f1106$t = i;
        switch (i) {
            case 0:
                this.f1106$t = 0;
                this((Object) null, (Object) null, (String) null, 0, false);
                return;
            case 1:
                str = null;
                i2 = 1;
                break;
            case 2:
                str = null;
                i2 = 2;
                break;
            default:
                return;
        }
        this.f1106$t = i2;
        this((Object) str, (Object) str, str, i2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        BTD btd;
        Object obj2;
        Object obj3;
        switch (this.f1106$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof BTD) {
                    return false;
                }
                btd = (BTD) obj;
                if (btd.f1106$t != i || !C24750yX.areEqual(this.A01, btd.A01) || !C24750yX.areEqual(this.A00, btd.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btd.A02;
                return C24750yX.areEqual(obj2, obj3) && this.A03 == btd.A03;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTD)) {
                    return false;
                }
                BTD btd2 = (BTD) obj;
                return btd2.f1106$t == 1 && C24750yX.areEqual(this.A01, btd2.A01) && C24750yX.areEqual(this.A00, btd2.A00) && this.A03 == btd2.A03 && C24750yX.areEqual(this.A02, btd2.A02);
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof BTD) {
                }
                break;
            case 3:
            default:
                return super.equals(obj);
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTD)) {
                    return false;
                }
                btd = (BTD) obj;
                if (btd.f1106$t != 4 || this.A00 != btd.A00 || !C24750yX.areEqual(this.A02, btd.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = btd.A01;
                if (C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
        }
    }

    public int hashCode() {
        int iA07;
        switch (this.f1106$t) {
            case 0:
            case 2:
                iA07 = (((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
                break;
            case 1:
                return AbstractC56782gY.A01(((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31, this.A03) + AbstractC93734aB.A04(this.A02);
            case 3:
            default:
                return super.hashCode();
            case 4:
                Integer num = (Integer) this.A00;
                iA07 = C18N.A07(this.A01, ((C18Q.A03(num, AbstractC157637aM.A01(num)) * 31) + C18P.A05(this.A02)) * 31);
                break;
        }
        return AbstractC93734aB.A00(iA07 * 31, this.A03);
    }

    public BTD(Object obj, Object obj2, String str, int i, boolean z) {
        this.f1106$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A03 = z;
        this.A02 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTD(Integer num, List list, int i) {
        this((i & 1) != 0 ? C0RG.A00 : num, (String) null, (i & 4) != 0 ? C17700kr.A00 : list, false);
        this.f1106$t = 4;
    }

    @NeverInline
    public BTD(Integer num, String str, List list, boolean z) {
        this.f1106$t = 4;
        C18P.A1J(num, list);
        this.A00 = num;
        this.A02 = str;
        this.A01 = list;
        this.A03 = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTD(String str, List list, List list2, int i, int i2) {
        int i3;
        String str2 = str;
        List list3 = list2;
        List list4 = list;
        this.f1106$t = i2;
        int i4 = i & 1;
        if (i2 != 0) {
            list4 = i4 != 0 ? null : list4;
            list3 = (i & 2) != 0 ? null : list3;
            str2 = (i & 4) != 0 ? null : str2;
            i3 = 2;
        } else {
            list4 = i4 != 0 ? null : list4;
            list3 = (i & 2) != 0 ? null : list3;
            str2 = (i & 4) != 0 ? null : str2;
            i3 = 0;
        }
        this((Object) list4, (Object) list3, str2, i3, false);
    }

    public BTD(Context context, C57203Sil c57203Sil, String str, boolean z) {
        this.f1106$t = 3;
        this.A00 = context;
        this.A02 = str;
        this.A01 = c57203Sil;
        this.A03 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTD() {
        this((Object) null, (Object) null, (String) null, 1, false);
        this.f1106$t = 1;
    }
}
