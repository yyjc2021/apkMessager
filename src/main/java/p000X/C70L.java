package p000X;

/* renamed from: X.70L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70L implements InterfaceC21900AcK {
    public final int A00;
    public final int A01;
    public final boolean A02;

    public C70L(boolean z, int i, int i2) {
        this.A02 = z;
        this.A00 = i;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70L) {
                C70L c70l = (C70L) obj;
                if (this.A02 != c70l.A02 || this.A00 != c70l.A00 || this.A01 != c70l.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A05(this.A02) * 31) + this.A00) * 31) + this.A01;
    }
}
