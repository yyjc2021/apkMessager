package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N6Z {
    public static final MX4 A00(Object obj) {
        MX4 mx4 = new MX4();
        mx4.A00 = obj;
        mx4.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mx4;
    }

    public static final MX4 A01(Throwable th) {
        MX4 mx4 = new MX4();
        mx4.A00 = null;
        mx4.A01 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mx4;
    }
}
