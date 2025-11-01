package p000X;

/* renamed from: X.GCd */
/* loaded from: classes7.dex */
public final class C34200GCd {
    public final float A00;
    public final float A01;
    public final int A02;
    public final String A03;

    public C34200GCd(String str, float f, float f2, int i) {
        this.A00 = f;
        this.A01 = f2;
        this.A03 = str;
        this.A02 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34200GCd) {
                C34200GCd c34200GCd = (C34200GCd) obj;
                if (this.A00 == c34200GCd.A00 && this.A01 == c34200GCd.A01 && C24750yX.areEqual(this.A03, c34200GCd.A03) && this.A02 == c34200GCd.A02) {
                    "".equals("");
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07("", ((C2N6.A04(this.A03, ((932077 + Float.floatToIntBits(this.A00)) * 31) + Float.floatToIntBits(this.A01)) * 31) + this.A02) * 31);
    }
}
