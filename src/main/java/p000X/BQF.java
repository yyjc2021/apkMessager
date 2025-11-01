package p000X;

/* loaded from: classes6.dex */
public final class BQF extends C0JW {
    public C22456Alw A00;
    public BSa A01;
    public C23960BSx A02;
    public EnumC25885CIf A03;
    public E66 A04;
    public Boolean A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQF) {
                BQF bqf = (BQF) obj;
                if (!C24750yX.areEqual(this.A06, bqf.A06) || !C24750yX.areEqual(this.A00, bqf.A00) || !C24750yX.areEqual(this.A01, bqf.A01) || !C24750yX.areEqual(this.A02, bqf.A02) || this.A03 != bqf.A03 || !C24750yX.areEqual(this.A05, bqf.A05) || !C24750yX.areEqual(this.A04, bqf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A03, ((((((C18P.A05(this.A06) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A04);
    }
}
