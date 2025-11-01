package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Mf8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC47259Mf8 {
    public static void A00(MVP mvp, OYN oyn) {
        InterfaceC50836Of6 interfaceC50836Of6BMN = oyn.BMN();
        C24750yX.A0G(interfaceC50836Of6BMN, 0);
        mvp.A00 = interfaceC50836Of6BMN;
        mvp.A02 = new NtC(oyn);
        int iB4D = interfaceC50836Of6BMN.B4D();
        NtD ntD = new NtD();
        ntD.A00 = iB4D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mvp.A04 = C24750yX.A07(ntD);
        mvp.A05 = true;
        mvp.A06 = true;
    }
}
