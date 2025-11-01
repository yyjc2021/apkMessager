package p000X;

/* renamed from: X.3qe */
/* loaded from: classes3.dex */
public final class C81653qe extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Integer A04;
    public final boolean A05;
    public final boolean A06;

    public C81653qe(Integer num, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.A04 = num;
        this.A03 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
        this.A05 = z;
        this.A06 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C81653qe) {
                C81653qe c81653qe = (C81653qe) obj;
                if (!C24750yX.areEqual(this.A04, c81653qe.A04) || this.A03 != c81653qe.A03 || this.A00 != c81653qe.A00 || Float.compare(0.0f, 0.0f) != 0 || this.A02 != c81653qe.A02 || this.A01 != c81653qe.A01 || this.A05 != c81653qe.A05 || this.A06 != c81653qe.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AnonymousClass001.A00(this.A04) * 31) + this.A03) * 31) + this.A00) * 31) + Float.floatToIntBits(0.0f)) * 31) + this.A02) * 31) + this.A01) * 31) + AbstractC56782gY.A02(this.A05)) * 31) + AbstractC56782gY.A02(this.A06)) * 31;
    }
}
