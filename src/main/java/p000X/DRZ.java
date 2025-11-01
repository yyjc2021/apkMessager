package p000X;

/* loaded from: classes6.dex */
public final class DRZ implements InterfaceC30128E9o {
    public final /* synthetic */ C25709C6g A00;
    public final /* synthetic */ boolean A01;

    public DRZ(C25709C6g c25709C6g, boolean z) {
        this.A00 = c25709C6g;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC30128E9o
    public void C4R() {
        C25709C6g c25709C6g = this.A00;
        C93834aM c93834aM = c25709C6g.A02;
        if (c93834aM == null) {
            C24750yX.A0O("snackbar");
            throw C0RU.createAndThrow();
        }
        c93834aM.A04(c25709C6g.requireView(), AbstractC22354AkF.A0k(c25709C6g), AbstractC22354AkF.A0x(c25709C6g, 2132023215));
        C25709C6g.A01(CNS.FAIL, c25709C6g, this.A01);
    }

    @Override // p000X.InterfaceC30128E9o
    public void onSuccess() {
        C25709C6g c25709C6g = this.A00;
        c25709C6g.A1d();
        C25709C6g.A01(CNS.SUCCESS, c25709C6g, this.A01);
    }
}
