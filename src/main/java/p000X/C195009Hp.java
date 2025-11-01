package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.9Hp */
/* loaded from: classes5.dex */
public final class C195009Hp extends C0JW {

    /* renamed from: $t */
    public final int f675$t;
    public Object A00;
    public Object A01;
    public Object A02;
    public String A03;

    /* JADX WARN: Illegal instructions before constructor call */
    public C195009Hp(int i) {
        this.f675$t = i;
        if (2 - i != 0) {
            this.f675$t = 3;
            Integer num = C0RG.A00;
            this(num, num, (Long) null, (String) null);
        } else {
            this.f675$t = 2;
            this.A01 = null;
            this.A00 = null;
            this.A03 = null;
            this.A02 = null;
        }
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C195009Hp) && ((C195009Hp) obj).f675$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C195009Hp c195009Hp;
        Object obj2;
        Object obj3;
        C195009Hp c195009Hp2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        switch (this.f675$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                c195009Hp = (C195009Hp) obj;
                if (!C24750yX.areEqual(this.A01, c195009Hp.A01) || !C24750yX.areEqual(this.A02, c195009Hp.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c195009Hp.A00;
                if (obj2 == obj3) {
                    return false;
                }
                obj6 = this.A03;
                obj7 = c195009Hp.A03;
                return !C24750yX.areEqual(obj6, obj7);
            case 1:
            case 4:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                c195009Hp2 = (C195009Hp) obj;
                if (!C24750yX.areEqual(this.A01, c195009Hp2.A01) || !C24750yX.areEqual(this.A00, c195009Hp2.A00)) {
                    return false;
                }
                obj4 = this.A03;
                obj5 = c195009Hp2.A03;
                if (C24750yX.areEqual(obj4, obj5)) {
                    return false;
                }
                obj6 = this.A02;
                obj7 = c195009Hp2.A02;
                if (!C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                c195009Hp = (C195009Hp) obj;
                if (!C24750yX.areEqual(this.A02, c195009Hp.A02) || this.A00 != c195009Hp.A00) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c195009Hp.A01;
                if (obj2 == obj3) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                c195009Hp2 = (C195009Hp) obj;
                if (!C24750yX.areEqual(this.A03, c195009Hp2.A03) || !C24750yX.areEqual(this.A00, c195009Hp2.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = c195009Hp2.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f675$t) {
            case 0:
                int iHashCode2 = 0;
                int iA06 = (C18N.A06(this.A01) + AnonymousClass001.A00(this.A02)) * 31;
                Number number = (Number) this.A00;
                if (number != null) {
                    int iIntValue = number.intValue();
                    iHashCode2 = (1 != iIntValue ? "ARROW" : "CROSS").hashCode() + iIntValue;
                }
                iA03 = (iA06 + iHashCode2) * 31;
                iHashCode = this.A03.hashCode();
                break;
            case 1:
            case 4:
            default:
                return super.hashCode();
            case 2:
                iHashCode = ((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31;
                iA03 = AbstractC93734aB.A02(this.A02);
                break;
            case 3:
                iHashCode = ((((AnonymousClass001.A00(this.A02) * 31) + A2d.A01((Integer) this.A00)) * 31) + A2d.A01((Integer) this.A01)) * 31;
                iA03 = AbstractC93734aB.A04(this.A03);
                break;
            case 5:
                iA03 = AnonymousClass002.A03(this.A01, (AbstractC93734aB.A03(this.A03) + AnonymousClass001.A00(this.A00)) * 31);
                iHashCode = this.A02.hashCode();
                break;
        }
        return iHashCode + iA03;
    }

    public String toString() {
        if (2 - this.f675$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Builder(status=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(158));
        sbA0k.append(this.A00);
        sbA0k.append(", nextPageCursor=");
        sbA0k.append(this.A03);
        sbA0k.append(", threadMessages=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C195009Hp(ThreadKey threadKey, Boolean bool, String str) {
        this(threadKey, (ImmutableList) null, bool, str);
        this.f675$t = 4;
    }

    public C195009Hp(Integer num, Integer num2, Long l, String str) {
        this.f675$t = 3;
        AbstractC165627oS.A1R(num, num2, 3);
        this.A02 = l;
        this.A00 = num;
        this.A01 = num2;
        this.A03 = str;
    }

    public C195009Hp(AnonymousClass834 anonymousClass834, C113955Wf c113955Wf, String str, List list) {
        this.f675$t = 5;
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A00 = anonymousClass834;
        this.A01 = list;
        this.A02 = c113955Wf;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C195009Hp(Integer num, Integer num2, Long l, int i) {
        this((i & 2) != 0 ? C0RG.A00 : num, (i & 4) != 0 ? C0RG.A00 : num2, (i & 1) != 0 ? null : l, (String) null);
        this.f675$t = 3;
    }

    public C195009Hp(ThreadKey threadKey, ImmutableList immutableList, Boolean bool, String str) {
        this.f675$t = 4;
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A00 = bool;
        this.A02 = threadKey;
        this.A01 = immutableList;
    }

    public C195009Hp(HTZ htz, InterfaceC44543KyP interfaceC44543KyP, Integer num, String str) {
        this.f675$t = 0;
        this.A01 = htz;
        this.A02 = interfaceC44543KyP;
        this.A00 = num;
        this.A03 = str;
    }

    public C195009Hp(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, String str) {
        this.f675$t = 1;
        this.A03 = str;
        this.A00 = onClickListener;
        this.A02 = onClickListener2;
        this.A01 = onClickListener3;
    }
}
