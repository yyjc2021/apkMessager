package p000X;

/* loaded from: classes6.dex */
public final class BQI extends C0JW {
    public int A00;
    public long A01;
    public Boolean A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQI) {
                BQI bqi = (BQI) obj;
                if (this.A01 != bqi.A01 || !C24750yX.areEqual(this.A04, bqi.A04) || !C24750yX.areEqual(this.A05, bqi.A05) || !C24750yX.areEqual(this.A03, bqi.A03) || !C24750yX.areEqual(this.A02, bqi.A02) || !C24750yX.areEqual(this.A06, bqi.A06) || this.A00 != bqi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A06, (AnonymousClass001.A04(this.A03, (AnonymousClass001.A04(this.A04, AbstractC22358AkJ.A03(this.A01)) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A02)) * 31) + this.A00;
    }
}
