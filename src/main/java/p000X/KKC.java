package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKC implements InterfaceC22081AfH, EA1 {
    public long A00;
    public CO2 A01;

    @Override // p000X.EA1
    public /* synthetic */ InterfaceC55946Rsz Anf() {
        return null;
    }

    @Override // p000X.EA1
    public InterfaceC55946Rsz Cja() {
        long j = this.A00;
        CO2 co2 = this.A01;
        C24750yX.A0G(co2, 2);
        C38298IFz c38298IFz = new C38298IFz();
        c38298IFz.A00 = j;
        c38298IFz.A01 = co2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38298IFz;
    }

    @Override // p000X.InterfaceC22081AfH
    public InterfaceC55946Rsz Cjg() {
        long j = this.A00;
        CO2 co2 = this.A01;
        C24750yX.A0G(co2, 2);
        C38298IFz c38298IFz = new C38298IFz();
        c38298IFz.A00 = j;
        c38298IFz.A01 = co2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38298IFz;
    }
}
