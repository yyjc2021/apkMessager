package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BSw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23959BSw extends C0JW {

    /* renamed from: $t */
    public final int f1094$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23959BSw(int i) {
        this((C23955BSs) null, (BRM) null, (String) null, (String) null, (String) null, (String) null, StringTreeSet.OFFSET_BASE_ENCODING);
        this.f1094$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C23959BSw c23959BSw;
        String str;
        String str2;
        Object obj2;
        Object obj3;
        switch (this.f1094$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23959BSw)) {
                    return false;
                }
                c23959BSw = (C23959BSw) obj;
                if (c23959BSw.f1094$t != 0 || !C24750yX.areEqual(this.A02, c23959BSw.A02) || !C24750yX.areEqual(this.A03, c23959BSw.A03)) {
                    return false;
                }
                str = this.A05;
                str2 = c23959BSw.A05;
                if (C24750yX.areEqual(str, str2) || !C24750yX.areEqual(this.A01, c23959BSw.A01) || !C24750yX.areEqual(this.A00, c23959BSw.A00) || this.A06 != c23959BSw.A06) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = c23959BSw.A04;
                return !C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23959BSw)) {
                    return false;
                }
                C23959BSw c23959BSw2 = (C23959BSw) obj;
                if (c23959BSw2.f1094$t != 1 || !C24750yX.areEqual(this.A04, c23959BSw2.A04) || !C24750yX.areEqual(this.A00, c23959BSw2.A00) || !C24750yX.areEqual(this.A02, c23959BSw2.A02) || !C24750yX.areEqual(this.A03, c23959BSw2.A03) || !C24750yX.areEqual(this.A05, c23959BSw2.A05) || this.A06 != c23959BSw2.A06) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c23959BSw2.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23959BSw)) {
                    return false;
                }
                c23959BSw = (C23959BSw) obj;
                if (c23959BSw.f1094$t != 2 || !C24750yX.areEqual(this.A05, c23959BSw.A05) || !C24750yX.areEqual(this.A03, c23959BSw.A03)) {
                    return false;
                }
                str = this.A02;
                str2 = c23959BSw.A02;
                return C24750yX.areEqual(str, str2) ? false : false;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        switch (this.f1094$t) {
            case 0:
                iHashCode = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, ((((C18P.A05(this.A02) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31)), this.A06);
                iA01 = AbstractC93734aB.A04(this.A04);
                break;
            case 1:
                iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A04))))), this.A06);
                iHashCode = AnonymousClass001.A00(this.A01);
                break;
            case 2:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A05))))), this.A06);
                iHashCode = this.A04.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iHashCode + iA01;
    }

    public C23959BSw(C23955BSs c23955BSs, BRM brm, String str, String str2, String str3, String str4, int i) {
        C23955BSs c23955BSs2 = c23955BSs;
        BRM brm2 = brm;
        String str5 = str;
        String str6 = str3;
        String str7 = str2;
        this.f1094$t = 0;
        str5 = (i & 1) != 0 ? null : str5;
        str7 = (i & 2) != 0 ? null : str7;
        str6 = (i & 4) != 0 ? null : str6;
        c23955BSs2 = (i & 8) != 0 ? new C23955BSs() : c23955BSs2;
        if ((i & 16) != 0) {
            C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
            brm2 = new BRM();
            brm2.A04 = null;
            brm2.A02 = null;
            brm2.A06 = null;
            brm2.A08 = null;
            brm2.A07 = null;
            brm2.A03 = null;
            brm2.A05 = null;
            brm2.A00 = c22381Akh;
            brm2.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        String str8 = (i & 64) == 0 ? str4 : null;
        this.f1094$t = 0;
        C18P.A1K(c23955BSs2, brm2);
        this.A02 = str5;
        this.A03 = str7;
        this.A05 = str6;
        this.A01 = c23955BSs2;
        this.A00 = brm2;
        this.A06 = false;
        this.A04 = str8;
    }

    public C23959BSw(C23659BGu c23659BGu, String str, String str2, String str3, String str4, List list, boolean z) {
        this.f1094$t = 1;
        this.A04 = str;
        this.A00 = list;
        this.A02 = str2;
        this.A03 = str3;
        this.A05 = str4;
        this.A06 = z;
        this.A01 = c23659BGu;
    }

    public C23959BSw(String str, String str2, String str3, String str4, List list, List list2, boolean z) {
        this.f1094$t = 2;
        C18P.A1K(list, list2);
        C24750yX.A0G(str4, 7);
        this.A05 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A01 = list;
        this.A00 = list2;
        this.A06 = z;
        this.A04 = str4;
    }
}
