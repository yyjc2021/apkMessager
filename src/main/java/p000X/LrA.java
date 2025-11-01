package p000X;

/* loaded from: classes9.dex */
public final class LrA extends C0JW implements OSF {
    public final C46115Lqi A00;
    public final BTH A01;
    public final String A02;
    public final boolean A03;
    public final String A04;

    public LrA(C46115Lqi c46115Lqi, BTH bth, String str, String str2) {
        this.A00 = c46115Lqi;
        this.A01 = bth;
        this.A04 = str;
        this.A02 = str2;
        this.A03 = true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LrA) {
                LrA lrA = (LrA) obj;
                if (!C24750yX.areEqual(this.A00, lrA.A00) || !C24750yX.areEqual(this.A01, lrA.A01) || !C24750yX.areEqual(this.A04, lrA.A04) || !C24750yX.areEqual(this.A02, lrA.A02) || this.A03 != lrA.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A02)) * 31, this.A03);
    }

    public LrA() {
        this(null, null, "", null);
    }
}
