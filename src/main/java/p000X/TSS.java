package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.profilo.provider.qpl.QplEventsProvider;

/* loaded from: classes11.dex */
public abstract class TSS {
    public static final float A00(long j) {
        long j2 = TVs.A01;
        TH7 th7 = TUP.A07[(int) (j & 63)];
        long j3 = th7.A01;
        if (j3 != AbstractC58507TKb.A01) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("The specified color must be encoded in an RGB color space. The supplied color space is ");
            throw AnonymousClass001.A0L(AnonymousClass001.A0b(AbstractC58507TKb.A00(j3), sbA0k));
        }
        InterfaceC60086U7g interfaceC60086U7g = ((S6Z) th7).A02;
        float fBUb = (float) ((interfaceC60086U7g.BUb(TVs.A03(j)) * 0.2126d) + (interfaceC60086U7g.BUb(TVs.A02(j)) * 0.7152d) + (interfaceC60086U7g.BUb(TVs.A01(j)) * 0.0722d));
        float f = 0.0f;
        if (fBUb >= 0.0f) {
            f = 1.0f;
            if (fBUb <= 1.0f) {
                return fBUb;
            }
        }
        return f;
    }

    public static final int A01(long j) {
        return (int) (TVs.A05(TUP.A01, j) >>> 32);
    }

    public static long A02(float f, long j) {
        return A03(TUP.A07[(int) (j & 63)], TVs.A03(j), TVs.A02(j), TVs.A01(j), f);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067 A[PHI: r15
      0x0067: PHI (r15v3 float) = (r15v0 float), (r15v4 float) binds: [B:23:0x0053, B:25:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a A[PHI: r15
      0x013a: PHI (r15v1 float) = (r15v0 float), (r15v2 float) binds: [B:73:0x010c, B:75:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A03(TH7 th7, float f, float f2, float f3, float f4) {
        String str;
        int i;
        int i2;
        int i3;
        float fA02;
        float fA01;
        int i4;
        int i5;
        int i6;
        int i7;
        float fA022;
        float fA012;
        int i8;
        int i9;
        int i10;
        float f5;
        long jA0I;
        float f6 = 0.0f;
        if (!(th7 instanceof S6Z ? ((S6Z) th7).A08 : false)) {
            if (((int) (th7.A01 >> 32)) == 3) {
                int i11 = th7.A00;
                if (i11 != -1) {
                    float fA023 = th7.A02(0);
                    float fA013 = th7.A01(0);
                    if (f >= fA023) {
                        fA023 = f;
                    }
                    if (fA023 <= fA013) {
                        fA013 = fA023;
                    }
                    int iFloatToRawIntBits = Float.floatToRawIntBits(fA013);
                    int i12 = iFloatToRawIntBits >>> 31;
                    int i13 = (iFloatToRawIntBits >>> 23) & 255;
                    int i14 = iFloatToRawIntBits & 8388607;
                    int i15 = 31;
                    if (i13 == 255) {
                        i2 = i14 != 0 ? 512 : 0;
                        i = 31;
                    } else {
                        i = (i13 - 127) + 15;
                        if (i >= 31) {
                            i2 = 0;
                            i = 49;
                        } else if (i <= 0) {
                            if (i >= -10) {
                                int i16 = (i14 | DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) >> (1 - i);
                                if ((i16 & 4096) != 0) {
                                    i16 += Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                }
                                i2 = i16 >> 13;
                            } else {
                                i2 = 0;
                            }
                            i = 0;
                        } else {
                            i2 = i14 >> 13;
                            if ((i14 & 4096) != 0) {
                                i2 = ((i << 10) | i2) + 1;
                                i3 = i12 << 15;
                            }
                            short s = (short) (i2 | i3);
                            fA02 = th7.A02(1);
                            fA01 = th7.A01(1);
                            if (f2 >= fA02) {
                                fA02 = f2;
                            }
                            if (fA02 <= fA01) {
                                fA01 = fA02;
                            }
                            int iFloatToRawIntBits2 = Float.floatToRawIntBits(fA01);
                            int i17 = iFloatToRawIntBits2 >>> 31;
                            i4 = (iFloatToRawIntBits2 >>> 23) & 255;
                            int i18 = iFloatToRawIntBits2 & 8388607;
                            if (i4 != 255) {
                                i6 = i18 != 0 ? 512 : 0;
                                i5 = 31;
                            } else {
                                i5 = (i4 - 127) + 15;
                                if (i5 >= 31) {
                                    i6 = 0;
                                    i5 = 49;
                                } else if (i5 <= 0) {
                                    if (i5 >= -10) {
                                        int i19 = (i18 | DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) >> (1 - i5);
                                        if ((i19 & 4096) != 0) {
                                            i19 += Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                        }
                                        i6 = i19 >> 13;
                                    } else {
                                        i6 = 0;
                                    }
                                    i5 = 0;
                                } else {
                                    i6 = i18 >> 13;
                                    if ((i18 & 4096) != 0) {
                                        i6 = ((i5 << 10) | i6) + 1;
                                        i7 = i17 << 15;
                                    }
                                    short s2 = (short) (i6 | i7);
                                    fA022 = th7.A02(2);
                                    fA012 = th7.A01(2);
                                    if (f3 >= fA022) {
                                        fA022 = f3;
                                    }
                                    if (fA022 <= fA012) {
                                        fA012 = fA022;
                                    }
                                    int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA012);
                                    int i20 = iFloatToRawIntBits3 >>> 31;
                                    i8 = (iFloatToRawIntBits3 >>> 23) & 255;
                                    int i21 = iFloatToRawIntBits3 & 8388607;
                                    if (i8 == 255) {
                                        i9 = 512;
                                        if (i21 == 0) {
                                            i9 = 0;
                                        }
                                        i10 = (i20 << 15) | (i15 << 10) | i9;
                                        short s3 = (short) i10;
                                        if (f4 < 0.0f) {
                                            f6 = f4;
                                            f5 = f4 <= 1.0f ? f6 : 1.0f;
                                            jA0I = (i11 & 63) | ((((int) ((f5 * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & QplEventsProvider.ACTION_ID_MASK) << 48) | ((s2 & QplEventsProvider.ACTION_ID_MASK) << 32) | ((QplEventsProvider.ACTION_ID_MASK & s3) << 16);
                                        }
                                    } else {
                                        int i22 = (i8 - 127) + 15;
                                        if (i22 >= 31) {
                                            i15 = 49;
                                        } else {
                                            if (i22 > 0) {
                                                i9 = i21 >> 13;
                                                if ((i21 & 4096) != 0) {
                                                    i10 = (((i22 << 10) | i9) + 1) | (i20 << 15);
                                                    short s32 = (short) i10;
                                                    if (f4 < 0.0f) {
                                                    }
                                                } else {
                                                    i15 = i22;
                                                }
                                            } else if (i22 >= -10) {
                                                int i23 = (i21 | DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) >> (1 - i22);
                                                if ((i23 & 4096) != 0) {
                                                    i23 += Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                }
                                                i9 = i23 >> 13;
                                                i15 = 0;
                                            } else {
                                                i15 = 0;
                                            }
                                            i10 = (i20 << 15) | (i15 << 10) | i9;
                                            short s322 = (short) i10;
                                            if (f4 < 0.0f) {
                                            }
                                        }
                                        i9 = 0;
                                        i10 = (i20 << 15) | (i15 << 10) | i9;
                                        short s3222 = (short) i10;
                                        if (f4 < 0.0f) {
                                        }
                                    }
                                }
                            }
                            i7 = (i17 << 15) | (i5 << 10);
                            short s22 = (short) (i6 | i7);
                            fA022 = th7.A02(2);
                            fA012 = th7.A01(2);
                            if (f3 >= fA022) {
                            }
                            if (fA022 <= fA012) {
                            }
                            int iFloatToRawIntBits32 = Float.floatToRawIntBits(fA012);
                            int i202 = iFloatToRawIntBits32 >>> 31;
                            i8 = (iFloatToRawIntBits32 >>> 23) & 255;
                            int i212 = iFloatToRawIntBits32 & 8388607;
                            if (i8 == 255) {
                            }
                        }
                    }
                    i3 = (i12 << 15) | (i << 10);
                    short s4 = (short) (i2 | i3);
                    fA02 = th7.A02(1);
                    fA01 = th7.A01(1);
                    if (f2 >= fA02) {
                    }
                    if (fA02 <= fA01) {
                    }
                    int iFloatToRawIntBits22 = Float.floatToRawIntBits(fA01);
                    int i172 = iFloatToRawIntBits22 >>> 31;
                    i4 = (iFloatToRawIntBits22 >>> 23) & 255;
                    int i182 = iFloatToRawIntBits22 & 8388607;
                    if (i4 != 255) {
                    }
                    i7 = (i172 << 15) | (i5 << 10);
                    short s222 = (short) (i6 | i7);
                    fA022 = th7.A02(2);
                    fA012 = th7.A01(2);
                    if (f3 >= fA022) {
                    }
                    if (fA022 <= fA012) {
                    }
                    int iFloatToRawIntBits322 = Float.floatToRawIntBits(fA012);
                    int i2022 = iFloatToRawIntBits322 >>> 31;
                    i8 = (iFloatToRawIntBits322 >>> 23) & 255;
                    int i2122 = iFloatToRawIntBits322 & 8388607;
                    if (i8 == 255) {
                    }
                } else {
                    str = "Unknown color space, please use a color space in ColorSpaces";
                }
            } else {
                str = "Color only works with ColorSpaces with 3 components";
            }
            throw AnonymousClass001.A0L(str);
        }
        float f7 = 0.0f;
        if (f4 >= 0.0f) {
            f7 = f4;
            if (f4 > 1.0f) {
                f7 = 1.0f;
            }
        }
        int i24 = ((int) ((f7 * 255.0f) + 0.5f)) << 24;
        float f8 = 0.0f;
        if (f >= 0.0f) {
            f8 = f;
            if (f > 1.0f) {
                f8 = 1.0f;
            }
        }
        int i25 = i24 | (((int) ((f8 * 255.0f) + 0.5f)) << 16);
        float f9 = 0.0f;
        if (f2 >= 0.0f) {
            f9 = f2;
            if (f2 > 1.0f) {
                f9 = 1.0f;
            }
        }
        int i26 = i25 | (((int) ((f9 * 255.0f) + 0.5f)) << 8);
        if (f3 >= 0.0f) {
            f6 = f3;
            f5 = f3 <= 1.0f ? f6 : 1.0f;
            jA0I = AbstractC56224RyX.A0I(i26 | ((int) ((f5 * 255.0f) + 0.5f)));
        }
        long j = TVs.A01;
        return jA0I;
    }
}
