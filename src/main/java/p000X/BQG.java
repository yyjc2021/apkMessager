package p000X;

/* loaded from: classes6.dex */
public final class BQG extends C0JW {
    public int A00;
    public EnumC25918CJq A01;
    public String A02;
    public String A03;
    public String A04;
    public InterfaceC60216UDy A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQG) {
                BQG bqg = (BQG) obj;
                if (!C24750yX.areEqual(this.A02, bqg.A02) || !C24750yX.areEqual(this.A04, bqg.A04) || !C24750yX.areEqual(this.A03, bqg.A03) || this.A01 != bqg.A01 || this.A00 != bqg.A00 || !C24750yX.areEqual(this.A05, bqg.A05) || this.A06 != bqg.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A05, (AnonymousClass002.A03(this.A01, (AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A03)) * 31) + this.A00) * 31), this.A06);
    }
}
