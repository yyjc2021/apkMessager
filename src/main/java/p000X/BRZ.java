package p000X;

/* loaded from: classes6.dex */
public final class BRZ extends C0JW {

    /* renamed from: $t */
    public final int f1058$t;
    public final String A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public BRZ(String str, String str2, String str3, int i) {
        this.f1058$t = i;
        switch (i) {
            case 0:
                C18P.A1J(str, str3);
                this.A00 = str;
                this.A02 = str2;
                this.A01 = str3;
                break;
            case 1:
            case 6:
                this.A00 = str;
                this.A01 = str2;
                this.A02 = str3;
                break;
            case 2:
                C18Q.A0W(str, str2, str3);
                this.A02 = str;
                this.A00 = str2;
                this.A01 = str3;
                break;
            case 3:
                this.A01 = str;
                this.A02 = str2;
                this.A00 = str3;
                break;
            case 4:
                C18Q.A0W(str, str2, str3);
                this.A00 = str;
                this.A01 = str2;
                this.A02 = str3;
                break;
            case 5:
            default:
                this.A00 = str;
                this.A02 = str2;
                this.A01 = str3;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        BRZ brz;
        String str;
        String str2;
        String str3;
        String str4;
        switch (this.f1058$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof BRZ) {
                    return false;
                }
                brz = (BRZ) obj;
                if (brz.f1058$t != i || !C24750yX.areEqual(this.A00, brz.A00)) {
                    return false;
                }
                str = this.A02;
                str2 = brz.A02;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                str3 = this.A01;
                str4 = brz.A01;
                return C24750yX.areEqual(str3, str4);
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (!(obj instanceof BRZ)) {
                    return false;
                }
                BRZ brz2 = (BRZ) obj;
                if (brz2.f1058$t != i2 || !C24750yX.areEqual(this.A00, brz2.A00) || !C24750yX.areEqual(this.A01, brz2.A01)) {
                    return false;
                }
                str3 = this.A02;
                str4 = brz2.A02;
                if (C24750yX.areEqual(str3, str4)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BRZ)) {
                    return false;
                }
                brz = (BRZ) obj;
                if (brz.f1058$t != 2 || !C24750yX.areEqual(this.A02, brz.A02)) {
                    return false;
                }
                str = this.A00;
                str2 = brz.A00;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BRZ)) {
                    return false;
                }
                BRZ brz3 = (BRZ) obj;
                if (brz3.f1058$t != 3 || !C24750yX.areEqual(this.A01, brz3.A01) || !C24750yX.areEqual(this.A02, brz3.A02)) {
                    return false;
                }
                str3 = this.A00;
                str4 = brz3.A00;
                if (C24750yX.areEqual(str3, str4)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (!(obj instanceof BRZ)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (obj instanceof BRZ) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (!(obj instanceof BRZ)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        String str;
        int iA04;
        String str2;
        int iA05;
        String str3;
        switch (this.f1058$t) {
            case 0:
                iA03 = AbstractC93734aB.A03(this.A00);
                str = this.A02;
                int iHashCode = str == null ? 0 : str.hashCode();
                iA04 = (iA03 + iHashCode) * 31;
                str2 = this.A01;
                return AbstractC93734aB.A05(str2, iA04);
            case 1:
            default:
                iA05 = ((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31;
                str3 = this.A02;
                return iA05 + AbstractC93734aB.A04(str3);
            case 2:
                iA03 = AbstractC93734aB.A03(this.A02);
                str = this.A00;
                iA04 = (iA03 + iHashCode) * 31;
                str2 = this.A01;
                return AbstractC93734aB.A05(str2, iA04);
            case 3:
                iA05 = ((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31;
                str3 = this.A00;
                return iA05 + AbstractC93734aB.A04(str3);
            case 4:
                iA04 = AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00));
                str2 = this.A02;
                return AbstractC93734aB.A05(str2, iA04);
            case 5:
                iA05 = ((C18P.A05(this.A00) * 31) + C18P.A05(this.A02)) * 31;
                str3 = this.A01;
                return iA05 + AbstractC93734aB.A04(str3);
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f1058$t) {
            case 5:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("BackendTrackingData(qid=");
                sbA0k.append(this.A00);
                sbA0k.append(", vsid=");
                sbA0k.append(this.A02);
                sbA0k.append(", serializedPayloads=");
                str = this.A01;
                break;
            case 6:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("FriendDetails(firstname=");
                sbA0k.append(this.A00);
                sbA0k.append(", fullname=");
                sbA0k.append(this.A01);
                sbA0k.append(", profilePicUrl=");
                str = this.A02;
                break;
            default:
                return super.toString();
        }
        return AbstractC22360AkL.A0t(str, sbA0k);
    }
}
