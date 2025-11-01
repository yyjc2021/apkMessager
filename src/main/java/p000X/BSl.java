package p000X;

/* loaded from: classes6.dex */
public final class BSl extends C0JW {

    /* renamed from: $t */
    public final int f1083$t;
    public final long A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSl(int i) {
        this(0L, "", 3, "");
        this.f1083$t = i;
        this.f1083$t = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        BSl bSl;
        String str;
        String str2;
        switch (this.f1083$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof BSl) {
                    return false;
                }
                bSl = (BSl) obj;
                if (bSl.f1083$t != i || !C24750yX.areEqual(this.A01, bSl.A01)) {
                    return false;
                }
                str = this.A02;
                str2 = bSl.A02;
                return C24750yX.areEqual(str, str2) && this.A00 == bSl.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSl)) {
                    return false;
                }
                BSl bSl2 = (BSl) obj;
                return bSl2.f1083$t == 1 && this.A00 == bSl2.A00 && C24750yX.areEqual(this.A02, bSl2.A02) && C24750yX.areEqual(this.A01, bSl2.A01);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSl)) {
                    return false;
                }
                bSl = (BSl) obj;
                if (bSl.f1083$t != 2 || !C24750yX.areEqual(this.A02, bSl.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = bSl.A01;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof BSl) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        String str;
        int iA05;
        int iA04;
        int iHashCode;
        switch (this.f1083$t) {
            case 0:
                iA05 = (C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A02);
                iA04 = iA05 * 31;
                iHashCode = C18O.A00(this.A00);
                return iA04 + iHashCode;
            case 1:
                iA04 = AnonymousClass001.A04(this.A02, AbstractC22358AkJ.A03(this.A00));
                iHashCode = this.A01.hashCode();
                return iA04 + iHashCode;
            case 2:
                iA03 = AbstractC93734aB.A03(this.A02);
                str = this.A01;
                iA05 = AbstractC93734aB.A05(str, iA03);
                iA04 = iA05 * 31;
                iHashCode = C18O.A00(this.A00);
                return iA04 + iHashCode;
            case 3:
                iA03 = AbstractC93734aB.A03(this.A01);
                str = this.A02;
                iA05 = AbstractC93734aB.A05(str, iA03);
                iA04 = iA05 * 31;
                iHashCode = C18O.A00(this.A00);
                return iA04 + iHashCode;
            default:
                return super.hashCode();
        }
    }

    public BSl(long j, String str, int i, String str2) {
        this.f1083$t = i;
        switch (i) {
            case 1:
            default:
                C18P.A1I(str, str2);
            case 0:
                this.A01 = str;
                this.A02 = str2;
                break;
            case 2:
                C18P.A1I(str, str2);
                this.A02 = str;
                this.A01 = str2;
                break;
        }
        this.A00 = j;
    }

    public BSl(long j, String str, String str2) {
        this.f1083$t = 1;
        this.A00 = j;
        this.A02 = str;
        this.A01 = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSl() {
        this(0L, "", 3, "");
        this.f1083$t = 3;
    }
}
