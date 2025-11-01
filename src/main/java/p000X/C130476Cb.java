package p000X;

/* renamed from: X.6Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130476Cb extends C0JW {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C130476Cb(boolean z, boolean z2, boolean z3, boolean z4) {
        this.A00 = z;
        this.A03 = z2;
        this.A02 = z3;
        this.A01 = z4;
    }

    public final boolean A00() {
        return this.A00 && this.A03 && !this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130476Cb) {
                C130476Cb c130476Cb = (C130476Cb) obj;
                if (this.A00 != c130476Cb.A00 || this.A03 != c130476Cb.A03 || this.A02 != c130476Cb.A02 || this.A01 != c130476Cb.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AbstractC56782gY.A02(this.A00) * 31) + AbstractC56782gY.A02(this.A03)) * 31) + AbstractC56782gY.A02(this.A02)) * 31) + AbstractC56782gY.A02(this.A01);
    }

    public C130476Cb() {
        this(false, false, false, false);
    }
}
