package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MCE extends O6K {
    public long A00;

    public MCE(long j) {
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        O6K o6k = (O6K) obj;
        int iA01 = A01();
        int iA012 = o6k.A01();
        if (iA01 != iA012) {
            return iA01 - iA012;
        }
        long jAbs = Math.abs(this.A00);
        long jAbs2 = Math.abs(((MCE) o6k).A00);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.A00 == ((MCE) obj).A00);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(A01()), Long.valueOf(this.A00));
    }

    public final String toString() {
        return Long.toString(this.A00);
    }
}
