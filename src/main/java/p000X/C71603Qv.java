package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71603Qv implements InterfaceC88784By {
    public int A00;
    public int A01;
    public InterfaceC88784By A02;
    public boolean A03;

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        if (c4Hb.BaC() && !this.A03) {
            this.A02.CjS(interfaceC877346o, c4Hb);
            return;
        }
        InterfaceC88784By interfaceC88784By = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        C32T c32t = new C32T(interfaceC877346o);
        c32t.A01 = i;
        c32t.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC88784By.CjS(c32t, c4Hb);
    }
}
