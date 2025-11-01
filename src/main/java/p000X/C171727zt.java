package p000X;

/* renamed from: X.7zt */
/* loaded from: classes5.dex */
public final class C171727zt extends C0JW {
    public final int A00;
    public final int A01;
    public final long A02;

    public C171727zt(int i, int i2, long j) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C171727zt) {
                C171727zt c171727zt = (C171727zt) obj;
                if (this.A00 != c171727zt.A00 || this.A01 != c171727zt.A01 || this.A02 != c171727zt.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A01) * 31) + C18O.A00(this.A02);
    }
}
