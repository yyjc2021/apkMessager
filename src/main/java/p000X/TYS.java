package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYS implements InterfaceC60041U5b {
    public final TCN A00;

    public TYS(InterfaceC60178UCi interfaceC60178UCi) {
        float f = AbstractC57739SuN.A00;
        TCN tcn = new TCN();
        tcn.A00 = f;
        tcn.A02 = interfaceC60178UCi;
        float fAjX = interfaceC60178UCi.AjX();
        float f2 = AbstractC57737SuL.A00;
        tcn.A01 = fAjX * 386.0878f * 160.0f * 0.84f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tcn;
    }
}
