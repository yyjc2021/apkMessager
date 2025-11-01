package p000X;

/* renamed from: X.41f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C865741f {
    public final double A00;
    public final double A01;

    public C865741f(double d, double d2) {
        double dPow;
        double dPow2;
        double d3;
        double d4 = 20.0d - 0.0d;
        double d5 = 0.0d + ((((d2 / 1.7d) - 0.0d) / d4) * (0.8d - 0.0d));
        double d6 = 0.5d + ((((d / 1.7d) - 0.0d) / d4) * (200.0d - 0.5d));
        this.A01 = d6;
        if (d6 > 18.0d) {
            if (d6 > 18.0d && d6 <= 44.0d) {
                dPow = ((Math.pow(d6, 3.0d) * 4.4E-5d) - (Math.pow(d6, 2.0d) * 0.006d)) + (d6 * 0.36d) + 2.0d;
            } else if (d6 > 44.0d) {
                dPow2 = ((Math.pow(d6, 3.0d) * 4.5E-7d) - (Math.pow(d6, 2.0d) * 3.32E-4d)) + (d6 * 0.1078d);
                d3 = 5.84d;
            } else {
                dPow = 0.0d;
            }
            double d7 = (2.0d * d5) - (d5 * d5);
            this.A00 = (0.01d * d7) + ((1.0d - d7) * dPow);
        }
        dPow2 = ((Math.pow(d6, 3.0d) * 7.0E-4d) - (Math.pow(d6, 2.0d) * 0.031d)) + (d6 * 0.64d);
        d3 = 1.28d;
        dPow = dPow2 + d3;
        double d72 = (2.0d * d5) - (d5 * d5);
        this.A00 = (0.01d * d72) + ((1.0d - d72) * dPow);
    }
}
