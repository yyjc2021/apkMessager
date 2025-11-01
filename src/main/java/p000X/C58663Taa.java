package p000X;

/* renamed from: X.Taa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58663Taa implements InterfaceC60086U7g {

    /* renamed from: $t */
    public final int f3348$t;

    public C58663Taa(int i) {
        this.f3348$t = i;
    }

    @Override // p000X.InterfaceC60086U7g
    public final double BUb(double d) {
        double dPow;
        switch (this.f3348$t) {
            case 0:
                S6Z s6z = TUP.A0A;
                double d2 = d < 0.0d ? -d : d;
                if (d2 < 0.04045d * 0.07739938080495357d) {
                    dPow = d2 / 0.07739938080495357d;
                    break;
                } else {
                    dPow = (Math.pow(d2, 1.0d / 2.4d) - 0.05213270142180095d) / 0.9478672985781991d;
                    break;
                }
            case 1:
                S6Z s6z2 = TUP.A0A;
                double d3 = d < 0.0d ? -d : d;
                if (d3 < 0.04045d) {
                    dPow = d3 * 0.07739938080495357d;
                    break;
                } else {
                    dPow = Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d);
                    break;
                }
            case 2:
                return TUP.A01(TUP.A03, d);
            case 3:
                return TUP.A00(TUP.A03, d);
            case 4:
                return TUP.A03(TUP.A04, d);
            case 5:
                return TUP.A02(TUP.A04, d);
            case 6:
                return d;
            default:
                return 0.0d;
        }
        return Math.copySign(dPow, d);
    }
}
