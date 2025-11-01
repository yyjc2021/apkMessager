package p000X;

/* renamed from: X.BoF */
/* loaded from: classes6.dex */
public final class C24962BoF extends C1H4 {
    public final int A00;
    public final int A01;
    public final AbstractC874845h A02;
    public final boolean A03;

    public C24962BoF(AbstractC874845h abstractC874845h, int i, int i2, boolean z) {
        this.A00 = i;
        this.A02 = abstractC874845h;
        this.A01 = i2;
        this.A03 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29675DwU.A00(this, 40), AnonymousClass001.A1Z(this.A01));
        C24750yX.A0C(objA00);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2Sd c2SdA05 = C2SV.A05(c479229a.A06);
        c2SdA05.A2Y((C59H) objA00);
        c2SdA05.A2W(this.A02);
        c2SdA05.A2a(true);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A03 = 2;
        c2SdA05.A19(this.A00);
        c2sv.A0e = this.A03;
        c2SdA05.A0T();
        return AbstractC22352AkD.A0V(c2SdA05.A2N(), null, c03rArrA1R);
    }
}
