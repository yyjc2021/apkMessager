package p000X;

/* renamed from: X.2Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53292Zf {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;

    public C53292Zf(float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4, int i5) {
        this.A00 = f;
        this.A01 = f2;
        this.A05 = i;
        this.A06 = i2;
        this.A02 = f3;
        this.A03 = f4;
        this.A07 = i3;
        this.A04 = f5;
        this.A08 = i4;
        this.A09 = i5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53292Zf) {
                C53292Zf c53292Zf = (C53292Zf) obj;
                if (this.A00 != c53292Zf.A00 || this.A01 != c53292Zf.A01 || this.A05 != c53292Zf.A05 || this.A06 != c53292Zf.A06 || this.A02 != c53292Zf.A02 || this.A03 != c53292Zf.A03 || this.A07 != c53292Zf.A07 || this.A04 != c53292Zf.A04 || this.A08 != c53292Zf.A08 || this.A09 != c53292Zf.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iFloatToIntBits = (((((((((((((((((((Float.floatToIntBits(this.A00) + 31) * 31) + Float.floatToIntBits(this.A01)) * 31) + this.A05) * 31) + this.A06) * 31) + Float.floatToIntBits(this.A02)) * 31) + Float.floatToIntBits(this.A03)) * 31) + this.A07) * 31) + Float.floatToIntBits(this.A04)) * 31) + this.A08) * 31) + this.A09) * 31;
        int iFloatToIntBits2 = Float.floatToIntBits(0.0f);
        return (((iFloatToIntBits + iFloatToIntBits2) * 31) + iFloatToIntBits2) * 31;
    }
}
