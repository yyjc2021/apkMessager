package p000X;

/* renamed from: X.6MT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MT {
    public final int A00;
    public final int A01;

    public C6MT(int i, int i2) {
        this.A01 = i2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6MT) {
                C6MT c6mt = (C6MT) obj;
                if (this.A01 != c6mt.A01 || this.A00 != c6mt.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((16337 + this.A01) * 31) + this.A00) * 31;
    }
}
