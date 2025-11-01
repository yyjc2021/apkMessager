package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.72Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72Z implements InterfaceC21900AcK {
    public boolean A00 = false;
    public boolean A01 = false;

    public C72Z() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C72Z) {
                C72Z c72z = (C72Z) obj;
                if (this.A00 != c72z.A00 || this.A01 != c72z.A01) {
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
