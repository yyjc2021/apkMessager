package p000X;

import android.opengl.Matrix;
import java.util.Arrays;

/* renamed from: X.Qnj */
/* loaded from: classes10.dex */
public abstract class AbstractC54072Qnj {
    public String A00;
    public boolean A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public boolean A07;
    public boolean A08;
    public final C53554QNu A09;
    public final float[] A0A;
    public final float[] A0B;

    public AbstractC54072Qnj() {
        float[] fArr = new float[16];
        this.A0B = fArr;
        float[] fArr2 = new float[16];
        this.A0A = fArr2;
        C53554QNu c53554QNu = new C53554QNu();
        this.A09 = c53554QNu;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        System.arraycopy(fArr, 0, c53554QNu.A03, 0, 16);
        System.arraycopy(fArr2, 0, c53554QNu.A02, 0, 16);
    }

    public static void A01(C53554QNu c53554QNu, float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6) {
        float f4;
        float f5;
        c53554QNu.A01 = i5;
        c53554QNu.A00 = i6;
        float f6 = i5;
        float f7 = (f * i3) / f6;
        float f8 = i6;
        float f9 = (f2 * i4) / f8;
        float f10 = (((i * 2) + i3) - i5) / f6;
        float f11 = (((i2 * 2) + i4) - i6) / f8;
        float[] fArr = c53554QNu.A02;
        Matrix.setIdentityM(fArr, 0);
        if (f3 != 0.0f) {
            if (i5 < i6) {
                f5 = f8 / f6;
                f4 = 1.0f;
            } else {
                f4 = f6 / f8;
                f5 = 1.0f;
            }
            Matrix.scaleM(fArr, 0, f5, f4, 1.0f);
            Matrix.rotateM(fArr, 0, f3, 0.0f, 0.0f, 1.0f);
            A04(fArr, i5, i6);
        }
        Matrix.translateM(fArr, 0, f10, f11, 0.0f);
        Matrix.scaleM(fArr, 0, f7, f9, 1.0f);
    }

    public static void A02(C53554QNu c53554QNu, float[] fArr) {
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        System.arraycopy(fArr, 0, c53554QNu.A03, 0, 16);
    }

    public static void A03(float[] fArr, int i) {
        if (i != 0) {
            Matrix.rotateM(fArr, 0, i, 0.0f, 0.0f, -1.0f);
        }
    }

    public static void A04(float[] fArr, int i, int i2) {
        float f;
        float f2;
        if (i < i2) {
            f2 = i / i2;
            f = 1.0f;
        } else {
            f = i2 / i;
            f2 = 1.0f;
        }
        Matrix.scaleM(fArr, 0, f2, f, 1.0f);
    }

    public static void A05(float[] fArr, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5 = i;
        float f6 = i2;
        float f7 = f5 / f6;
        float f8 = i3;
        float f9 = i4;
        float f10 = f8 / f9;
        if (i < i2) {
            f2 = f7;
            f = 1.0f;
        } else {
            f = f6 / f5;
            f2 = 1.0f;
        }
        if (i3 < i4) {
            f4 = f10;
            f3 = 1.0f;
        } else {
            f3 = f9 / f8;
            f4 = 1.0f;
        }
        float f11 = f7 < f10 ? f2 / f4 : f / f3;
        Matrix.scaleM(fArr, 0, f11, f11, 1.0f);
    }

    public static void A06(float[] fArr, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        if (i < i2) {
            f2 = i / i2;
            f = 1.0f;
        } else {
            f = i2 / i;
            f2 = 1.0f;
        }
        if (i3 < i4) {
            f4 = i3 / i4;
            f3 = 1.0f;
        } else {
            f3 = i4 / i3;
            f4 = 1.0f;
        }
        Matrix.scaleM(fArr, 0, f2 / f4, f / f3, 1.0f);
    }

    public static void A07(float[] fArr, boolean z, boolean z2) {
        if (z || z2) {
            Matrix.scaleM(fArr, 0, z ? -1.0f : 1.0f, z2 ? -1.0f : 1.0f, 1.0f);
        }
    }

    public static void A08(float[] fArr, float[] fArr2) {
        System.arraycopy(fArr2, 0, fArr, 0, 16);
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
    }

