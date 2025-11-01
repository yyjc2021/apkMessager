package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S6Z extends TH7 {
    public static final InterfaceC60086U7g A0E = new C58663Taa(6);
    public final float A00;
    public final float A01;
    public final InterfaceC60086U7g A02;
    public final InterfaceC60086U7g A03;
    public final InterfaceC60086U7g A04;
    public final InterfaceC60086U7g A05;
    public final TGo A06;
    public final C58454TGv A07;
    public final boolean A08;
    public final float[] A09;
    public final float[] A0A;
    public final float[] A0B;
    public final Function1 A0C;
    public final Function1 A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0189, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public S6Z(InterfaceC60086U7g interfaceC60086U7g, InterfaceC60086U7g interfaceC60086U7g2, TGo tGo, C58454TGv c58454TGv, String str, float[] fArr, float[] fArr2, float f, float f2, int i) {
        boolean z;
        super(str, AbstractC58507TKb.A01, i);
        float[] fArr3 = fArr2;
        this.A07 = c58454TGv;
        this.A01 = f;
        this.A00 = f2;
        this.A06 = tGo;
        this.A05 = interfaceC60086U7g;
        this.A0D = U3P.A00(this, 11);
        this.A04 = new C58665Tac(this, 0);
        this.A03 = interfaceC60086U7g2;
        this.A0C = U3P.A00(this, 10);
        this.A02 = new C58665Tac(this, 1);
        int length = fArr.length;
        if (length != 6 && length != 9) {
            throw AnonymousClass001.A0L("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Invalid range: min=");
            sbA0k.append(f);
            sbA0k.append(", max=");
            sbA0k.append(f2);
            throw AnonymousClass001.A0M("; min must be strictly < max", sbA0k);
        }
        float[] fArr4 = new float[6];
        if (length == 9) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = f3 + f4 + fArr[2];
            fArr4[0] = f3 / f5;
            fArr4[1] = f4 / f5;
            float f6 = fArr[3];
            float f7 = fArr[4];
            float f8 = f6 + f7 + fArr[5];
            fArr4[2] = f6 / f8;
            fArr4[3] = f7 / f8;
            float f9 = fArr[6];
            float f10 = fArr[7];
            float f11 = f9 + f10 + fArr[8];
            fArr4[4] = f9 / f11;
            fArr4[5] = f10 / f11;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.A0A = fArr4;
        if (fArr2 == null) {
            float f12 = fArr4[0];
            float f13 = fArr4[1];
            float f14 = fArr4[2];
            float f15 = fArr4[3];
            float f16 = fArr4[4];
            float f17 = fArr4[5];
            float f18 = c58454TGv.A00;
            float f19 = c58454TGv.A01;
            float f20 = 1.0f - f12;
            float f21 = f20 / f13;
            float f22 = 1.0f - f14;
            float f23 = 1.0f - f16;
            float f24 = (1.0f - f18) / f19;
            float f25 = f12 / f13;
            float f26 = (f14 / f15) - f25;
            float f27 = (f18 / f19) - f25;
            float f28 = (f22 / f15) - f21;
            float f29 = (f16 / f17) - f25;
            float f30 = (((f24 - f21) * f26) - (f27 * f28)) / ((((f23 / f17) - f21) * f26) - (f29 * f28));
            float f31 = (f27 - (f29 * f30)) / f26;
            float f32 = (1.0f - f31) - f30;
            float f33 = f32 / f13;
            float f34 = f31 / f15;
            float f35 = f30 / f17;
            fArr3 = new float[]{f33 * f12, f32, f33 * (f20 - f13), f34 * f14, f31, f34 * (f22 - f15), f35 * f16, f30, f35 * (f23 - f17)};
        } else {
            int length2 = fArr3.length;
            if (length2 != 9) {
                throw AbstractC10760Rg.A03("Transform must have 9 entries! Has ", length2);
            }
        }
        this.A0B = fArr3;
        this.A09 = TU3.A02(fArr3);
        if (A00(fArr4) / A00(TUP.A05) > 0.9f) {
            float[] fArr5 = TUP.A06;
            float f36 = fArr4[0];
            float f37 = fArr5[0];
            float f38 = f36 - f37;
            float f39 = fArr4[1];
            float f40 = fArr5[1];
            float f41 = f39 - f40;
            float f42 = fArr5[2];
            float f43 = fArr5[3];
            if (AbstractC56224RyX.A02(f40 - fArr5[5], f38, f37 - fArr5[4], f41) >= 0.0f) {
                AbstractC56224RyX.A02(f37 - f42, f41, f40 - f43, f38);
            }
        }
        if (i == 0) {
            z = true;
            break;
        }
        float[] fArr6 = TUP.A06;
        int i2 = 0;
        while (true) {
            if (Float.compare(fArr4[i2], fArr6[i2]) != 0 && AbstractC165607oQ.A01(fArr4[i2], fArr6[i2]) > 0.001f) {
                break;
            }
            i2++;
            if (i2 >= 6) {
                if (TU3.A01(c58454TGv, T9O.A03) && f == 0.0f && f2 == 1.0f) {
                    S6Z s6z = TUP.A01;
                    double d = 0.0d;
                    while (Math.abs(interfaceC60086U7g.BUb(d) - s6z.A05.BUb(d)) <= 0.001d && Math.abs(interfaceC60086U7g2.BUb(d) - s6z.A03.BUb(d)) <= 0.001d) {
                        d += 0.00392156862745098d;
                        if (d <= 1.0d) {
                        }
                    }
                }
            }
        }
        z = true;
        break;
        this.A08 = z;
    }

    public static final float A00(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float fA01 = ((((AbstractC56224RyX.A01(f, f4, f2, f5) + (f3 * f6)) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return fA01 < 0.0f ? -fA01 : fA01;
    }

    @Override // p000X.TH7
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            S6Z s6z = (S6Z) obj;
            if (Float.compare(s6z.A01, this.A01) != 0 || Float.compare(s6z.A00, this.A00) != 0 || !C24750yX.areEqual(this.A07, s6z.A07) || !Arrays.equals(this.A0A, s6z.A0A)) {
                return false;
            }
            TGo tGo = this.A06;
            TGo tGo2 = s6z.A06;
            if (tGo != null) {
                return tGo.equals(tGo2);
            }
            if (tGo2 != null) {
                if (C24750yX.areEqual(this.A05, s6z.A05)) {
                    return C24750yX.areEqual(this.A03, s6z.A03);
                }
                return false;
            }
        }
        return true;
    }

    @Override // p000X.TH7
    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A07, super.hashCode() * 31) + Arrays.hashCode(this.A0A)) * 31;
        float f = this.A01;
        int iFloatToIntBits = (iA03 + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.A00;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        TGo tGo = this.A06;
        int iHashCode = iFloatToIntBits2 + (tGo != null ? tGo.hashCode() : 0);
        if (tGo == null) {
            return C18N.A07(this.A03, AnonymousClass002.A03(this.A05, iHashCode * 31));
        }
        return iHashCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public S6Z(C58454TGv c58454TGv, String str, float[] fArr, double d, float f, float f2, int i) {
        InterfaceC60086U7g c58664Tab;
        InterfaceC60086U7g c58664Tab2;
        if (d == 1.0d) {
            c58664Tab = A0E;
        } else {
            c58664Tab = new C58664Tab(0, d);
        }
        if (d == 1.0d) {
            c58664Tab2 = A0E;
        } else {
            c58664Tab2 = new C58664Tab(1, d);
        }
        this(c58664Tab, c58664Tab2, new TGo(d, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d), c58454TGv, str, fArr, null, f, f2, i);
    }

    public S6Z(TGo tGo, C58454TGv c58454TGv, String str, float[] fArr, int i) {
        int i2;
        int i3;
        double d = tGo.A06;
        if (d == -3.0d) {
            i2 = 5;
        } else {
            i2 = 7;
            if (d == -2.0d) {
                i2 = 6;
            }
        }
        C58665Tac c58665Tac = new C58665Tac(tGo, i2);
        if (d == -3.0d) {
            i3 = 2;
        } else {
            i3 = 4;
            if (d == -2.0d) {
                i3 = 3;
            }
        }
        this(c58665Tac, new C58665Tac(tGo, i3), tGo, c58454TGv, str, fArr, null, 0.0f, 1.0f, i);
    }
}
