package p000X;

/* renamed from: X.BRu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23943BRu extends C0JW {

    /* renamed from: $t */
    public final int f1066$t;
    public final int A00;
    public final String A01;
    public final String A02;

    public C23943BRu(int i, String str) {
        this.f1066$t = 2;
        C24750yX.A0G(str, 2);
        this.A00 = i;
        this.A02 = str;
        this.A01 = AbstractC10760Rg.A0P(str, ':', i);
    }

    public boolean equals(Object obj) {
        C23943BRu c23943BRu;
        String str;
        String str2;
        switch (this.f1066$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23943BRu)) {
                    return false;
                }
                c23943BRu = (C23943BRu) obj;
                if (c23943BRu.f1066$t != 0 || !C24750yX.areEqual(this.A02, c23943BRu.A02)) {
                    return false;
                }
                str = this.A01;
                str2 = c23943BRu.A01;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23943BRu)) {
                    return false;
                }
                c23943BRu = (C23943BRu) obj;
                if (c23943BRu.f1066$t != 1 || !C24750yX.areEqual(this.A01, c23943BRu.A01)) {
                    return false;
                }
                str = this.A02;
                str2 = c23943BRu.A02;
                break;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23943BRu)) {
                    return false;
                }
                C23943BRu c23943BRu2 = (C23943BRu) obj;
                return c23943BRu2.f1066$t == 2 && this.A00 == c23943BRu2.A00 && C24750yX.areEqual(this.A02, c23943BRu2.A02);
        }
        return C24750yX.areEqual(str, str2) && this.A00 == c23943BRu.A00;
    }

    public int hashCode() {
        int iA03;
        String str;
        int iA04;
        int iHashCode;
        switch (this.f1066$t) {
            case 0:
                iA03 = AbstractC93734aB.A03(this.A02);
                str = this.A01;
                iA04 = AnonymousClass001.A04(str, iA03);
                iHashCode = this.A00;
                break;
            case 1:
                iA03 = AbstractC93734aB.A03(this.A01);
                str = this.A02;
                iA04 = AnonymousClass001.A04(str, iA03);
                iHashCode = this.A00;
                break;
            default:
                iA04 = this.A00 * 31;
                iHashCode = this.A02.hashCode();
                break;
        }
        return iA04 + iHashCode;
    }

    public String toString() {
        return 2 - this.f1066$t != 0 ? super.toString() : this.A01;
    }

    public C23943BRu(String str, String str2, int i, int i2) {
        this.f1066$t = i2;
        if (i2 != 0) {
            C18P.A1I(str, str2);
            this.A01 = str;
            this.A02 = str2;
        } else {
            this.A02 = str;
            this.A01 = str2;
        }
        this.A00 = i;
    }
}
