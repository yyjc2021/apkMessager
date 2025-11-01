package p000X;

/* renamed from: X.AtO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22891AtO extends C0JW {

    /* renamed from: $t */
    public final int f1022$t;
    public final float A00;
    public final int A01;

    public C22891AtO(int i, int i2, float f) {
        this.f1022$t = i2;
        this.A00 = f;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this.f1022$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22891AtO)) {
                return false;
            }
            C22891AtO c22891AtO = (C22891AtO) obj;
            return c22891AtO.f1022$t == 1 && Float.compare(this.A00, c22891AtO.A00) == 0 && this.A01 == c22891AtO.A01;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22891AtO)) {
            return false;
        }
        C22891AtO c22891AtO2 = (C22891AtO) obj;
        return c22891AtO2.f1022$t == 0 && this.A01 == c22891AtO2.A01 && Float.compare(this.A00, c22891AtO2.A00) == 0;
    }

    public int hashCode() {
        int iFloatToIntBits;
        int iFloatToIntBits2;
        if (this.f1022$t != 0) {
            iFloatToIntBits = Float.floatToIntBits(this.A00) * 31;
            iFloatToIntBits2 = this.A01;
        } else {
            iFloatToIntBits = this.A01 * 31;
            iFloatToIntBits2 = Float.floatToIntBits(this.A00);
        }
        return iFloatToIntBits + iFloatToIntBits2;
    }
}
