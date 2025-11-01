package p000X;

/* renamed from: X.2qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61412qT implements C45R {
    public double A00;
    public int A01;
    public final double A02;
    public final int A03;

    public C61412qT(double d) {
        this.A02 = d;
        this.A03 = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
        this.A00 = -1.0d;
    }

    @Override // p000X.C45R
    public void A6f(double d) {
        double dLog;
        double dLog2;
        double d2 = this.A02;
        double d3 = 1.0d - d2;
        int i = this.A01;
        if (i <= this.A03) {
            if (i > 0) {
                double d4 = i;
                double d5 = (d3 * d4) / (d4 + 1.0d);
                double d6 = 1.0d - d5;
                dLog = d5 * Math.log(this.A00);
                dLog2 = d6 * Math.log(d);
            }
            this.A00 = d;
            this.A01 = i + 1;
        }
        dLog = d3 * Math.log(this.A00);
        dLog2 = d2 * Math.log(d);
        d = Math.exp(dLog + dLog2);
        this.A00 = d;
        this.A01 = i + 1;
    }

    @Override // p000X.C45R
    public double Aal() {
        return this.A00;
    }

    @Override // p000X.C45R
    public void reset() {
        this.A00 = -1.0d;
        this.A01 = 0;
    }
}
