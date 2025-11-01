package p000X;

/* renamed from: X.6Z0 */
/* loaded from: classes4.dex */
public final class C6Z0 extends C0JW {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public C6Z0(float f, float f2, float f3, float f4) {
        this.A03 = f;
        this.A02 = f2;
        this.A00 = f3;
        this.A01 = f4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6Z0) {
                C6Z0 c6z0 = (C6Z0) obj;
                if (Float.compare(this.A03, c6z0.A03) != 0 || Float.compare(this.A02, c6z0.A02) != 0 || Float.compare(this.A00, c6z0.A00) != 0 || Float.compare(this.A01, c6z0.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(Float.floatToIntBits(this.A03) * 31, this.A02), this.A00) + Float.floatToIntBits(this.A01);
    }
}
