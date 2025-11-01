package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QKq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53505QKq {
    public static final C53505QKq A0A;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float[] A09;

    static {
        float f;
        float f2;
        float f3;
        float[] fArr = QVN.A00;
        float fPow = ((float) Math.pow((50.0d + 16.0d) / 116.0d, 3.0d)) * 100.0f;
        float f4 = (float) ((fPow * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = QVN.A03;
        float f5 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f6 = fArr3[0] * f5;
        float f7 = fArr[1];
        float fA00 = AbstractC50865Og0.A00(fArr3, f7, f6, 1);
        float f8 = fArr[2];
        float fA002 = AbstractC50865Og0.A00(fArr3, f8, fA00, 2);
        float[] fArr4 = fArr2[1];
        float fA003 = AbstractC50865Og0.A00(fArr4, f8, AbstractC50865Og0.A00(fArr4, f7, fArr4[0] * f5, 1), 2);
        float[] fArr5 = fArr2[2];
        float f9 = (f5 * fArr5[0]) + (f7 * fArr5[1]) + (f8 * fArr5[2]);
        float f10 = (2.0f / 10.0f) + 0.8f;
        if (f10 >= 0.9d) {
            f = (f10 - 0.9f) * 10.0f;
            f2 = 0.59f;
            f3 = 0.69f;
        } else {
            f = (f10 - 0.8f) * 10.0f;
            f2 = 0.525f;
            f3 = 0.59f;
        }
        float f11 = f2 + ((f3 - f2) * f);
        float fExp = (1.0f - (((float) Math.exp(((-f4) - 42.0f) / 92.0f)) * 0.2777778f)) * f10;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / fA002) * fExp) + 1.0f) - fExp, (((100.0f / fA003) * fExp) + 1.0f) - fExp, (((100.0f / f9) * fExp) + 1.0f) - fExp};
        float f12 = 1.0f / ((5.0f * f4) + 1.0f);
        float f13 = f12 * f12 * f12 * f12;
        float f14 = 1.0f - f13;
        float fCbrt = (f13 * f4) + (0.1f * f14 * f14 * ((float) Math.cbrt(f4 * 5.0d)));
        float f15 = fPow / fArr[1];
        double d2 = f15;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow2 = 0.725f / ((float) Math.pow(d2, 0.2d));
        float fPow3 = (float) Math.pow(((fArr6[2] * fCbrt) * f9) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * fCbrt) * fA002) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * fCbrt) * fA003) / 100.0d, 0.42d), fPow3};
        float f16 = fArr7[0];
        float f17 = (f16 * 400.0f) / (f16 + 27.13f);
        float f18 = fArr7[1];
        float f19 = ((f17 * 2.0f) + ((f18 * 400.0f) / (f18 + 27.13f)) + (((400.0f * fPow3) / (fPow3 + 27.13f)) * 0.05f)) * fPow2;
        float fPow4 = (float) Math.pow(fCbrt, 0.25d);
        C53505QKq c53505QKq = new C53505QKq();
        c53505QKq.A04 = f15;
        c53505QKq.A00 = f19;
        c53505QKq.A05 = fPow2;
        c53505QKq.A07 = fPow2;
        c53505QKq.A01 = f11;
        c53505QKq.A06 = f10;
        c53505QKq.A09 = fArr6;
        c53505QKq.A02 = fCbrt;
        c53505QKq.A03 = fPow4;
        c53505QKq.A08 = fSqrt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0A = c53505QKq;
    }
}
