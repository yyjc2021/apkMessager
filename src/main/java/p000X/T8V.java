package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class T8V {
    public static final C56438S6n A00;
    public static final C56438S6n A01;

    static {
        U13 u13 = U13.A00;
        C56438S6n c56438S6n = new C56438S6n();
        c56438S6n.A00 = u13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c56438S6n;
        U14 u14 = U14.A00;
        C56438S6n c56438S6n2 = new C56438S6n();
        c56438S6n2.A00 = u14;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c56438S6n2;
    }
}
