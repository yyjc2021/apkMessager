package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHV extends C0JW {
    public int A02 = 10;
    public double A00 = 0.0d;
    public int A01 = 0;

    public SHV() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHV) {
                SHV shv = (SHV) obj;
                if (this.A02 != shv.A02 || Double.compare(this.A00, shv.A00) != 0 || this.A01 != shv.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02 * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A01;
    }
}
