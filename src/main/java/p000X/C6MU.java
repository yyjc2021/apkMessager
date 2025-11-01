package p000X;

/* renamed from: X.6MU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MU {
    public static final C6MU A02 = new C6MU(-1, -1);
    public final int A00;
    public final int A01;

    static {
        new C6MU(0, 0);
    }

    public C6MU(int i, int i2) {
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C6MU) {
                    C6MU c6mu = (C6MU) obj;
                    if (this.A01 != c6mu.A01 || this.A00 != c6mu.A00) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.A00;
        int i2 = this.A01;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        return AbstractC10760Rg.A0B(this.A01, this.A00, "x");
    }
}
