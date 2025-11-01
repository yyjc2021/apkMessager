package p000X;

/* loaded from: classes8.dex */
public final class IFA extends C0JW {
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public IFA(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = z;
        this.A03 = z2;
        this.A04 = z3;
        this.A00 = str;
        this.A01 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFA) {
                IFA ifa = (IFA) obj;
                if (this.A02 != ifa.A02 || this.A03 != ifa.A03 || this.A04 != ifa.A04 || !C24750yX.areEqual(this.A00, ifa.A00) || this.A01 != ifa.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03), this.A04)), this.A01);
    }

    public IFA() {
        this("", false, false, false, false);
    }
}
