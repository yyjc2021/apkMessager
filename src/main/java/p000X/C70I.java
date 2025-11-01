package p000X;

/* renamed from: X.70I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70I implements InterfaceC21900AcK {
    public final boolean A00;
    public final boolean A01;

    public C70I(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70I) {
                C70I c70i = (C70I) obj;
                if (this.A00 != c70i.A00 || this.A01 != c70i.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A05(this.A00), this.A01);
    }
}
