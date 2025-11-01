package p000X;

/* renamed from: X.JWe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40876JWe {
    public static C40876JWe A03;
    public int A00;
    public long A01;
    public long A02;

    public void A00(long j, double d, double d2) {
        double d3 = (0.01720197f * ((j - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = Math.sin(d3);
        double dSin2 = d3 + (dSin * 0.03341960161924362d) + (Math.sin(2.0f * r7) * 3.4906598739326E-4d) + (Math.sin(3.0f * r7) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = Math.round((r6 - 9.0E-4f) - r0) + 9.0E-4f + ((-d2) / 360.0d) + (dSin * 0.0053d) + (Math.sin(2.0d * dSin2) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin2) * Math.sin(0.4092797040939331d));
        double d4 = 0.01745329238474369d * d;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(d4) * Math.sin(dAsin))) / (Math.cos(d4) * Math.cos(dAsin));
        if (dSin3 >= 1.0d) {
            this.A00 = 1;
        } else {
            if (dSin3 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
                long jRound = Math.round((dAcos + dRound) * 8.64E7d) + 946728000000L;
                this.A02 = jRound;
                long jRound2 = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
                this.A01 = jRound2;
                if (jRound2 >= j || jRound <= j) {
                    this.A00 = 1;
                    return;
                } else {
                    this.A00 = 0;
                    return;
                }
            }
            this.A00 = 0;
        }
        this.A02 = -1L;
        this.A01 = -1L;
    }
}
