package p000X;

/* loaded from: classes6.dex */
public final class BWA extends C0JW implements C4CT {
    public Integer A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWA) {
                BWA bwa = (BWA) obj;
                if (this.A02 != bwa.A02 || this.A03 != bwa.A03 || this.A04 != bwa.A04 || !C24750yX.areEqual(this.A00, bwa.A00) || !C24750yX.areEqual(this.A01, bwa.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03), this.A04) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Ended(connectionDropped=");
        sbA0k.append(this.A02);
        sbA0k.append(", endedByDevXAgent=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldStartNewSession=");
        sbA0k.append(this.A04);
        sbA0k.append(", reason=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(256));
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
