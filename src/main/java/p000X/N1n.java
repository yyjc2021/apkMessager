package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N1n {
    public int A00;
    public EnumC54752cI A01;

    public N1n(EnumC54752cI enumC54752cI, int i) {
        this.A00 = i;
        this.A01 = enumC54752cI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                N1n n1n = (N1n) obj;
                if (this.A00 != n1n.A00 || this.A01 != n1n.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), this.A01);
    }
}
