package p000X;

/* renamed from: X.Tac, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58665Tac implements InterfaceC60086U7g {

    /* renamed from: $t */
    public final int f3350$t;
    public final Object A00;

    public C58665Tac(Object obj, int i) {
        this.f3350$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC60086U7g
    public final double BUb(double d) {
        switch (this.f3350$t) {
            case 0:
                return AbstractC066207a.A00(((S6Z) this.A00).A05.BUb(d), r1.A01, r1.A00);
            case 1:
                return ((S6Z) this.A00).A03.BUb(AbstractC066207a.A00(d, r1.A01, r1.A00));
            case 2:
                return TUP.A00((TGo) this.A00, d);
            case 3:
                return TUP.A02((TGo) this.A00, d);
            case 4:
                TGo tGo = (TGo) this.A00;
                return d >= tGo.A03 ? Math.pow((tGo.A00 * d) + tGo.A01, tGo.A06) : d * tGo.A02;
            case 5:
                return TUP.A01((TGo) this.A00, d);
            case 6:
                return TUP.A03((TGo) this.A00, d);
            default:
                TGo tGo2 = (TGo) this.A00;
                double d2 = tGo2.A00;
                double d3 = tGo2.A01;
                double d4 = tGo2.A02;
                return d >= tGo2.A03 * d4 ? (Math.pow(d, 1.0d / tGo2.A06) - d3) / d2 : d / d4;
        }
    }
}
