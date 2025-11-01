package p000X;

/* loaded from: classes6.dex */
public final class BRD extends C0JW {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public BRD(Integer num, String str, String str2, String str3, String str4, boolean z) {
        AbstractC93764aE.A0k(2, str2, str3, str4);
        this.A03 = str;
        this.A01 = str2;
        this.A04 = str3;
        this.A02 = str4;
        this.A05 = z;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRD) {
                BRD brd = (BRD) obj;
                if (!C24750yX.areEqual(this.A03, brd.A03) || !C24750yX.areEqual(this.A01, brd.A01) || !C24750yX.areEqual(this.A04, brd.A04) || !C24750yX.areEqual(this.A02, brd.A02) || this.A05 != brd.A05 || !C24750yX.areEqual(this.A00, brd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A01, C18P.A05(this.A03) * 31))), this.A05) + AbstractC93734aB.A02(this.A00);
    }
}
