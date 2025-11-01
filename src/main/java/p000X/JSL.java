package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JSL {
    public C41772JnI A00;
    public C41777JnN A01;
    public C40930JYk A02;

    public JSL() {
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A03;
        U5H u5h = U5H.A01;
        C24750yX.A0G(u5h, 2);
        C41772JnI c41772JnI = new C41772JnI();
        c41772JnI.A04 = enumC39956Ixd;
        c41772JnI.A07 = u5h;
        c41772JnI.A06 = u5h;
        c41772JnI.A03 = 0;
        c41772JnI.A02 = 0;
        c41772JnI.A08 = false;
        c41772JnI.A00 = 0;
        c41772JnI.A05 = null;
        c41772JnI.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c41772JnI;
        C40930JYk c40930JYk = new C40930JYk();
        c40930JYk.A00 = enumC39956Ixd;
        c40930JYk.A01 = u5h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c40930JYk;
        C40302J8x c40302J8x = new C40302J8x();
        c40302J8x.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = new C41777JnN(c40302J8x, null, null, null, "", null, null, u5h, false, false, false);
    }
}
