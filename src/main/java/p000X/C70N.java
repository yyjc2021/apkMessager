package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70N implements InterfaceC21900AcK {
    public final int A00;
    public final C142566lf A01;

    public C70N(C142566lf c142566lf, int i) {
        this.A01 = c142566lf;
        this.A00 = i;
    }

    @NeverInline
    public C70N(C7YS c7ys) {
        this.A01 = c7ys.A01;
        this.A00 = c7ys.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70N) {
                C70N c70n = (C70N) obj;
                if (!C24750yX.areEqual(this.A01, c70n.A01) || this.A00 != c70n.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A03(this.A01) * 31) + this.A00;
    }
}
