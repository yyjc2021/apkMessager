package p000X;

import android.graphics.Matrix;

/* renamed from: X.AsH */
/* loaded from: classes6.dex */
public final class C22823AsH extends C1H4 {
    public final C1GB A00;
    public final C29X A01;

    public C22823AsH(C1GB c1gb, C29X c29x) {
        this.A00 = c1gb;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 66204);
        Matrix matrix = C111655Li.A03;
        HVG hvg = new HVG(AbstractC22352AkD.A06(AbstractC22354AkF.A0j(c271918dA0Q).Ab7()));
        hvg.D3p(AbstractC165637oT.A05(c479229a, 18.0d));
        hvg.A04(C0RG.A01);
        C29Y c29y = C29X.A02;
        return AbstractC165607oQ.A0Y(this.A00, c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC22362AkN.A0Q(AbstractC22362AkN.A0P(AbstractC165637oT.A0V(C0RG.A00, hvg, 2), AbstractC22354AkF.A00(), 0), AbstractC22352AkD.A00(EnumC45451zD.A07), 0).A00(this.A01));
    }
}
