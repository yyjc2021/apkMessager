package p000X;

/* loaded from: classes10.dex */
public final class P1C extends C0JW {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P1C(int i, int i2, float f) {
        boolean z;
        this.A03 = i;
        this.A02 = i2;
        this.A01 = f;
        if (i <= 0 || i2 <= 0) {
            z = false;
        } else {
            z = true;
            if (f <= 0.0f) {
            }
        }
        this.A04 = z;
        this.A00 = !z ? 1.0f : (i * f) / i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P1C) {
                P1C p1c = (P1C) obj;
                if (this.A03 != p1c.A03 || this.A02 != p1c.A02 || Float.compare(this.A01, p1c.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A03 * 31) + this.A02) * 31) + Float.floatToIntBits(this.A01);
    }

    public P1C() {
        this(0, 0, 0.0f);
    }
}
