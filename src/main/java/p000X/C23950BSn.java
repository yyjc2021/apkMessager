package p000X;

/* renamed from: X.BSn */
/* loaded from: classes6.dex */
public final class C23950BSn extends C0JW {

    /* renamed from: $t */
    public final int f1085$t;
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public C23950BSn(String str, String str2, long j, String str3, int i) {
        this.f1085$t = 0;
        C18P.A1I(str, str2);
        this.A03 = str;
        this.A01 = str2;
        this.A00 = j;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        switch (this.f1085$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23950BSn)) {
                    return false;
                }
                C23950BSn c23950BSn = (C23950BSn) obj;
                if (c23950BSn.f1085$t != 0 || !C24750yX.areEqual(this.A03, c23950BSn.A03) || !C24750yX.areEqual(this.A01, c23950BSn.A01) || this.A00 != c23950BSn.A00) {
                    return false;
                }
                str = this.A02;
                str2 = c23950BSn.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23950BSn)) {
                    return false;
                }
                C23950BSn c23950BSn2 = (C23950BSn) obj;
                if (c23950BSn2.f1085$t != 1 || this.A00 != c23950BSn2.A00 || !C24750yX.areEqual(this.A01, c23950BSn2.A01) || !C24750yX.areEqual(this.A02, c23950BSn2.A02)) {
                    return false;
                }
                str = this.A03;
                str2 = c23950BSn2.A03;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23950BSn)) {
                    return false;
                }
                C23950BSn c23950BSn3 = (C23950BSn) obj;
                if (c23950BSn3.f1085$t != 2 || !C24750yX.areEqual(this.A03, c23950BSn3.A03) || this.A00 != c23950BSn3.A00 || !C24750yX.areEqual(this.A02, c23950BSn3.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = c23950BSn3.A01;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23950BSn)) {
                    return false;
                }
                C23950BSn c23950BSn4 = (C23950BSn) obj;
                return c23950BSn4.f1085$t == 3 && C24750yX.areEqual(this.A02, c23950BSn4.A02) && C24750yX.areEqual(this.A01, c23950BSn4.A01) && C24750yX.areEqual(this.A03, c23950BSn4.A03) && this.A00 == c23950BSn4.A00;
        }
        return C24750yX.areEqual(str, str2);
    }

    public int hashCode() {
        int iA04;
        int iA042;
        String str;
        switch (this.f1085$t) {
            case 0:
                iA042 = AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A03)));
                str = this.A02;
                if (str != null) {
                    iA04 = str.hashCode();
                    break;
                } else {
                    iA04 = 0;
                    break;
                }
            case 1:
                iA04 = (AnonymousClass001.A04(this.A01, AbstractC22358AkJ.A03(this.A00)) + C18P.A05(this.A02)) * 31;
                iA042 = AbstractC93734aB.A04(this.A03);
                break;
            case 2:
                iA042 = AnonymousClass001.A04(this.A02, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A03)));
                str = this.A01;
                iA04 = str.hashCode();
                break;
            default:
                iA042 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)));
                iA04 = C18O.A00(this.A00);
                break;
        }
        return iA042 + iA04;
    }

    public C23950BSn(long j, String str, int i, String str2, String str3) {
        this.f1085$t = 2;
        this.A03 = str;
        this.A00 = j;
        this.A02 = str2;
        this.A01 = str3;
    }

    public C23950BSn(String str, String str2, String str3, long j, int i) {
        this.f1085$t = 3;
        this.A02 = "video";
        this.A01 = str2;
        this.A03 = str3;
        this.A00 = j;
    }

    public C23950BSn(long j, String str, String str2, String str3) {
        this.f1085$t = 1;
        this.A00 = j;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
    }
}
