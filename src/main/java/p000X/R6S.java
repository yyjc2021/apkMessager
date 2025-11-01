package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6S implements InterfaceC55802Rpw {
    @Override // p000X.InterfaceC55802Rpw
    public InterfaceC55974Rta AKP(InterfaceC55992Rtt interfaceC55992Rtt, int i, int i2, boolean z) {
        C8DN c8dnAkx = interfaceC55992Rtt.Akx();
        boolean z2 = false;
        if (c8dnAkx != null && (c8dnAkx.A00 & 32) != 0) {
            z2 = true;
        }
        R60 r60 = new R60();
        QZg qZg = new QZg(i, i2, z2);
        r60.A03 = qZg;
        r60.A02 = qZg.A02;
        r60.A01 = qZg.A01;
        r60.A00 = qZg.A00;
        r60.A05 = qZg.A04;
        QPw qPw = qZg.A03;
        C24750yX.A0B(qPw);
        r60.A04 = qPw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            r60.A03.A00();
        }
        return r60;
    }

    @Override // p000X.InterfaceC55802Rpw
    public QPw ALH() {
        return C53901QiH.A00();
    }
}
