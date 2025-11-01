package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NDT {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public static NDT A00() {
        return A01(true);
    }

    public static NDT A01(boolean z) {
        NDT ndt = new NDT();
        ndt.A03 = z;
        ndt.A02 = null;
        ndt.A01 = null;
        ndt.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ndt;
    }
}
