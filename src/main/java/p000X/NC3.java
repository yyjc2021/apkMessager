package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NC3 {
    public static final O37 A00;
    public static final O37 A01;
    public static final O37 A02;
    public static final O37 A03;
    public static final O37 A04;
    public static final O37 A05;
    public static final O37 A06;
    public static final O37 A07;

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MBs mBs = new MBs();
        mBs.A00 = "FIDO";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46917MWf c46917MWf = new C46917MWf();
        c46917MWf.A00 = mBs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c46917MWf.A00(true);
        A01 = c46917MWf.A00(true);
        A02 = c46917MWf.A00(false);
        A03 = c46917MWf.A00(true);
        A04 = c46917MWf.A00(false);
        A05 = c46917MWf.A00(false);
        A06 = c46917MWf.A00(false);
        A07 = c46917MWf.A00(false);
    }
}
