package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QCz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53343QCz {
    public static final InterfaceC56074RvO A00;
    public static final InterfaceC56074RvO A01;

    static {
        C55344Rg8 c55344Rg8 = C55344Rg8.A00;
        QMo qMo = new QMo();
        RZ5 rz5 = new RZ5();
        rz5.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55344Rg8.invoke(rz5);
        C55394RhA c55394RhAA00 = RZH.A00(rz5);
        C55387Rh3 c55387Rh3 = new C55387Rh3();
        c55387Rh3.A00 = c55394RhAA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c55387Rh3;
        C55350RgG c55350RgG = C55350RgG.A00;
        QMo qMo2 = new QMo();
        RZ5 rz52 = new RZ5();
        rz52.A00 = qMo2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55350RgG.invoke(rz52);
        C55394RhA c55394RhAA002 = RZH.A00(rz52);
        C55387Rh3 c55387Rh32 = new C55387Rh3();
        c55387Rh32.A00 = c55394RhAA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c55387Rh32;
    }
}
