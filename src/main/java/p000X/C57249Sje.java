package p000X;

/* renamed from: X.Sje */
/* loaded from: classes11.dex */
public final class C57249Sje {
    public double A00;
    public float A01;
    public float A02;

    public final long A00(float f, float f2, long j) {
        double d;
        double d2;
        double d3;
        double d4;
        float f3 = this.A02;
        float f4 = f - f3;
        double d5 = j / 1000.0d;
        float f5 = this.A01;
        double d6 = f5;
        double d7 = d6 * d6;
        double d8 = this.A00;
        double d9 = (-f5) * d8;
        if (f5 > 1.0f) {
            double dSqrt = d8 * Math.sqrt(d7 - 1.0d);
            double d10 = d9 + dSqrt;
            double d11 = d9 - dSqrt;
            double d12 = f4;
            double d13 = ((d12 * d11) - f2) / (d11 - d10);
            double d14 = d12 - d13;
            double dExp = Math.exp(d11 * d5);
            double dExp2 = Math.exp(d10 * d5);
            d = (dExp * d14) + (dExp2 * d13);
            d3 = d14 * d11 * dExp;
            d4 = d13 * d10 * dExp2;
        } else {
            if (f5 != 1.0f) {
                double dSqrt2 = d8 * Math.sqrt(1.0d - d7);
                double d15 = f4;
                double d16 = (1.0d / dSqrt2) * (((-d9) * d15) + f2);
                double d17 = dSqrt2 * d5;
                double dExp3 = Math.exp(d9 * d5);
                double dCos = Math.cos(d17);
                double dSin = Math.sin(d17);
                d = ((d15 * dCos) + (dSin * d16)) * dExp3;
                d2 = (d * d9) + (dExp3 * (((-dSqrt2) * d15 * dSin) + (dSqrt2 * d16 * dCos)));
                return AbstractC56225RyY.A0O((float) (d + f3), (float) d2);
            }
            double d18 = f4;
            double d19 = f2 + (d18 * d8);
            double d20 = -d8;
            double dExp4 = Math.exp(d20 * d5);
            d = (d18 + (d19 * d5)) * dExp4;
            d3 = d * d20;
            d4 = d19 * dExp4;
        }
        d2 = d3 + d4;
        return AbstractC56225RyY.A0O((float) (d + f3), (float) d2);
    }
}
