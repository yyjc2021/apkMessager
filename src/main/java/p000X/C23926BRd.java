package p000X;

/* renamed from: X.BRd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23926BRd extends C0JW {

    /* renamed from: $t */
    public final int f1060$t = 1;
    public final int A00;
    public final int A01;
    public final String A02;
    public final String A03;

    public C23926BRd(int i, int i2, String str, int i3, String str2) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this.f1060$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C23926BRd)) {
                return false;
            }
            C23926BRd c23926BRd = (C23926BRd) obj;
            return c23926BRd.f1060$t == 1 && C24750yX.areEqual(this.A02, c23926BRd.A02) && C24750yX.areEqual(this.A03, c23926BRd.A03) && this.A01 == c23926BRd.A01 && this.A00 == c23926BRd.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23926BRd)) {
            return false;
        }
        C23926BRd c23926BRd2 = (C23926BRd) obj;
        return c23926BRd2.f1060$t == 0 && this.A00 == c23926BRd2.A00 && this.A01 == c23926BRd2.A01 && C24750yX.areEqual(this.A03, c23926BRd2.A03) && C24750yX.areEqual(this.A02, c23926BRd2.A02);
    }

    public int hashCode() {
        int iA04;
        int iHashCode;
        if (this.f1060$t != 0) {
            iA04 = (AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)) + this.A01) * 31;
            iHashCode = this.A00;
        } else {
            iA04 = AnonymousClass001.A04(this.A03, ((this.A00 * 31) + this.A01) * 31);
            iHashCode = this.A02.hashCode();
        }
        return iA04 + iHashCode;
    }

    public C23926BRd(int i, int i2, String str, String str2) {
        C24750yX.A0G(str, 3);
        this.A00 = i;
        this.A01 = i2;
        this.A03 = str;
        this.A02 = str2;
    }
}
