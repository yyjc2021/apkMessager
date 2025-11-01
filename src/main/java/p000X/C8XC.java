package p000X;

/* renamed from: X.8XC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XC extends C0JW {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;

    public final int A00() {
        int i;
        int i2;
        if (!A03() || (i = this.A04) <= 0 || (i2 = this.A05) <= 0) {
            return 0;
        }
        return Math.min((int) Math.ceil(((this.A06 * this.A07) * 100.0d) / (i * i2)), 100);
    }

    public final int A01() {
        int i;
        int i2;
        if (!A03() || (i = this.A02) == 0 || (i2 = this.A03) == 0) {
            return 0;
        }
        return Math.min((int) Math.ceil(((this.A06 * this.A07) * 100.0d) / (i * i2)), 100);
    }

    public final int A02() {
        return Math.min((int) Math.ceil((this.A00 * this.A01) / 100.0d), 100);
    }

    public final boolean A03() {
        return this.A00 > 0.0f && this.A01 > 0.0f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8XC) {
                C8XC c8xc = (C8XC) obj;
                if (Float.compare(this.A00, c8xc.A00) != 0 || Float.compare(this.A01, c8xc.A01) != 0 || this.A02 != c8xc.A02 || this.A03 != c8xc.A03 || this.A06 != c8xc.A06 || this.A07 != c8xc.A07 || this.A04 != c8xc.A04 || this.A05 != c8xc.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01) + this.A02) * 31) + this.A03) * 31) + this.A06) * 31) + this.A07) * 31) + this.A04) * 31) + this.A05;
    }
}
