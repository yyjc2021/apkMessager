package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70B implements InterfaceC21900AcK {
    public final int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C70B(int i, boolean z, boolean z2, boolean z3) {
        this.A01 = z;
        this.A02 = z2;
        this.A03 = z3;
        this.A00 = i;
    }

    @NeverInline
    public static void A00(InterfaceC1518978u interfaceC1518978u, C70B c70b) {
        interfaceC1518978u.Cvj(new C70B(c70b.A00, c70b.A01, true, c70b.A03));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70B) {
                C70B c70b = (C70B) obj;
                if (this.A01 != c70b.A01 || this.A02 != c70b.A02 || this.A03 != c70b.A03 || this.A00 != c70b.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A02(C2N6.A02(C2N6.A05(this.A01), this.A02), this.A03) * 31) + this.A00;
    }
}
