package p000X;

/* renamed from: X.Lpf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46078Lpf extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public Long A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46078Lpf) {
                C46078Lpf c46078Lpf = (C46078Lpf) obj;
                if (this.A02 != c46078Lpf.A02 || this.A05 != c46078Lpf.A05 || this.A01 != c46078Lpf.A01 || this.A00 != c46078Lpf.A00 || !C24750yX.areEqual(this.A03, c46078Lpf.A03) || !C24750yX.areEqual(this.A04, c46078Lpf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        return ((AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AbstractC56782gY.A01(((int) (j ^ (j >>> 32))) * 31, this.A05))) + AnonymousClass001.A00(this.A03)) * 31 * 31 * 31) + AbstractC93734aB.A04(this.A04);
    }
}
