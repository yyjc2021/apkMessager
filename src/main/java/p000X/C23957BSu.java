package p000X;

/* renamed from: X.BSu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23957BSu extends C0JW {

    /* renamed from: $t */
    public final int f1092$t;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23957BSu(int i) {
        this(null, null, null, 1, null, false, true);
        this.f1092$t = i;
        if (i != 0) {
            this.f1092$t = 1;
        } else {
            this.f1092$t = 0;
            this(null, null, null, 0, null, false, true);
        }
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        switch (this.f1092$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23957BSu)) {
                    return false;
                }
                C23957BSu c23957BSu = (C23957BSu) obj;
                if (c23957BSu.f1092$t != 0 || !C24750yX.areEqual(this.A02, c23957BSu.A02) || !C24750yX.areEqual(this.A00, c23957BSu.A00) || !C24750yX.areEqual(this.A03, c23957BSu.A03) || this.A04 != c23957BSu.A04 || !C24750yX.areEqual(this.A01, c23957BSu.A01)) {
                    return false;
                }
                z = this.A05;
                z2 = c23957BSu.A05;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23957BSu)) {
                    return false;
                }
                C23957BSu c23957BSu2 = (C23957BSu) obj;
                if (c23957BSu2.f1092$t != 1 || !C24750yX.areEqual(this.A02, c23957BSu2.A02) || !C24750yX.areEqual(this.A01, c23957BSu2.A01) || !C24750yX.areEqual(this.A03, c23957BSu2.A03) || !C24750yX.areEqual(this.A00, c23957BSu2.A00) || this.A05 != c23957BSu2.A05) {
                    return false;
                }
                z = this.A04;
                z2 = c23957BSu2.A04;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2;
    }

    public int hashCode() {
        int iA01;
        boolean z;
        switch (this.f1092$t) {
            case 0:
                iA01 = (AbstractC56782gY.A01(((((C18P.A05(this.A02) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A03)) * 31, this.A04) + AbstractC93734aB.A04(this.A01)) * 31;
                z = this.A05;
                break;
            case 1:
                iA01 = AbstractC56782gY.A01(((((((C18P.A05(this.A02) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A05);
                z = this.A04;
                break;
            default:
                return super.hashCode();
        }
        return AbstractC93734aB.A00(iA01, z);
    }

    public C23957BSu(String str, String str2, String str3, int i, String str4, boolean z, boolean z2) {
        this.f1092$t = i;
        this.A02 = str;
        this.A01 = str2;
        this.A03 = str3;
        this.A00 = str4;
        this.A05 = z;
        this.A04 = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23957BSu(String str, String str2, String str3, String str4, int i, boolean z) {
        boolean z2 = z;
        String str5 = str3;
        String str6 = str2;
        String str7 = str;
        this.f1092$t = 0;
        str7 = (i & 1) != 0 ? null : str7;
        str6 = (i & 2) != 0 ? null : str6;
        this(str7, (i & 16) == 0 ? str4 : null, (i & 4) != 0 ? null : str5, 0, str6, false, (i & 8) != 0 ? true : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23957BSu() {
        this(null, null, null, 1, null, false, true);
        this.f1092$t = 1;
    }
}
