package p000X;

/* loaded from: classes6.dex */
public final class BQR extends C0JW {
    public long A00;
    public BSk A01;
    public C22775ArS A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQR) {
                BQR bqr = (BQR) obj;
                if (!C24750yX.areEqual(this.A04, bqr.A04) || !C24750yX.areEqual(this.A03, bqr.A03) || !C24750yX.areEqual(this.A06, bqr.A06) || !C24750yX.areEqual(this.A05, bqr.A05) || this.A00 != bqr.A00 || this.A07 != bqr.A07 || !C24750yX.areEqual(this.A02, bqr.A02) || !C24750yX.areEqual(this.A01, bqr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04))))), this.A07)));
    }
}
