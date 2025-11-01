package p000X;

/* loaded from: classes6.dex */
public final class BQZ extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public CLH A04;
    public Long A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQZ) {
                BQZ bqz = (BQZ) obj;
                if (this.A03 != bqz.A03 || this.A00 != bqz.A00 || !C24750yX.areEqual(this.A06, bqz.A06) || !C24750yX.areEqual(this.A05, bqz.A05) || !C24750yX.areEqual(this.A07, bqz.A07) || !C24750yX.areEqual(this.A09, bqz.A09) || !C24750yX.areEqual(this.A08, bqz.A08) || this.A01 != bqz.A01 || this.A02 != bqz.A02 || this.A0A != bqz.A0A || this.A04 != bqz.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AbstractC56782gY.A01(AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A08, (AnonymousClass001.A04(this.A07, (((AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A03)) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A09)) * 31))), this.A0A));
    }
}
