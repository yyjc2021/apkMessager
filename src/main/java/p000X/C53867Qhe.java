package p000X;

import android.graphics.Color;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qhe */
/* loaded from: classes10.dex */
public final class C53867Qhe {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;

    /* JADX WARN: Removed duplicated region for block: B:19:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C53867Qhe c53867Qhe, C53505QKq c53505QKq) {
        float fSqrt;
        float f = c53867Qhe.A02;
        if (f != 0.0d) {
            double d = c53867Qhe.A04;
            fSqrt = d != 0.0d ? f / ((float) Math.sqrt(d / 100.0d)) : 0.0f;
        }
        float fPow = (float) Math.pow(fSqrt / Math.pow(1.64d - Math.pow(0.29d, c53505QKq.A04), 0.73d), 1.1111111111111112d);
        double d2 = (c53867Qhe.A03 * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(d2 + 2.0d) + 3.8d)) * 0.25f;
        float fPow2 = c53505QKq.A00 * ((float) Math.pow(c53867Qhe.A04 / 100.0d, (1.0d / c53505QKq.A01) / c53505QKq.A08));
        float f2 = fCos * 3846.1538f * c53505QKq.A06 * c53505QKq.A07;
        float f3 = fPow2 / c53505QKq.A05;
        float fSin = (float) Math.sin(d2);
        float fCos2 = (float) Math.cos(d2);
        float f4 = (((0.305f + f3) * 23.0f) * fPow) / (((f2 * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f5 = fCos2 * f4;
        float f6 = f4 * fSin;
        float f7 = f3 * 460.0f;
        float f8 = ((f7 + (451.0f * f5)) + (288.0f * f6)) / 1403.0f;
        float f9 = ((f7 - (891.0f * f5)) - (261.0f * f6)) / 1403.0f;
        float f10 = ((f7 - (f5 * 220.0f)) - (f6 * 6300.0f)) / 1403.0f;
        double dAbs = Math.abs(f8);
        float fMax = (float) Math.max(0.0d, (dAbs * 27.13d) / (400.0d - dAbs));
        float fSignum = Math.signum(f8);
        float f11 = 100.0f / c53505QKq.A02;
        float fPow3 = fSignum * f11 * ((float) Math.pow(fMax, 2.380952380952381d));
        double dAbs2 = Math.abs(f9);
        float fSignum2 = Math.signum(f9) * f11 * ((float) Math.pow((float) Math.max(0.0d, (dAbs2 * 27.13d) / (400.0d - dAbs2)), 2.380952380952381d));
        double dAbs3 = Math.abs(f10);
        float fSignum3 = Math.signum(f10) * f11 * ((float) Math.pow((float) Math.max(0.0d, (dAbs3 * 27.13d) / (400.0d - dAbs3)), 2.380952380952381d));
        float[] fArr = c53505QKq.A09;
        float f12 = fPow3 / fArr[0];
        float f13 = fSignum2 / fArr[1];
        float f14 = fSignum3 / fArr[2];
        float[][] fArr2 = QVN.A01;
        float[] fArr3 = fArr2[0];
        float fA00 = AbstractC50865Og0.A00(fArr3, f14, AbstractC50865Og0.A00(fArr3, f13, fArr3[0] * f12, 1), 2);
        float[] fArr4 = fArr2[1];
        float fA002 = AbstractC50865Og0.A00(fArr4, f14, AbstractC50865Og0.A00(fArr4, f13, fArr4[0] * f12, 1), 2);
        float[] fArr5 = fArr2[2];
        return AbstractC43351vP.A02(fA00, fA002, (f12 * fArr5[0]) + (f13 * fArr5[1]) + (f14 * fArr5[2]));
    }

    public static C53867Qhe A01(float f, float f2, float f3) {
        float fLog = ((float) Math.log((f2 * C53505QKq.A0A.A03 * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        float fCos = fLog * ((float) Math.cos(d));
        float fSin = fLog * ((float) Math.sin(d));
        C53867Qhe c53867Qhe = new C53867Qhe();
        c53867Qhe.A03 = f3;
        c53867Qhe.A02 = f2;
        c53867Qhe.A04 = f;
        c53867Qhe.A05 = (1.7f * f) / ((0.007f * f) + 1.0f);
        c53867Qhe.A00 = fCos;
        c53867Qhe.A01 = fSin;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53867Qhe;
    }

    public static C53867Qhe A02(int i) {
        float[] fArr = new float[7];
        C53505QKq c53505QKq = C53505QKq.A0A;
        float fA00 = QVN.A00(Color.red(i));
        float fA002 = QVN.A00(Color.green(i));
        float fA003 = QVN.A00(Color.blue(i));
        float[][] fArr2 = QVN.A02;
        float[] fArr3 = fArr2[0];
        float[] fArr4 = fArr2[1];
        float[] fArr5 = fArr2[2];
        float f = (fA00 * fArr5[0]) + (fA002 * fArr5[1]) + (fA003 * fArr5[2]);
        float[] fArr6 = {AbstractC50865Og0.A00(fArr3, fA003, AbstractC50865Og0.A00(fArr3, fA002, fArr3[0] * fA00, 1), 2), AbstractC50865Og0.A00(fArr4, fA003, AbstractC50865Og0.A00(fArr4, fA002, fArr4[0] * fA00, 1), 2), f};
        float[][] fArr7 = QVN.A03;
        float f2 = fArr6[0];
        float[] fArr8 = fArr7[0];
        float f3 = fArr8[0] * f2;
        float f4 = fArr6[1];
        float fA004 = AbstractC50865Og0.A00(fArr8, f, AbstractC50865Og0.A00(fArr8, f4, f3, 1), 2);
        float[] fArr9 = fArr7[1];
        float fA005 = AbstractC50865Og0.A00(fArr9, f, AbstractC50865Og0.A00(fArr9, f4, fArr9[0] * f2, 1), 2);
        float[] fArr10 = fArr7[2];
        float f5 = (f2 * fArr10[0]) + (f4 * fArr10[1]) + (f * fArr10[2]);
        float[] fArr11 = c53505QKq.A09;
        float f6 = fArr11[0] * fA004;
        float f7 = fArr11[1] * fA005;
        float f8 = fArr11[2] * f5;
        float f9 = c53505QKq.A02;
        float fPow = (float) Math.pow((Math.abs(f6) * f9) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((Math.abs(f7) * f9) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((f9 * Math.abs(f8)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f6) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f7) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f8) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f10 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d)) / 11.0f;
        float f11 = ((float) ((fSignum + fSignum2) - (d * 2.0d))) / 9.0f;
        float f12 = fSignum2 * 20.0f;
        float f13 = (((fSignum * 20.0f) + f12) + (21.0f * fSignum3)) / 20.0f;
        float f14 = (((fSignum * 40.0f) + f12) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f11, f10)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f15 = (3.1415927f * fAtan2) / 180.0f;
        float f16 = f14 * c53505QKq.A05;
        float f17 = c53505QKq.A00;
        float f18 = c53505QKq.A01;
        float fPow4 = ((float) Math.pow(f16 / f17, f18 * c53505QKq.A08)) * 100.0f;
        float fSqrt = (4.0f / f18) * ((float) Math.sqrt(fPow4 / 100.0f)) * (f17 + 4.0f);
        float f19 = c53505QKq.A03;
        float f20 = fSqrt * f19;
        float fSqrt2 = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, c53505QKq.A04), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(AbstractC50866Og1.A01(((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c53505QKq.A06) * c53505QKq.A07) * ((float) Math.sqrt((f10 * f10) + (f11 * f11)))) / (f13 + 0.305f), 0.9d));
        float fSqrt3 = ((float) Math.sqrt((r8 * f18) / r13)) * 50.0f;
        float fLog = ((float) Math.log((0.0228f * r14) + 1.0f)) * 43.85965f;
        double d2 = f15;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr6[0] = fAtan2;
        fArr6[1] = fSqrt2;
        fArr[0] = fPow4;
        fArr[1] = f20;
        fArr[2] = f19 * fSqrt2;
        fArr[3] = fSqrt3;
        AbstractC50866Og1.A1W(fArr, (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f), fCos, fSin);
        float f21 = fArr6[0];
        float f22 = fArr6[1];
        float f23 = fArr[0];
        float f24 = fArr[4];
        float f25 = fArr[5];
        C53867Qhe c53867Qhe = new C53867Qhe();
        c53867Qhe.A03 = f21;
        c53867Qhe.A02 = f22;
        c53867Qhe.A04 = f23;
        c53867Qhe.A05 = f24;
        c53867Qhe.A00 = f25;
        c53867Qhe.A01 = fSin;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53867Qhe;
    }
}
