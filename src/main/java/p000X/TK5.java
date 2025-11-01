package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TK5 {
    public static final InterfaceC17960lN A00;

    static {
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        A00 = c17980lP;
    }

    public static final SHX A00(int i, int i2, long j, long j2, long j3, long j4) {
        long jNow = A00.now() / 1000;
        long j5 = 0;
        if (j != 0 && j != Long.MAX_VALUE) {
            j5 = jNow - (j / 1000);
        }
        SHX shx = new SHX();
        shx.A05 = j5;
        shx.A02 = j2;
        shx.A00 = i;
        shx.A04 = j3;
        shx.A03 = j4;
        shx.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return shx;
    }
}
