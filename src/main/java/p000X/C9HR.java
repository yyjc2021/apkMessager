package p000X;

/* renamed from: X.9HR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HR extends C0JW {
    public float A00;
    public float A01;
    public final int A02;
    public final boolean A03;

    public C9HR(float f, float f2, int i, boolean z) {
        this.A02 = i;
        this.A03 = z;
        this.A01 = f;
        this.A00 = f2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HR) {
                C9HR c9hr = (C9HR) obj;
                if (this.A02 != c9hr.A02 || this.A03 != c9hr.A03 || Float.compare(this.A01, c9hr.A01) != 0 || Float.compare(this.A00, c9hr.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(AbstractC56782gY.A01(this.A02 * 31, this.A03), this.A01) + Float.floatToIntBits(this.A00);
    }
}
