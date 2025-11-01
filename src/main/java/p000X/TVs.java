package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TVs {
    public final long A00;
    public static final long A01 = 4278190080L << 32;
    public static final long A03 = 4294901760L << 32;
    public static final long A02 = 4278190335L << 32;
    public static final long A04 = 0 << 32;
    public static final long A05 = TSS.A03(TUP.A02, 0.0f, 0.0f, 0.0f, 0.0f);

    public /* synthetic */ TVs(long j) {
        this.A00 = j;
    }

    public static final float A00(long j) {
        float fA04;
        float f;
        if ((63 & j) == 0) {
            fA04 = A04(j >>> 56, 255L);
            f = 255.0f;
        } else {
            fA04 = A04(j >>> 6, 1023L);
            f = 1023.0f;
        }
        return fA04 / f;
    }

    public static final float A01(long j) {
        int i;
        int i2;
        if ((63 & j) == 0) {
            return A04(j >>> 32, 255L) / 255.0f;
        }
        int i3 = ((short) ((j >>> 16) & QplEventsProvider.ACTION_ID_MASK)) & 65535;
        int i4 = 32768 & i3;
        int i5 = (i3 >>> 10) & 31;
        int i6 = i3 & 1023;
        if (i5 != 0) {
            i = i6 << 13;
            if (i5 == 31) {
                if (i != 0) {
                    i |= 4194304;
                }
                i2 = 255;
            } else {
                i2 = (i5 - 15) + StringTreeSet.OFFSET_BASE_ENCODING;
            }
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC57758Sug.A00;
                return i4 != 0 ? -fIntBitsToFloat : fIntBitsToFloat;
            }
            i2 = 0;
            i = 0;
        }
        return Float.intBitsToFloat((i2 << 23) | (i4 << 16) | i);
    }

    public static final float A02(long j) {
        int i;
        int i2;
        if ((63 & j) == 0) {
            return A04(j >>> 40, 255L) / 255.0f;
        }
        int i3 = ((short) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK)) & 65535;
        int i4 = 32768 & i3;
        int i5 = (i3 >>> 10) & 31;
        int i6 = i3 & 1023;
        if (i5 != 0) {
            i = i6 << 13;
            if (i5 == 31) {
                if (i != 0) {
                    i |= 4194304;
                }
                i2 = 255;
            } else {
                i2 = (i5 - 15) + StringTreeSet.OFFSET_BASE_ENCODING;
            }
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC57758Sug.A00;
                return i4 != 0 ? -fIntBitsToFloat : fIntBitsToFloat;
            }
            i2 = 0;
            i = 0;
        }
        return Float.intBitsToFloat((i2 << 23) | (i4 << 16) | i);
    }

    public static final float A03(long j) {
        int i;
        int i2;
        long j2 = 63 & j;
        long j3 = j >>> 48;
        if (j2 == 0) {
            return A04(j3, 255L) / 255.0f;
        }
        int i3 = ((short) (j3 & QplEventsProvider.ACTION_ID_MASK)) & 65535;
        int i4 = 32768 & i3;
        int i5 = (i3 >>> 10) & 31;
        int i6 = i3 & 1023;
        if (i5 != 0) {
            i = i6 << 13;
            if (i5 == 31) {
                if (i != 0) {
                    i |= 4194304;
                }
                i2 = 255;
            } else {
                i2 = (i5 - 15) + StringTreeSet.OFFSET_BASE_ENCODING;
            }
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC57758Sug.A00;
                return i4 != 0 ? -fIntBitsToFloat : fIntBitsToFloat;
            }
            i2 = 0;
            i = 0;
        }
        return Float.intBitsToFloat((i2 << 23) | (i4 << 16) | i);
    }

    public static float A04(long j, long j2) {
        return (float) ((0.0d * 2048.0d) + (j & j2 & 2047));
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x00bc A[PHI: r2
      0x00bc: PHI (r2v15 float) = (r2v14 float), (r2v16 float) binds: [B:216:0x00b4, B:218:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01dd A[PHI: r3 r4 r6 r7
      0x01dd: PHI (r3v30 float) = (r3v25 float), (r3v20 float) binds: [B:263:0x01c3, B:232:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r4v29 float) = (r4v23 float), (r4v31 float) binds: [B:263:0x01c3, B:232:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r6v23 float) = (r6v20 float), (r6v26 float) binds: [B:263:0x01c3, B:232:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r7v18 float) = (r7v14 float), (r7v21 float) binds: [B:263:0x01c3, B:232:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A05(TH7 th7, long j) {
        TL7 tl7A06;
        float fA00;
        long jA0Q;
        float fA002;
        float fA03;
        float f;
        float fA003;
        float fA032;
        float fA01;
        float fA02;
        InterfaceC60086U7g interfaceC60086U7g;
        TH7 th72;
        TH7 th73;
        TH7 th74 = TUP.A07[(int) (j & 63)];
        int i = th74.A00;
        int i2 = th7.A00;
        if ((i | i2) < 0) {
            tl7A06 = A06(th74, th7);
        } else {
            C56373S3s c56373S3s = AbstractC57761Suj.A00;
            int i3 = i | (i2 << 6);
            Object objA02 = c56373S3s.A02(i3);
            if (objA02 == null) {
                objA02 = A06(th74, th7);
                c56373S3s.A06(i3, objA02);
            }
            tl7A06 = (TL7) objA02;
        }
        if (!(tl7A06 instanceof C56428S6a)) {
            if (tl7A06 instanceof S6b) {
                return j;
            }
            float fA033 = A03(j);
            float fA022 = A02(j);
            float fA012 = A01(j);
            fA00 = A00(j);
            TH7 th75 = tl7A06.A03;
            if (th75 instanceof S6X) {
                float f2 = fA033;
                float f3 = fA022;
                if (fA033 < -2.0f) {
                    f2 = -2.0f;
                }
                float f4 = 2.0f;
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (fA022 < -2.0f) {
                    f3 = -2.0f;
                } else {
                    if (fA022 <= 2.0f) {
                    }
                    jA0Q = AbstractC56225RyY.A0O(f2, f4);
                }
                f4 = f3;
                jA0Q = AbstractC56225RyY.A0O(f2, f4);
            } else if (th75 instanceof S6Z) {
                S6Z s6z = (S6Z) th75;
                InterfaceC60086U7g interfaceC60086U7g2 = s6z.A02;
                float fBUb = (float) interfaceC60086U7g2.BUb(fA033);
                float fBUb2 = (float) interfaceC60086U7g2.BUb(fA022);
                float fBUb3 = (float) interfaceC60086U7g2.BUb(fA012);
                float[] fArr = s6z.A0B;
                jA0Q = fArr.length < 9 ? 0L : AbstractC56225RyY.A0O(AbstractC56226RyZ.A03(fArr, fBUb, fBUb2, fBUb3), AbstractC56226RyZ.A01(fArr, fBUb, fBUb2, fBUb3));
            } else if (th75 instanceof S6Y) {
                float f5 = fA033;
                float f6 = fA022;
                float f7 = fA012;
                if (fA033 < 0.0f) {
                    f5 = 0.0f;
                } else if (fA033 > 1.0f) {
                    f5 = 1.0f;
                }
                if (fA022 < -0.5f) {
                    f6 = -0.5f;
                }
                float f8 = 0.5f;
                if (f6 > 0.5f) {
                    f6 = 0.5f;
                }
                if (fA012 < -0.5f) {
                    f7 = -0.5f;
                } else {
                    if (fA012 <= 0.5f) {
                    }
                    float[] fArr2 = S6Y.A01;
                    float fA004 = AbstractC50865Og0.A00(fArr2, f8, AbstractC50865Og0.A00(fArr2, f6, fArr2[0] * f5, 3), 6);
                    float fA005 = AbstractC50865Og0.A00(fArr2, f8, AbstractC50865Og0.A00(fArr2, f6, fArr2[1] * f5, 4), 7);
                    float fA023 = AbstractC56226RyZ.A02(fArr2, f5, f6, f8);
                    float f9 = fA004 * fA004 * fA004;
                    float f10 = fA005 * fA005 * fA005;
                    float f11 = fA023 * fA023 * fA023;
                    float[] fArr3 = S6Y.A00;
                    jA0Q = AbstractC56225RyY.A0O(AbstractC50865Og0.A00(fArr3, f11, AbstractC50865Og0.A00(fArr3, f10, fArr3[0] * f9, 3), 6), AbstractC50865Og0.A00(fArr3, f11, AbstractC50865Og0.A00(fArr3, f10, fArr3[1] * f9, 4), 7));
                }
                f8 = f7;
                float[] fArr22 = S6Y.A01;
                float fA0042 = AbstractC50865Og0.A00(fArr22, f8, AbstractC50865Og0.A00(fArr22, f6, fArr22[0] * f5, 3), 6);
                float fA0052 = AbstractC50865Og0.A00(fArr22, f8, AbstractC50865Og0.A00(fArr22, f6, fArr22[1] * f5, 4), 7);
                float fA0232 = AbstractC56226RyZ.A02(fArr22, f5, f6, f8);
                float f92 = fA0042 * fA0042 * fA0042;
                float f102 = fA0052 * fA0052 * fA0052;
                float f112 = fA0232 * fA0232 * fA0232;
                float[] fArr32 = S6Y.A00;
                jA0Q = AbstractC56225RyY.A0O(AbstractC50865Og0.A00(fArr32, f112, AbstractC50865Og0.A00(fArr32, f102, fArr32[0] * f92, 3), 6), AbstractC50865Og0.A00(fArr32, f112, AbstractC50865Og0.A00(fArr32, f102, fArr32[1] * f92, 4), 7));
            } else {
                float f12 = fA033;
                float f13 = fA022;
                if (fA033 < 0.0f) {
                    f12 = 0.0f;
                } else if (fA033 > 100.0f) {
                    f12 = 100.0f;
                }
                if (fA022 < -128.0f) {
                    f13 = -128.0f;
                } else if (fA022 > 128.0f) {
                    f13 = 128.0f;
                }
                float f14 = (f12 + 16.0f) / 116.0f;
                float f15 = (f13 * 0.002f) + f14;
                float f16 = f15 > 0.20689656f ? f15 * f15 * f15 : (f15 - 0.13793103f) * 0.12841855f;
                float f17 = f14 > 0.20689656f ? f14 * f14 * f14 : 0.12841855f * (f14 - 0.13793103f);
                float[] fArr4 = T9O.A04;
                jA0Q = AbstractC56226RyZ.A0Q(f16 * fArr4[0], f17 * fArr4[1]);
            }
            fA002 = AbstractC36440HSv.A00(jA0Q);
            fA03 = AbstractC56224RyX.A03(jA0Q);
            if (th75 instanceof S6X) {
                float f18 = -2.0f;
                if (fA012 >= -2.0f) {
                    f18 = 2.0f;
                    if (fA012 > 2.0f) {
                        fA012 = f18;
                    }
                }
                return TSS.A03(th72, fA002, fA03, fA003, fA00);
            }
            if (th75 instanceof S6Z) {
                S6Z s6z2 = (S6Z) th75;
                InterfaceC60086U7g interfaceC60086U7g3 = s6z2.A02;
                fA012 = AbstractC56226RyZ.A02(s6z2.A0B, (float) interfaceC60086U7g3.BUb(fA033), (float) interfaceC60086U7g3.BUb(fA022), (float) interfaceC60086U7g3.BUb(fA012));
            } else if (th75 instanceof S6Y) {
                if (fA033 < 0.0f) {
                    fA033 = 0.0f;
                } else if (fA033 > 1.0f) {
                    fA033 = 1.0f;
                }
                if (fA022 < -0.5f) {
                    fA022 = -0.5f;
                }
                float f19 = 0.5f;
                if (fA022 > 0.5f) {
                    fA022 = 0.5f;
                }
                if (fA012 < -0.5f) {
                    fA012 = -0.5f;
                } else {
                    if (fA012 <= 0.5f) {
                    }
                    float[] fArr5 = S6Y.A01;
                    float fA034 = AbstractC56226RyZ.A03(fArr5, fA033, fA022, f19);
                    float fA013 = AbstractC56226RyZ.A01(fArr5, fA033, fA022, f19);
                    float fA006 = AbstractC50865Og0.A00(fArr5, f19, AbstractC50865Og0.A00(fArr5, fA022, fArr5[2] * fA033, 5), 8);
                    float f20 = fA013 * fA013 * fA013;
                    float[] fArr6 = S6Y.A00;
                    fA012 = AbstractC50865Og0.A00(fArr6, fA006 * fA006 * fA006, AbstractC50865Og0.A00(fArr6, f20, fArr6[2] * fA034 * fA034 * fA034, 5), 8);
                }
                f19 = fA012;
                float[] fArr52 = S6Y.A01;
                float fA0342 = AbstractC56226RyZ.A03(fArr52, fA033, fA022, f19);
                float fA0132 = AbstractC56226RyZ.A01(fArr52, fA033, fA022, f19);
                float fA0062 = AbstractC50865Og0.A00(fArr52, f19, AbstractC50865Og0.A00(fArr52, fA022, fArr52[2] * fA033, 5), 8);
                float f202 = fA0132 * fA0132 * fA0132;
                float[] fArr62 = S6Y.A00;
                fA012 = AbstractC50865Og0.A00(fArr62, fA0062 * fA0062 * fA0062, AbstractC50865Og0.A00(fArr62, f202, fArr62[2] * fA0342 * fA0342 * fA0342, 5), 8);
            } else {
                if (fA033 < 0.0f) {
                    fA033 = 0.0f;
                } else if (fA033 > 100.0f) {
                    fA033 = 100.0f;
                }
                if (fA012 < -128.0f) {
                    fA012 = -128.0f;
                } else if (fA012 > 128.0f) {
                    fA012 = 128.0f;
                }
                float f21 = ((fA033 + 16.0f) / 116.0f) - (fA012 * 0.005f);
                if (f21 > 0.20689656f) {
                    f = f21 * f21;
                } else {
                    f21 -= 0.13793103f;
                    f = 0.12841855f;
                }
                fA012 = f * f21 * T9O.A04[2];
            }
            TH7 th76 = tl7A06.A02;
            TH7 th77 = tl7A06.A00;
            if (th76 instanceof S6X) {
                if (fA002 < -2.0f) {
                    fA002 = -2.0f;
                }
                fA003 = 2.0f;
                if (fA002 > 2.0f) {
                    fA002 = 2.0f;
                }
                if (fA03 < -2.0f) {
                    fA03 = -2.0f;
                } else if (fA03 > 2.0f) {
                    fA03 = 2.0f;
                }
                if (fA012 < -2.0f) {
                    fA012 = -2.0f;
                } else {
                    th72 = th77;
                    if (fA012 <= fA003) {
                    }
                }
                fA003 = fA012;
                th72 = th77;
            } else if (th76 instanceof S6Z) {
                S6Z s6z3 = (S6Z) th76;
                float[] fArr7 = s6z3.A09;
                fA032 = AbstractC56226RyZ.A03(fArr7, fA002, fA03, fA012);
                fA01 = AbstractC56226RyZ.A01(fArr7, fA002, fA03, fA012);
                fA02 = AbstractC56226RyZ.A02(fArr7, fA002, fA03, fA012);
                interfaceC60086U7g = s6z3.A04;
                th73 = th77;
            } else if (th76 instanceof S6Y) {
                float[] fArr8 = S6Y.A02;
                float fA007 = AbstractC50865Og0.A00(fArr8, fA012, AbstractC50865Og0.A00(fArr8, fA03, fArr8[0] * fA002, 3), 6);
                float fA008 = AbstractC50865Og0.A00(fArr8, fA012, AbstractC50865Og0.A00(fArr8, fA03, fArr8[1] * fA002, 4), 7);
                float fA009 = AbstractC50865Og0.A00(fArr8, fA012, AbstractC50865Og0.A00(fArr8, fA03, fArr8[2] * fA002, 5), 8);
                float fA0010 = AbstractC57433SnC.A00(fA007);
                float fA0011 = AbstractC57433SnC.A00(fA008);
                float fA0012 = AbstractC57433SnC.A00(fA009);
                float[] fArr9 = S6Y.A03;
                fA002 = AbstractC50865Og0.A00(fArr9, fA0012, AbstractC50865Og0.A00(fArr9, fA0011, fArr9[0] * fA0010, 3), 6);
                fA03 = AbstractC50865Og0.A00(fArr9, fA0012, AbstractC50865Og0.A00(fArr9, fA0011, fArr9[1] * fA0010, 4), 7);
                fA003 = AbstractC50865Og0.A00(fArr9, fA0012, AbstractC50865Og0.A00(fArr9, fA0011, fArr9[2] * fA0010, 5), 8);
                th72 = th77;
            } else {
                float[] fArr10 = T9O.A04;
                float f22 = fA002 / fArr10[0];
                float f23 = fA03 / fArr10[1];
                float f24 = fA012 / fArr10[2];
                float fCbrt = f22 > 0.008856452f ? (float) Math.cbrt(f22) : (f22 * 7.787037f) + 0.13793103f;
                float fCbrt2 = f23 > 0.008856452f ? (float) Math.cbrt(f23) : (f23 * 7.787037f) + 0.13793103f;
                fA002 = (116.0f * fCbrt2) - 16.0f;
                fA03 = (fCbrt - fCbrt2) * 500.0f;
                fA012 = (fCbrt2 - (f24 > 0.008856452f ? (float) Math.cbrt(f24) : (f24 * 7.787037f) + 0.13793103f)) * 200.0f;
                if (fA002 < 0.0f) {
                    fA002 = 0.0f;
                } else if (fA002 > 100.0f) {
                    fA002 = 100.0f;
                }
                if (fA03 < -128.0f) {
                    fA03 = -128.0f;
                }
                fA003 = 128.0f;
                if (fA03 > 128.0f) {
                    fA03 = 128.0f;
                }
                if (fA012 < -128.0f) {
                    fA012 = -128.0f;
                }
                fA003 = fA012;
                th72 = th77;
            }
            return TSS.A03(th72, fA002, fA03, fA003, fA00);
        }
        C56428S6a c56428S6a = (C56428S6a) tl7A06;
        float fA035 = A03(j);
        float fA024 = A02(j);
        float fA014 = A01(j);
        fA00 = A00(j);
        InterfaceC60086U7g interfaceC60086U7g4 = c56428S6a.A01.A02;
        float fBUb4 = (float) interfaceC60086U7g4.BUb(fA035);
        float fBUb5 = (float) interfaceC60086U7g4.BUb(fA024);
        float fBUb6 = (float) interfaceC60086U7g4.BUb(fA014);
        float[] fArr11 = c56428S6a.A02;
        fA032 = AbstractC56226RyZ.A03(fArr11, fBUb4, fBUb5, fBUb6);
        fA01 = AbstractC56226RyZ.A01(fArr11, fBUb4, fBUb5, fBUb6);
        fA02 = AbstractC56226RyZ.A02(fArr11, fBUb4, fBUb5, fBUb6);
        S6Z s6z4 = c56428S6a.A00;
        interfaceC60086U7g = s6z4.A04;
        th73 = s6z4;
        fA002 = (float) interfaceC60086U7g.BUb(fA032);
        fA03 = (float) interfaceC60086U7g.BUb(fA01);
        fA003 = (float) interfaceC60086U7g.BUb(fA02);
        th72 = th73;
        return TSS.A03(th72, fA002, fA03, fA003, fA00);
    }

    public static final TL7 A06(TH7 th7, TH7 th72) {
        float[] fArrA03;
        if (th7 == th72) {
            return new S6b(th7);
        }
        long j = th7.A01;
        long j2 = AbstractC58507TKb.A01;
        if (j != j2 || th72.A01 != j2) {
            return new TL7(th7, th72);
        }
        S6Z s6z = (S6Z) th7;
        S6Z s6z2 = (S6Z) th72;
        C56428S6a c56428S6a = new C56428S6a();
        ((TL7) c56428S6a).A01 = s6z;
        ((TL7) c56428S6a).A00 = s6z2;
        c56428S6a.A03 = s6z;
        ((TL7) c56428S6a).A02 = s6z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56428S6a.A01 = s6z;
        c56428S6a.A00 = s6z2;
        C58454TGv c58454TGv = s6z.A07;
        C58454TGv c58454TGv2 = s6z2.A07;
        if (TU3.A01(c58454TGv, c58454TGv2)) {
            fArrA03 = TU3.A03(s6z2.A09, s6z.A0B);
        } else {
            float[] fArrA032 = s6z.A0B;
            float[] fArrA02 = s6z2.A09;
            float[] fArrA00 = c58454TGv.A00();
            float[] fArrA002 = c58454TGv2.A00();
            C58454TGv c58454TGv3 = T9O.A01;
            if (!TU3.A01(c58454TGv, c58454TGv3)) {
                fArrA032 = TU3.A03(TU3.A04(TBT.A01.A00, fArrA00, new float[]{0.964212f, 1.0f, 0.825188f}), fArrA032);
            }
            if (!TU3.A01(c58454TGv2, c58454TGv3)) {
                fArrA02 = TU3.A02(TU3.A03(TU3.A04(TBT.A01.A00, fArrA002, new float[]{0.964212f, 1.0f, 0.825188f}), s6z2.A0B));
            }
            fArrA03 = TU3.A03(fArrA02, fArrA032);
        }
        c56428S6a.A02 = fArrA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56428S6a;
    }

    public static String A07(long j) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Color(");
        sbA0k.append(A03(j));
        sbA0k.append(", ");
        sbA0k.append(A02(j));
        sbA0k.append(", ");
        sbA0k.append(A01(j));
        sbA0k.append(", ");
        sbA0k.append(A00(j));
        sbA0k.append(", ");
        return AbstractC22360AkL.A0t(TUP.A07[(int) (j & 63)].A02, sbA0k);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TVs) && this.A00 == ((TVs) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A07(this.A00);
    }
}
