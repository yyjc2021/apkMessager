package p000X;

/* renamed from: X.Tab, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58664Tab implements InterfaceC60086U7g {

    /* renamed from: $t */
    public final int f3349$t;
    public final double A00;

    public C58664Tab(int i, double d) {
        this.f3349$t = i;
        this.A00 = d;
    }

    @Override // p000X.InterfaceC60086U7g
    public final double BUb(double d) {
        if (this.f3349$t != 0) {
            double d2 = this.A00;
            if (d < 0.0d) {
                d = 0.0d;
            }
            return Math.pow(d, d2);
        }
        double d3 = this.A00;
        if (d < 0.0d) {
            d = 0.0d;
        }
        return Math.pow(d, 1.0d / d3);
    }
}
