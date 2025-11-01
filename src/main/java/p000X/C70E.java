package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70E implements InterfaceC21900AcK {
    public final boolean A00;
    public final boolean A01;

    public C70E() {
        this.A00 = false;
        this.A01 = false;
    }

    @NeverInline
    public C70E(C7YR c7yr) {
        this.A00 = c7yr.A00;
        this.A01 = c7yr.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70E) {
                C70E c70e = (C70E) obj;
                if (this.A00 != c70e.A00 || this.A01 != c70e.A01) {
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
