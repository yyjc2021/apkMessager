package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RIA implements InterfaceC56085Rva {
    public C7B7 A00;

    @Override // p000X.InterfaceC56085Rva
    public void ARX() {
        this.A00.ARX();
    }

    @Override // p000X.InterfaceC56085Rva
    public void CuW(InterfaceC55891Rrs interfaceC55891Rrs) {
        C24750yX.A0G(interfaceC55891Rrs, 0);
        if (interfaceC55891Rrs instanceof RIR) {
            RIR rir = (RIR) interfaceC55891Rrs;
            this.A00.CuU(new C54307R0b(rir.A01, rir.A03, rir.A02, rir.A04));
        } else {
            C7B7 c7b7 = this.A00;
            R0X r0x = new R0X();
            r0x.A00 = interfaceC55891Rrs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c7b7.CuU(r0x);
        }
    }

    @Override // p000X.InterfaceC56085Rva
    public InterfaceC56102Rvs DFQ(int i, int i2) {
        InterfaceC55965RtN interfaceC55965RtNDFP = this.A00.DFP(i, i2);
        C24750yX.A0C(interfaceC55965RtNDFP);
        RIX rix = new RIX();
        rix.A00 = interfaceC55965RtNDFP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rix;
    }
}
