package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JRB {
    public static final JRB A02;
    public boolean A00;
    public boolean A01;

    static {
        JRB jrb = new JRB();
        jrb.A00 = true;
        jrb.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = jrb;
    }
}
