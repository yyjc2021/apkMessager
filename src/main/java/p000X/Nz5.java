package p000X;

/* loaded from: classes9.dex */
public final class Nz5 implements InterfaceC50540OXo {
    public final /* synthetic */ M0I A00;
    public final /* synthetic */ LJU A01;

    public Nz5(M0I m0i, LJU lju) {
        this.A00 = m0i;
        this.A01 = lju;
    }

    @Override // p000X.InterfaceC50540OXo
    public void C7H(boolean z) {
        this.A00.A0A = z;
    }

    @Override // p000X.InterfaceC50540OXo
    public void CKI() {
        M0I m0i = this.A00;
        m0i.A08(true);
        m0i.A0E.get();
        C18P.A0v();
        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72341723304435244L)) {
            boolean zEquals = AbstractC93754aD.A0q(C273418w.A0B(((C48645NEf) m0i.A00.get()).A00), C48645NEf.A01).equals(EnumC46568MFv.A03.toString());
            m0i.A07 = zEquals;
            LJU lju = this.A01;
            lju.A0F = AbstractC22353AkE.A0q(zEquals);
            if (lju.A0G != null) {
                OZ1 oz1 = lju.A0B;
                if (oz1 != null) {
                    oz1.reset();
                    lju.A0B.BNo().setVisibility(8);
                    lju.A0B = null;
                }
                lju.A02();
                OZ1 oz12 = lju.A0B;
                if (oz12 != null) {
                    oz12.BNo().setVisibility(0);
                }
            }
        }
    }

    @Override // p000X.InterfaceC50540OXo
    public void CVR() {
        M0I m0i = this.A00;
        m0i.A05 = true;
        m0i.A07();
    }
}
