package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KHM implements InterfaceC44537KyJ {
    public final /* synthetic */ C41723JmT A00;

    public KHM(C41723JmT c41723JmT) {
        this.A00 = c41723JmT;
    }

    @Override // p000X.InterfaceC44537KyJ
    public void CPb(C40798JSx c40798JSx) {
        C24750yX.A0G(c40798JSx, 0);
        C6IC c6icA01 = this.A00.A01();
        if (c6icA01 != null) {
            C138386dx c138386dx = new C138386dx();
            c138386dx.A00 = c40798JSx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c138386dx);
        }
    }

    @Override // p000X.InterfaceC44537KyJ
    public void CPf() {
        C41723JmT c41723JmT = this.A00;
        C6IC c6icA01 = c41723JmT.A01();
        if (c6icA01 != null) {
            C138386dx c138386dx = new C138386dx();
            c138386dx.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c138386dx);
        }
        C6IC c6icA012 = c41723JmT.A01();
        if (c6icA012 != null) {
            C138396dy c138396dy = new C138396dy();
            c138396dy.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA012.A0A(c138396dy);
        }
    }

    @Override // p000X.InterfaceC44537KyJ
    public void CPh() {
    }
}