    public C53554QNu A09() {
        float f;
        int iA03;
        int iA0A;
        float f2;
        float f3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        C53554QNu c53554QNu;
        float f4;
        float f5;
        if (this.A01) {
            this.A01 = false;
            C53554QNu c53554QNu2 = this.A09;
            float[] fArr = this.A0B;
            int i7 = this.A06;
            int i8 = this.A05;
            int i9 = this.A03;
            int i10 = this.A02;
            int i11 = this.A04;
            boolean z = this.A07;
            boolean z2 = this.A08;
            if (this instanceof C51793P2y) {
                C51793P2y c51793P2y = (C51793P2y) this;
                int iA0A2 = i7;
                int iA032 = i8;
                if (i11 % 180 != 0) {
                    iA0A2 = i8;
                    iA032 = i7;
                }
                float[] fArr2 = c51793P2y.A00;
                A08(fArr2, fArr);
                if (i7 < i8) {
                    f5 = i8 / i7;
                    f4 = 1.0f;
                } else {
                    f4 = i7 / i8;
                    f5 = 1.0f;
                }
                Matrix.scaleM(fArr2, 0, f5, f4, 1.0f);
                A03(fArr2, i11);
                A05(fArr2, iA0A2, iA032, i9, i10);
                A07(fArr2, z, z2);
                A02(c53554QNu2, fArr2);
                float f6 = iA0A2;
                float f7 = iA032;
                float f8 = i9 / i10;
                if (f8 < f6 / f7) {
                    iA0A2 = AbstractC36435HSq.A0A(f7, f8);
                } else {
                    iA032 = AbstractC50863Ofy.A03(f6, f8);
                }
                c53554QNu2.A01 = iA0A2;
                c53554QNu2.A00 = iA032;
            } else {
                if (this instanceof C51788P2t) {
                    C51788P2t c51788P2t = (C51788P2t) this;
                    int i12 = i7;
                    if (i11 % 180 != 0) {
                        i12 = i8;
                        i8 = i7;
                    }
                    float[] fArr3 = c51788P2t.A00;
                    A08(fArr3, fArr);
                    A03(fArr3, i11);
                    A05(fArr3, i12, i8, i9, i10);
                    A07(fArr3, z, z2);
                    A04(fArr3, i9, i10);
                    A02(c53554QNu2, fArr3);
                } else if (this instanceof C51791P2w) {
                    C51791P2w c51791P2w = (C51791P2w) this;
                    int i13 = i7;
                    if (i11 % 180 != 0) {
                        i13 = i8;
                        i8 = i7;
                    }
                    float[] fArr4 = c51791P2w.A07;
                    A08(fArr4, fArr);
                    A03(fArr4, i11);
                    A05(fArr4, i13, i8, i9, i10);
                    float f9 = c51791P2w.A05;
                    float f10 = c51791P2w.A06;
                    float f11 = c51791P2w.A04;
                    float f12 = c51791P2w.A03;
                    float f13 = i13;
                    float f14 = i8;
                    float fMax = Math.max(f13, f14);
                    float f15 = (f10 + ((f12 - f14) / 2.0f)) / fMax;
                    float fMax2 = Math.max(f11, f12) / fMax;
                    Matrix.translateM(fArr4, 0, (f9 + ((f11 - f13) / 2.0f)) / fMax, -f15, 0.0f);
                    Matrix.scaleM(fArr4, 0, fMax2, fMax2, 1.0f);
                    A07(fArr4, z, z2);
                    A02(c53554QNu2, fArr4);
                    int i14 = c51791P2w.A04;
                    int i15 = c51791P2w.A03;
                    float f16 = c51791P2w.A01;
                    float f17 = c51791P2w.A02;
                    f = c51791P2w.A00;
                    i = 0;
                    i2 = 0;
                    iA0A = i14;
                    iA03 = i15;
                    i5 = i14;
                    i6 = i15;
                    c53554QNu = c53554QNu2;
                    f2 = f16;
                    f3 = f17;
                    A01(c53554QNu, f2, f3, f, i, i2, iA0A, iA03, i5, i6);
                } else if (this instanceof C51790P2v) {
                    C51790P2v c51790P2v = (C51790P2v) this;
                    int i16 = i7;
                    if (i11 % 180 != 0) {
                        i16 = i8;
                        i8 = i7;
                    }
                    float[] fArr5 = c51790P2v.A04;
                    A08(fArr5, fArr);
                    A03(fArr5, i11);
                    A05(fArr5, i16, i8, c51790P2v.A01, c51790P2v.A00);
                    A07(fArr5, z, z2);
                    A04(fArr5, c51790P2v.A01, c51790P2v.A00);
                    A02(c53554QNu2, fArr5);
                    int i17 = c51790P2v.A02;
                    int i18 = i10 - c51790P2v.A03;
                    int i19 = c51790P2v.A00;
                    A01(c53554QNu2, 1.0f, 1.0f, 0.0f, i17, i18 - i19, c51790P2v.A01, i19, i9, i10);
                } else if (this instanceof C51792P2x) {
                    C51792P2x c51792P2x = (C51792P2x) this;
                    int i20 = i7;
                    if (i11 % 180 != 0) {
                        i20 = i8;
                        i8 = i7;
                    }
                    float f18 = i20 / i8;
                    float f19 = i9;
                    float f20 = i10;
                    float f21 = f19 / f20;
                    float f22 = f21 > f18 ? f21 / f18 : 1.0f;
                    float[] fArr6 = c51792P2x.A05;
                    A08(fArr6, fArr);
                    A03(fArr6, i11);
                    A06(fArr6, i20, i8, i9, i10);
                    A07(fArr6, z, z2);
                    A04(fArr6, i9, i10);
                    A02(c53554QNu2, fArr6);
                    if (f18 < f21) {
                        i4 = (int) (f20 * f18);
                        i3 = i10;
                    } else {
                        i3 = (int) (f19 / f18);
                        i4 = i9;
                    }
                    int i21 = ((int) (c51792P2x.A02 * f19)) + ((i9 - i4) / 2);
                    int i22 = ((i10 - i3) / 2) - ((int) (c51792P2x.A03 * f20));
                    float f23 = f22 * c51792P2x.A01;
                    A01(c53554QNu2, f23 * (c51792P2x.A04 ? -1 : 1), f23, c51792P2x.A00, i21, i22, i4, i3, i9, i10);
                } else {
                    C51789P2u c51789P2u = (C51789P2u) this;
                    boolean z3 = false;
                    int i23 = i7;
                    if (i11 % 180 != 0) {
                        i23 = i8;
                        i8 = i7;
                    }
                    if (c51789P2u.A00) {
                        z3 = AbstractC165607oQ.A01((((float) i23) / ((float) i8)) / (((float) i9) / ((float) i10)), 1.0f) < 0.015f;
                    }
                    float[] fArr7 = c51789P2u.A01;
                    A08(fArr7, fArr);
                    A03(fArr7, i11);
                    if (z3) {
                        A05(fArr7, i23, i8, i9, i10);
                    } else {
                        A06(fArr7, i23, i8, i9, i10);
                    }
                    A07(fArr7, z, z2);
                    A04(fArr7, i9, i10);
                    A02(c53554QNu2, fArr7);
                    if (!z3) {
                        f = 0.0f;
                        float f24 = i23 / i8;
                        float f25 = i9;
                        float f26 = i10;
                        if (f24 < f25 / f26) {
                            iA0A = AbstractC36435HSq.A0A(f26, f24);
                            iA03 = i10;
                        } else {
                            iA03 = AbstractC50863Ofy.A03(f25, f24);
                            iA0A = i9;
                        }
                        f2 = 1.0f;
                        f3 = 1.0f;
                        i = (i9 - iA0A) / 2;
                        i2 = (i10 - iA03) / 2;
                    }
                    i5 = i9;
                    i6 = i10;
                    c53554QNu = c53554QNu2;
                    A01(c53554QNu, f2, f3, f, i, i2, iA0A, iA03, i5, i6);
                }
                f = 0.0f;
                f2 = 1.0f;
                f3 = 1.0f;
                i = 0;
                i2 = 0;
                iA0A = i9;
                iA03 = i10;
                i5 = i9;
                i6 = i10;
                c53554QNu = c53554QNu2;
                A01(c53554QNu, f2, f3, f, i, i2, iA0A, iA03, i5, i6);
            }
        }
        return this.A09;
    }

