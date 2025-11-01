package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0P implements InterfaceC164687mb {
    public final InterfaceC55963RtL A00;

    public R0P(InterfaceC55963RtL interfaceC55963RtL) {
        C24750yX.A0G(interfaceC55963RtL, 1);
        this.A00 = interfaceC55963RtL;
    }

    @Override // p000X.InterfaceC164687mb
    public /* synthetic */ InterfaceC164687mb BLo() {
        return this;
    }

    @Override // p000X.InterfaceC164687mb
    public void BTG(C7B7 c7b7) {
        C24750yX.A0G(c7b7, 0);
        InterfaceC55963RtL interfaceC55963RtL = this.A00;
        RIA ria = new RIA();
        ria.A00 = c7b7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC55963RtL.BTS(ria);
    }

    @Override // p000X.InterfaceC164687mb
    public int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) {
        C24750yX.A0I(interfaceC56107Rw7, c6o0);
        C53417QGi c53417QGi = new C53417QGi();
        c53417QGi.A00 = c6o0.A00;
        InterfaceC55963RtL interfaceC55963RtL = this.A00;
        RI7 ri7 = new RI7();
        ri7.A00 = interfaceC56107Rw7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iCkh = interfaceC55963RtL.Ckh(ri7, c53417QGi);
        c6o0.A00 = c53417QGi.A00;
        return iCkh;
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        this.A00.CuT(j, j2);
    }

    @Override // p000X.InterfaceC164687mb
    public boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) {
        C24750yX.A0G(interfaceC56107Rw7, 0);
        InterfaceC55963RtL interfaceC55963RtL = this.A00;
        RI7 ri7 = new RI7();
        ri7.A00 = interfaceC56107Rw7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return interfaceC55963RtL.DBG(ri7);
    }

    @Override // p000X.InterfaceC164687mb
    public void release() {
        this.A00.release();
    }
}
