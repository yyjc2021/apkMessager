package p000X;

/* loaded from: classes9.dex */
public final class LrB extends C0JW implements InterfaceC118405he {
    public Integer A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LrB) {
                LrB lrB = (LrB) obj;
                if (!C24750yX.areEqual(this.A02, lrB.A02) || !C24750yX.areEqual(this.A01, lrB.A01) || this.A03 != lrB.A03 || this.A00 != lrB.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)), this.A03);
        int iIntValue = this.A00.intValue();
        return iA01 + (1 != iIntValue ? "MESSENGER" : ECE.A00(109)).hashCode() + iIntValue;
    }
}
