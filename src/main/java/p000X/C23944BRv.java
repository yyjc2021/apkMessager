package p000X;

/* renamed from: X.BRv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23944BRv extends C0JW {

    /* renamed from: $t */
    public final int f1067$t;
    public boolean A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23944BRv(String str, String str2) {
        this(str, str2, 1, false);
        this.f1067$t = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        C23944BRv c23944BRv;
        String str;
        String str2;
        switch (this.f1067$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof C23944BRv)) {
                    return false;
                }
                c23944BRv = (C23944BRv) obj;
                if (c23944BRv.f1067$t != i || !C24750yX.areEqual(this.A01, c23944BRv.A01)) {
                    return false;
                }
                str = this.A02;
                str2 = c23944BRv.A02;
                return C24750yX.areEqual(str, str2) && this.A00 == c23944BRv.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!(obj instanceof C23944BRv)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (!(obj instanceof C23944BRv)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23944BRv)) {
                    return false;
                }
                c23944BRv = (C23944BRv) obj;
                if (c23944BRv.f1067$t != 3 || !C24750yX.areEqual(this.A02, c23944BRv.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = c23944BRv.A01;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
        }
    }

    public int hashCode() {
        int iA03;
        String str;
        int iHashCode;
        String str2;
        switch (this.f1067$t) {
            case 0:
                str2 = this.A01;
                int iHashCode2 = str2 == null ? 0 : str2.hashCode();
                iA03 = iHashCode2 * 31;
                str = this.A02;
                iHashCode = str.hashCode();
                break;
            case 1:
            case 2:
            default:
                str2 = this.A01;
                iA03 = iHashCode2 * 31;
                str = this.A02;
                iHashCode = str.hashCode();
                break;
            case 3:
                iA03 = AbstractC93734aB.A03(this.A02);
                str = this.A01;
                if (str != null) {
                    iHashCode = str.hashCode();
                    break;
                } else {
                    iHashCode = 0;
                    break;
                }
        }
        return AbstractC93734aB.A00((iA03 + iHashCode) * 31, this.A00);
    }

    public String toString() {
        if (this.f1067$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TranslationState(sourceLanguageCode=");
        sbA0k.append(this.A01);
        sbA0k.append(", targetLanguageCode=");
        sbA0k.append(this.A02);
        sbA0k.append(", isTranslated=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public C23944BRv(String str, String str2, int i, boolean z) {
        this.f1067$t = i;
        switch (i) {
            case 1:
            case 2:
                C24750yX.A0H(str, 1, str2);
                this.A01 = str;
                this.A02 = str2;
                break;
            default:
                C24750yX.A0G(str, 1);
                this.A02 = str;
                this.A01 = str2;
                break;
        }
        this.A00 = z;
    }
}
