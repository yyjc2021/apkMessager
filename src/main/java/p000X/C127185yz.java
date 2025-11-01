package p000X;

import java.util.Arrays;

/* renamed from: X.5yz */
/* loaded from: classes4.dex */
public final class C127185yz {
    public Integer A04 = C0RG.A01;
    public boolean A05 = false;
    public float[] A07 = null;
    public int A03 = 0;
    public float A00 = 0.0f;
    public int A02 = 0;
    public float A01 = 0.0f;
    public boolean A06 = false;

    public void A00(float f) {
        float[] fArr = this.A07;
        if (fArr == null) {
            fArr = new float[8];
            this.A07 = fArr;
        }
        Arrays.fill(fArr, f);
    }

    public void A01(float f, float f2, float f3, float f4) {
        float[] fArr = this.A07;
        if (fArr == null) {
            fArr = new float[8];
            this.A07 = fArr;
        }
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
    }

    public void A02(float f, int i) {
        C0CO.A05(C18O.A1S((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))), "the border width cannot be < 0");
        this.A00 = f;
        this.A02 = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C127185yz c127185yz = (C127185yz) obj;
        if (this.A05 == c127185yz.A05 && this.A03 == c127185yz.A03 && Float.compare(c127185yz.A00, this.A00) == 0 && this.A02 == c127185yz.A02 && Float.compare(c127185yz.A01, this.A01) == 0 && this.A04 == c127185yz.A04 && this.A06 == c127185yz.A06) {
            return Arrays.equals(this.A07, c127185yz.A07);
        }
        return false;
    }

    public int hashCode() {
        int iIntValue = this.A04.intValue();
        int iHashCode = ((((iIntValue != 0 ? "BITMAP_ONLY" : "OVERLAY_COLOR").hashCode() + iIntValue) * 31) + (this.A05 ? 1 : 0)) * 31;
        float[] fArr = this.A07;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.A03) * 31;
        float f = this.A00;
        int iFloatToIntBits = (((iHashCode2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.A02) * 31;
        float f2 = this.A01;
        return (((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31) + (this.A06 ? 1 : 0)) * 31;
    }
}