    public void A0A(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        if (i == this.A06 && i2 == this.A05 && i3 == this.A03 && i4 == this.A02 && i5 == this.A04 && z == this.A07 && z2 == this.A08) {
            return;
        }
        this.A06 = i;
        this.A05 = i2;
        this.A03 = i3;
        this.A02 = i4;
        this.A04 = i5;
        this.A07 = z;
        this.A08 = z2;
        this.A01 = true;
    }

    public void A0B(float[] fArr) {
        float[] fArr2 = this.A0B;
        if (Arrays.equals(fArr2, fArr)) {
            return;
        }
        System.arraycopy(fArr, 0, fArr2, 0, 16);
        this.A01 = true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BaseScaleType{");
        String string = this.A00;
        if (string == null) {
            string = Arrays.toString(Arrays.copyOfRange(Thread.currentThread().getStackTrace(), 4, 15));
        }
        sbA0k.append(string);
        sbA0k.append(", mBaseMatrix=");
        sbA0k.append(Arrays.toString(this.A0B));
        sbA0k.append(", mBaseContentMatrix=");
        sbA0k.append(Arrays.toString(this.A0A));
        sbA0k.append(", mViewport=");
        sbA0k.append(this.A09);
        sbA0k.append(", mSrcWidth=");
        sbA0k.append(this.A06);
        sbA0k.append(", mSrcHeight=");
        sbA0k.append(this.A05);
        sbA0k.append(", mDstWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", mDstHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", mOrientation=");
        sbA0k.append(this.A04);
        sbA0k.append(", mFlipX=");
        sbA0k.append(this.A07);
        sbA0k.append(", mFlipY=");
        sbA0k.append(this.A08);
        return AnonymousClass001.A0f(sbA0k);
    }
}
