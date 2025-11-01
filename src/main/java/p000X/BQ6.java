package p000X;

/* loaded from: classes6.dex */
public final class BQ6 extends C0JW {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ6) {
                BQ6 bq6 = (BQ6) obj;
                if (!C24750yX.areEqual(this.A04, bq6.A04) || !C24750yX.areEqual(this.A03, bq6.A03) || !C24750yX.areEqual(this.A01, bq6.A01) || this.A00 != bq6.A00 || !C24750yX.areEqual(this.A02, bq6.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)))));
    }
}
