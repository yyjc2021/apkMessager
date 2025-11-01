package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.BSr */
/* loaded from: classes6.dex */
public final class C23954BSr extends C0JW {

    /* renamed from: $t */
    public final int f1089$t;
    public String A00;
    public boolean A01;
    public boolean A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23954BSr(int i) {
        this((List) null, (List) null, 31, false, false);
        this.f1089$t = i;
        if (i != 0) {
            return;
        }
        this.f1089$t = 0;
        C17700kr c17700kr = C17700kr.A00;
        this.f1089$t = 0;
        C24750yX.A0G(c17700kr, 1);
        this.A04 = c17700kr;
        this.A03 = null;
        this.A01 = false;
        this.A00 = null;
        this.A02 = false;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        switch (this.f1089$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23954BSr)) {
                    return false;
                }
                C23954BSr c23954BSr = (C23954BSr) obj;
                if (c23954BSr.f1089$t != 0 || !C24750yX.areEqual(this.A04, c23954BSr.A04) || !C24750yX.areEqual(this.A03, c23954BSr.A03) || this.A01 != c23954BSr.A01 || !C24750yX.areEqual(this.A00, c23954BSr.A00)) {
                    return false;
                }
                z = this.A02;
                z2 = c23954BSr.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23954BSr)) {
                    return false;
                }
                C23954BSr c23954BSr2 = (C23954BSr) obj;
                return c23954BSr2.f1089$t == 1 && this.A01 == c23954BSr2.A01 && this.A02 == c23954BSr2.A02 && C24750yX.areEqual(this.A04, c23954BSr2.A04) && C24750yX.areEqual(this.A03, c23954BSr2.A03) && C24750yX.areEqual(this.A00, c23954BSr2.A00);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23954BSr)) {
                    return false;
                }
                C23954BSr c23954BSr3 = (C23954BSr) obj;
                if (c23954BSr3.f1089$t != 2 || !C24750yX.areEqual(this.A03, c23954BSr3.A03) || !C24750yX.areEqual(this.A04, c23954BSr3.A04) || !C24750yX.areEqual(this.A00, c23954BSr3.A00) || this.A02 != c23954BSr3.A02) {
                    return false;
                }
                z = this.A01;
                z2 = c23954BSr3.A01;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2;
    }

    public int hashCode() {
        int iA01;
        boolean z;
        int iA05;
        switch (this.f1089$t) {
            case 0:
                iA01 = (AbstractC56782gY.A01((C18N.A06(this.A04) + AnonymousClass001.A00(this.A03)) * 31, this.A01) + AbstractC93734aB.A04(this.A00)) * 31;
                z = this.A02;
                iA05 = AbstractC56782gY.A02(z);
                return iA01 + iA05;
            case 1:
                iA01 = AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A01), this.A02)));
                iA05 = C18P.A05(this.A00);
                return iA01 + iA05;
            case 2:
                iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A00, AnonymousClass002.A03(this.A04, C18N.A06(this.A03))), this.A02);
                z = this.A01;
                iA05 = AbstractC56782gY.A02(z);
                return iA01 + iA05;
            default:
                return super.hashCode();
        }
    }

    public C23954BSr(List list, List list2, int i, boolean z, boolean z2) {
        this.f1089$t = 1;
        z = (i & 1) != 0 ? false : z;
        boolean z3 = (i & 2) == 0 ? z2 : false;
        list = (i & 4) != 0 ? C17700kr.A00 : list;
        list2 = (i & 8) != 0 ? C17700kr.A00 : list2;
        this.f1089$t = 1;
        AbstractC22360AkL.A1O(list, list2);
        this.A01 = z;
        this.A02 = z3;
        this.A04 = list;
        this.A03 = list2;
        this.A00 = null;
    }

    public C23954BSr(Context context, FbUserSession fbUserSession, String str) {
        this.f1089$t = 2;
        AbstractC22360AkL.A0x(1, 2, context, fbUserSession, str);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A00 = str;
        this.A02 = true;
        this.A01 = true;
    }

    public C23954BSr(C23951BSo c23951BSo, String str, List list, int i, boolean z) {
        this.f1089$t = 0;
        list = (i & 1) != 0 ? C17700kr.A00 : list;
        c23951BSo = (i & 2) != 0 ? null : c23951BSo;
        String str2 = (i & 8) == 0 ? str : null;
        boolean z2 = (i & 16) == 0 ? z : false;
        this.f1089$t = 0;
        C24750yX.A0G(list, 1);
        this.A04 = list;
        this.A03 = c23951BSo;
        this.A01 = false;
        this.A00 = str2;
        this.A02 = z2;
    }
}
