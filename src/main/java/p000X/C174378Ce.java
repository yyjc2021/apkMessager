package p000X;

/* renamed from: X.8Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174378Ce {
    public final int A00;
    public final int A01;

    public C174378Ce(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean A00(C174378Ce c174378Ce) {
        return c174378Ce != null && this.A01 == c174378Ce.A01 && this.A00 == c174378Ce.A00;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C174378Ce)) {
            return false;
        }
        return A00((C174378Ce) obj);
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0B(this.A01, this.A00, "x");
    }
}
