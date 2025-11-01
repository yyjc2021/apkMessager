package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3LK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3LK {
    public static final C3LK A03 = new C3LK();
    public C30441Nv A01 = new C30441Nv();
    public long A00 = 0;
    public boolean A02 = false;

    public C3LK() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof C3LK) {
                    C3LK c3lk = (C3LK) obj;
                    if (!this.A01.equals(c3lk.A01) || this.A00 != c3lk.A00 || this.A02 != c3lk.A02) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
