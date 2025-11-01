package p000X;

/* renamed from: X.8y2 */
/* loaded from: classes5.dex */
public final class C190468y2 extends C0JW {

    /* renamed from: $t */
    public final int f579$t;
    public final float A00;
    public final float A01;
    public final float A02;

    public C190468y2(float f, float f2, float f3, int i) {
        this.f579$t = i;
        switch (i) {
            case 0:
                this.A00 = f;
                this.A02 = f2;
                this.A01 = f3;
                break;
            case 1:
                this.A02 = f;
                this.A01 = f2;
                this.A00 = f3;
                break;
            default:
                this.A00 = f;
                this.A01 = f2;
                this.A02 = f3;
                break;
        }
    }

    public boolean equals(Object obj) {
        float f;
        float f2;
        switch (this.f579$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C190468y2)) {
                    return false;
                }
                C190468y2 c190468y2 = (C190468y2) obj;
                if (c190468y2.f579$t != 0 || Float.compare(this.A00, c190468y2.A00) != 0 || Float.compare(this.A02, c190468y2.A02) != 0) {
                    return false;
                }
                f = this.A01;
                f2 = c190468y2.A01;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C190468y2)) {
                    return false;
                }
                C190468y2 c190468y22 = (C190468y2) obj;
                if (c190468y22.f579$t != 1 || Float.compare(this.A02, c190468y22.A02) != 0 || Float.compare(this.A01, c190468y22.A01) != 0) {
                    return false;
                }
                f = this.A00;
                f2 = c190468y22.A00;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C190468y2)) {
                    return false;
                }
                C190468y2 c190468y23 = (C190468y2) obj;
                if (c190468y23.f579$t != 2 || Float.compare(this.A00, c190468y23.A00) != 0 || Float.compare(this.A01, c190468y23.A01) != 0) {
                    return false;
                }
                f = this.A02;
                f2 = c190468y23.A02;
                break;
        }
        return Float.compare(f, f2) == 0;
    }

    public int hashCode() {
        int iA01;
        float f;
        switch (this.f579$t) {
            case 0:
                iA01 = C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A02);
                f = this.A01;
                break;
            case 1:
                iA01 = C18N.A01(Float.floatToIntBits(this.A02) * 31, this.A01);
                f = this.A00;
                break;
            default:
                iA01 = C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01);
                f = this.A02;
                break;
        }
        return iA01 + Float.floatToIntBits(f);
    }
}
