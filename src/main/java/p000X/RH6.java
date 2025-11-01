package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RH6 implements InterfaceC55766Rp1 {
    public final QI7 A00 = new QI7();

    @Override // p000X.InterfaceC55766Rp1
    public /* bridge */ /* synthetic */ InterfaceC56105Rw5 AJy() {
        QI7 qi7 = this.A00;
        Pbm pbm = new Pbm();
        pbm.A00 = 8000;
        pbm.A01 = 8000;
        pbm.A04 = qi7;
        pbm.A05 = new QI7();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pbm;
    }
}
