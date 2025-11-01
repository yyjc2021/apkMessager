package p000X;

/* loaded from: classes6.dex */
public final class BQ2 extends C0JW {
    public int A00;
    public BTR A01;
    public EnumC131556Ha A02;
    public C5VV A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ2) {
                BQ2 bq2 = (BQ2) obj;
                if (!C24750yX.areEqual(this.A01, bq2.A01) || this.A00 != bq2.A00 || this.A03 != bq2.A03 || this.A02 != bq2.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A03, (C18N.A06(this.A01) + this.A00) * 31));
    }
}
