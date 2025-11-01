package p000X;

/* renamed from: X.AtZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22901AtZ extends C0JW {

    /* renamed from: $t */
    public final int f1024$t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;

    public C22901AtZ(float f, float f2, float f3, int i, int i2) {
        this.f1024$t = i2;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f1024$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C22901AtZ)) {
            return false;
        }
        C22901AtZ c22901AtZ = (C22901AtZ) obj;
        return c22901AtZ.f1024$t == i && Float.compare(this.A00, c22901AtZ.A00) == 0 && Float.compare(this.A01, c22901AtZ.A01) == 0 && Float.compare(this.A02, c22901AtZ.A02) == 0 && this.A03 == c22901AtZ.A03;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01), this.A02) + this.A03;
    }
}
