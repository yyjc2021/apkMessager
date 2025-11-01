package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.N1x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48385N1x {
    public static C48385N1x A02;
    public int A00;
    public int A01;

    static {
        C48385N1x c48385N1x = new C48385N1x();
        c48385N1x.A00 = 500;
        c48385N1x.A01 = 2000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c48385N1x;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C48385N1x) {
                C48385N1x c48385N1x = (C48385N1x) obj;
                if (this.A00 != c48385N1x.A00 || this.A01 != c48385N1x.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), Integer.valueOf(this.A01));
    }
}
