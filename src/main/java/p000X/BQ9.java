package p000X;

/* loaded from: classes6.dex */
public final class BQ9 extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ9) {
                BQ9 bq9 = (BQ9) obj;
                if (this.A00 != bq9.A00 || this.A01 != bq9.A01 || !C24750yX.areEqual(this.A04, bq9.A04) || this.A02 != bq9.A02 || !C24750yX.areEqual(this.A03, bq9.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AbstractC22364AkP.A00(this.A02, AnonymousClass001.A04(this.A04, ((this.A00 * 31) + this.A01) * 31)));
    }
}
