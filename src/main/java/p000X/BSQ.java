package p000X;

/* loaded from: classes6.dex */
public final class BSQ extends C0JW {

    /* renamed from: $t */
    public final int f1076$t;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public BSQ(int i) {
        int i2;
        this.f1076$t = i;
        switch (i) {
            case 0:
                i2 = 0;
                break;
            case 1:
                i2 = 1;
                break;
            default:
                i2 = 3;
                break;
        }
        this.f1076$t = i2;
        this(null, null, null, null, null, i2);
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BSQ) && ((BSQ) obj).f1076$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BSQ bsq;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        BSQ bsq2;
        String str5;
        String str6;
        String str7;
        String str8;
        switch (this.f1076$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                bsq = (BSQ) obj;
                if (!C24750yX.areEqual(this.A00, bsq.A00) || !C24750yX.areEqual(this.A01, bsq.A01) || !C24750yX.areEqual(this.A03, bsq.A03)) {
                    return false;
                }
                str = this.A04;
                str2 = bsq.A04;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                str3 = this.A02;
                str4 = bsq.A02;
                return C24750yX.areEqual(str3, str4);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                    return false;
                }
                bsq2 = (BSQ) obj;
                if (!C24750yX.areEqual(this.A04, bsq2.A04)) {
                    return false;
                }
                str5 = this.A00;
                str6 = bsq2.A00;
                if (!C24750yX.areEqual(str5, str6) && C24750yX.areEqual(this.A02, bsq2.A02)) {
                    str7 = this.A03;
                    str8 = bsq2.A03;
                    if (C24750yX.areEqual(str7, str8)) {
                        return false;
                    }
                    str3 = this.A01;
                    str4 = bsq2.A01;
                    if (C24750yX.areEqual(str3, str4)) {
                    }
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                bsq = (BSQ) obj;
                if (!C24750yX.areEqual(this.A03, bsq.A03) || !C24750yX.areEqual(this.A04, bsq.A04) || !C24750yX.areEqual(this.A01, bsq.A01)) {
                    return false;
                }
                str = this.A00;
                str2 = bsq.A00;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A00(4, obj)) {
                    return false;
                }
                BSQ bsq3 = (BSQ) obj;
                if (!C24750yX.areEqual(this.A01, bsq3.A01) || !C24750yX.areEqual(this.A02, bsq3.A02) || !C24750yX.areEqual(this.A04, bsq3.A04) || !C24750yX.areEqual(this.A00, bsq3.A00)) {
                    return false;
                }
                str3 = this.A03;
                str4 = bsq3.A03;
                if (C24750yX.areEqual(str3, str4)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A00(5, obj)) {
                    return false;
                }
                bsq2 = (BSQ) obj;
                if (!C24750yX.areEqual(this.A00, bsq2.A00) || !C24750yX.areEqual(this.A04, bsq2.A04) || !C24750yX.areEqual(this.A03, bsq2.A03)) {
                    return false;
                }
                str7 = this.A02;
                str8 = bsq2.A02;
                if (C24750yX.areEqual(str7, str8)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                if (!A00(6, obj)) {
                    return false;
                }
                bsq2 = (BSQ) obj;
                if (!C24750yX.areEqual(this.A00, bsq2.A00)) {
                    return false;
                }
                str5 = this.A04;
                str6 = bsq2.A04;
                return !C24750yX.areEqual(str5, str6) ? false : false;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA05;
        String str;
        int iA052;
        int iA04;
        String str2;
        int iA042;
        String str3;
        switch (this.f1076$t) {
            case 0:
                iA05 = ((((((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31;
                str = this.A02;
                return iA05 + AbstractC93734aB.A04(str);
            case 1:
            case 3:
                iA052 = ((C18P.A05(this.A04) * 31) + C18P.A05(this.A00)) * 31;
                iA042 = (iA052 + C18P.A05(this.A02)) * 31;
                str3 = this.A03;
                iA05 = (iA042 + C18P.A05(str3)) * 31;
                str = this.A01;
                return iA05 + AbstractC93734aB.A04(str);
            case 2:
                iA04 = AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A03))));
                str2 = this.A02;
                return AbstractC93734aB.A05(str2, iA04);
            case 4:
                iA04 = AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01))));
                str2 = this.A03;
                return AbstractC93734aB.A05(str2, iA04);
            case 5:
                iA042 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A00)));
                str3 = this.A02;
                iA05 = (iA042 + C18P.A05(str3)) * 31;
                str = this.A01;
                return iA05 + AbstractC93734aB.A04(str);
            case 6:
                iA052 = AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A00));
                iA042 = (iA052 + C18P.A05(this.A02)) * 31;
                str3 = this.A03;
                iA05 = (iA042 + C18P.A05(str3)) * 31;
                str = this.A01;
                return iA05 + AbstractC93734aB.A04(str);
            default:
                return super.hashCode();
        }
    }

    public BSQ(String str, String str2, String str3, String str4, String str5, int i) {
        this.f1076$t = i;
        switch (i) {
            case 0:
                this.A00 = str;
                this.A01 = str2;
                this.A03 = str3;
                this.A04 = str4;
                this.A02 = str5;
                break;
            case 1:
            case 3:
                this.A04 = str;
                this.A00 = str2;
                this.A02 = str3;
                this.A03 = str4;
                this.A01 = str5;
                break;
            case 2:
                AbstractC22363AkO.A1U(str, str2, str3, str4);
                C24750yX.A0G(str5, 5);
                this.A03 = str;
                this.A04 = str2;
                this.A01 = str3;
                this.A00 = str4;
                this.A02 = str5;
                break;
            case 4:
                AbstractC22363AkO.A1U(str, str2, str3, str4);
                C24750yX.A0G(str5, 5);
                this.A01 = str;
                this.A02 = str2;
                this.A04 = str3;
                this.A00 = str4;
                this.A03 = str5;
                break;
            case 5:
                C18Q.A0W(str, str2, str3);
                this.A00 = str;
                this.A04 = str2;
                this.A03 = str3;
                this.A02 = str4;
                this.A01 = str5;
                break;
            default:
                C18P.A1I(str, str2);
                this.A00 = str;
                this.A04 = str2;
                this.A02 = str3;
                this.A03 = str4;
                this.A01 = str5;
                break;
        }
    }
}
