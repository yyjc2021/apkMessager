package p000X;

/* renamed from: X.FDx */
/* loaded from: classes7.dex */
public final class C32383FDx extends AbstractC49534NqB {
    public FE1 A00;

    public static C32383FDx create(C46135Lrp c46135Lrp, FE1 fe1) {
        C32383FDx c32383FDx = new C32383FDx();
        c32383FDx.A00 = fe1;
        return c32383FDx;
    }

    @Override // p000X.AbstractC49534NqB
    public C1GB A00(C46135Lrp c46135Lrp) {
        return new C26T(null);
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ C1GB A01(C46135Lrp c46135Lrp, Object obj) {
        InterfaceC163127jw interfaceC163127jw = ((C32070EyU) this.A01).A00;
        return interfaceC163127jw != null ? interfaceC163127jw.Cpn(c46135Lrp, obj) : new C26T(null);
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ AbstractC64162vT A03() {
        return new C32070EyU();
    }

    @Override // p000X.AbstractC49534NqB
    public /* bridge */ /* synthetic */ AbstractC49534NqB A04() {
        AbstractC49534NqB abstractC49534NqBA04 = super.A04();
        abstractC49534NqBA04.A01 = new C32070EyU();
        return abstractC49534NqBA04;
    }

    @Override // p000X.AbstractC49534NqB
    public void A0A(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32070EyU) abstractC64162vT2).A00 = ((C32070EyU) abstractC64162vT).A00;
    }
}
