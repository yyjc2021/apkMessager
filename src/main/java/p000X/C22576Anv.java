package p000X;

/* renamed from: X.Anv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22576Anv extends C0JW {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03 = 1.0f;

    public C22576Anv(float f, float f2, float f3) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22576Anv) {
                C22576Anv c22576Anv = (C22576Anv) obj;
                if (Float.compare(this.A00, c22576Anv.A00) != 0 || Float.compare(this.A01, c22576Anv.A01) != 0 || Float.compare(this.A02, c22576Anv.A02) != 0 || Float.compare(this.A03, c22576Anv.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01), this.A02) + Float.floatToIntBits(this.A03);
    }
}
