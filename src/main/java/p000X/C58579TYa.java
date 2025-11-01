package p000X;

/* renamed from: X.TYa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58579TYa implements InterfaceC60158UBn {
    public int A00;
    public AbstractC57332SlW A01;
    public THB A02;
    public C58318T9k A03;
    public U7H A04;
    public float[] A05;
    public float[] A06;
    public float[] A07;
    public int[] A08;
    public AbstractC57330SlU A09;
    public AbstractC57330SlU A0A;
    public AbstractC57330SlU A0B;
    public AbstractC57330SlU A0C;

    private final float A00(int i, int i2, boolean z) {
        U7H u7h;
        float f;
        AbstractC57332SlW abstractC57332SlW = this.A01;
        if (i >= abstractC57332SlW.A00 - 1) {
            f = i2;
        } else {
            int iA01 = abstractC57332SlW.A01(i);
            int iA012 = abstractC57332SlW.A01(i + 1);
            if (i2 == iA01) {
                f = iA01;
            } else {
                int i3 = iA012 - iA01;
                C57309Skx c57309Skx = (C57309Skx) this.A02.A02(iA01);
                if (c57309Skx == null || (u7h = c57309Skx.A01) == null) {
                    u7h = this.A04;
                }
                float f2 = i3;
                float fDFW = u7h.DFW((i2 - iA01) / f2);
                if (z) {
                    return fDFW;
                }
                f = (f2 * fDFW) + iA01;
            }
        }
        return f / 1000.0f;
    }

    private final int A01(int i) {
        int i2;
        AbstractC57332SlW abstractC57332SlW = this.A01;
        int i3 = abstractC57332SlW.A00;
        int i4 = 0;
        if (0 >= i3 || i3 > i3) {
            THX.A01("");
            throw C0RU.createAndThrow();
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = abstractC57332SlW.A01[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    private final void A02(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        float[] fArr;
        C58318T9k c58318T9k = this.A03;
        C58318T9k c58318T9k2 = T9A.A00;
        boolean zA1X = AbstractC93744aC.A1X(c58318T9k, c58318T9k2);
        if (this.A0B == null) {
            this.A0B = THY.A01(abstractC57330SlU);
            this.A0C = THY.A01(abstractC57330SlU3);
            AbstractC57332SlW abstractC57332SlW = this.A01;
            int i = abstractC57332SlW.A00;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = abstractC57332SlW.A01(i2) / 1000.0f;
            }
            this.A07 = fArr2;
            int i3 = abstractC57332SlW.A00;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                abstractC57332SlW.A01(i4);
                iArr[i4] = 0;
            }
            this.A08 = iArr;
        }
        if (zA1X) {
            if (this.A03 != c58318T9k2 && C24750yX.areEqual(this.A09, abstractC57330SlU) && C24750yX.areEqual(this.A0A, abstractC57330SlU2)) {
                return;
            }
            this.A09 = abstractC57330SlU;
            this.A0A = abstractC57330SlU2;
            int iA02 = abstractC57330SlU.A02();
            int i5 = (iA02 % 2) + iA02;
            this.A05 = new float[i5];
            this.A06 = new float[i5];
            AbstractC57332SlW abstractC57332SlW2 = this.A01;
            int i6 = abstractC57332SlW2.A00;
            float[][] fArr3 = new float[i6][];
            for (int i7 = 0; i7 < i6; i7++) {
                int iA01 = abstractC57332SlW2.A01(i7);
                C57309Skx c57309Skx = (C57309Skx) this.A02.A02(iA01);
                if (iA01 == 0 && c57309Skx == null) {
                    fArr = new float[i5];
                    for (int i8 = 0; i8 < i5; i8++) {
                        fArr[i8] = abstractC57330SlU.A01(i8);
                    }
                } else if (iA01 == this.A00 && c57309Skx == null) {
                    fArr = new float[i5];
                    for (int i9 = 0; i9 < i5; i9++) {
                        fArr[i9] = abstractC57330SlU2.A01(i9);
                    }
                } else {
                    C24750yX.A0F(c57309Skx);
                    AbstractC57330SlU abstractC57330SlU4 = c57309Skx.A00;
                    fArr = new float[i5];
                    for (int i10 = 0; i10 < i5; i10++) {
                        fArr[i10] = abstractC57330SlU4.A01(i10);
                    }
                }
                fArr3[i7] = fArr;
            }
            this.A03 = new C58318T9k(this.A07, this.A08, fArr3);
        }
    }

    @Override // p000X.InterfaceC60158UBn
    public int AjP() {
        return 0;
    }

    @Override // p000X.InterfaceC60158UBn
    public int Akl() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ long Akp(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return this.A00 * 1000000;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ AbstractC57330SlU AmI(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, this.A00 * 1000000);
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMk(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        AbstractC57330SlU abstractC57330SlU4;
        AbstractC57330SlU abstractC57330SlU5;
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        AbstractC57330SlU abstractC57330SlU6 = abstractC57330SlU;
        AbstractC57330SlU abstractC57330SlU7 = abstractC57330SlU2;
        long j2 = j / 1000000;
        C58318T9k c58318T9k = T9A.A00;
        int i3 = this.A00;
        long j3 = i3;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i4 = (int) j3;
        THB thb = this.A02;
        C57309Skx c57309Skx = (C57309Skx) thb.A02(i4);
        if (c57309Skx != null) {
            return c57309Skx.A00;
        }
        if (i4 >= i3) {
            return abstractC57330SlU7;
        }
        if (i4 <= 0) {
            return abstractC57330SlU;
        }
        A02(abstractC57330SlU6, abstractC57330SlU7, abstractC57330SlU3);
        AbstractC57330SlU abstractC57330SlU8 = this.A0B;
        C24750yX.A0F(abstractC57330SlU8);
        int i5 = 0;
        if (this.A03 != T9A.A00) {
            float fA00 = A00(A01(i4), i4, false);
            float[] fArr = this.A05;
            C57280SkE[][] c57280SkEArr = this.A03.A00;
            int length = c57280SkEArr.length - 1;
            int i6 = 0;
            float f4 = c57280SkEArr[0][0].A07;
            float f5 = c57280SkEArr[length][0].A08;
            int length2 = fArr.length;
            if (fA00 >= f4 && fA00 <= f5) {
                boolean z = false;
                for (C57280SkE[] c57280SkEArr2 : c57280SkEArr) {
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length2 - 1) {
                        C57280SkE c57280SkE = c57280SkEArr2[i8];
                        if (fA00 <= c57280SkE.A08) {
                            if (c57280SkE.A0G) {
                                float f6 = (fA00 - c57280SkE.A07) * c57280SkE.A06;
                                float f7 = c57280SkE.A0C;
                                AbstractC56225RyY.A1N(fArr, i7, f6, c57280SkE.A0D - f7, f7);
                                i2 = i7 + 1;
                                float f8 = c57280SkE.A0E;
                                f3 = f8 + (f6 * (c57280SkE.A0F - f8));
                            } else {
                                c57280SkE.A00(fA00);
                                AbstractC56225RyY.A1N(fArr, i7, c57280SkE.A02, c57280SkE.A0A, c57280SkE.A04);
                                i2 = i7 + 1;
                                f3 = c57280SkE.A05 + (c57280SkE.A03 * c57280SkE.A09);
                            }
                            fArr[i2] = f3;
                            z = true;
                        }
                        i7 += 2;
                        i8++;
                    }
                    if (z) {
                        break;
                    }
                }
            } else {
                if (fA00 > f5) {
                    f4 = f5;
                } else {
                    length = 0;
                }
                float f9 = fA00 - f4;
                int i9 = 0;
                while (i6 < length2 - 1) {
                    C57280SkE c57280SkE2 = c57280SkEArr[length][i9];
                    if (c57280SkE2.A0G) {
                        float f10 = (f4 - c57280SkE2.A07) * c57280SkE2.A06;
                        float f11 = c57280SkE2.A0C;
                        AbstractC56225RyY.A1N(fArr, i6, c57280SkE2.A04, f9, f11 + ((c57280SkE2.A0D - f11) * f10));
                        i = i6 + 1;
                        float f12 = c57280SkE2.A0E;
                        f = f12 + (f10 * (c57280SkE2.A0F - f12));
                        f2 = c57280SkE2.A05;
                    } else {
                        c57280SkE2.A00(f4);
                        float f13 = c57280SkE2.A04;
                        float f14 = c57280SkE2.A02;
                        float f15 = c57280SkE2.A0A;
                        float f16 = f13 + (f14 * f15);
                        float f17 = c57280SkE2.A09;
                        float f18 = f14 * f17;
                        float f19 = c57280SkE2.A03;
                        float f20 = (-f19) * f15;
                        float fHypot = c57280SkE2.A01 / ((float) Math.hypot(f18, f20));
                        float f21 = c57280SkE2.A0B;
                        AbstractC56225RyY.A1N(fArr, i6, f18 * f21 * fHypot, f9, f16);
                        i = i6 + 1;
                        f = c57280SkE2.A05 + (f19 * f17);
                        f2 = f20 * f21 * fHypot;
                    }
                    AbstractC56225RyY.A1N(fArr, i, f2, f9, f);
                    i6 += 2;
                    i9++;
                }
            }
            while (i5 < length2) {
                abstractC57330SlU8.A04(i5, fArr[i5]);
                i5++;
            }
        } else {
            int iA01 = A01(i4);
            float fA002 = A00(iA01, i4, true);
            AbstractC57332SlW abstractC57332SlW = this.A01;
            C57309Skx c57309Skx2 = (C57309Skx) thb.A02(abstractC57332SlW.A01(iA01));
            if (c57309Skx2 != null && (abstractC57330SlU5 = c57309Skx2.A00) != null) {
                abstractC57330SlU6 = abstractC57330SlU5;
            }
            C57309Skx c57309Skx3 = (C57309Skx) thb.A02(abstractC57332SlW.A01(iA01 + 1));
            if (c57309Skx3 != null && (abstractC57330SlU4 = c57309Skx3.A00) != null) {
                abstractC57330SlU7 = abstractC57330SlU4;
            }
            int iA02 = abstractC57330SlU8.A02();
            while (i5 < iA02) {
                abstractC57330SlU8.A04(i5, AbstractC56224RyX.A01(abstractC57330SlU6.A01(i5), 1.0f - fA002, abstractC57330SlU7.A01(i5), fA002));
                i5++;
            }
        }
        return abstractC57330SlU8;
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMv(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        int i;
        float f;
        long j2 = j / 1000000;
        C58318T9k c58318T9k = T9A.A00;
        long j3 = this.A00;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        if (j3 < 0) {
            return abstractC57330SlU3;
        }
        A02(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3);
        AbstractC57330SlU abstractC57330SlU4 = this.A0C;
        C24750yX.A0F(abstractC57330SlU4);
        int i2 = 0;
        if (this.A03 != T9A.A00) {
            int i3 = (int) j3;
            float fA00 = A00(A01(i3), i3, false);
            float[] fArr = this.A06;
            C57280SkE[][] c57280SkEArr = this.A03.A00;
            float f2 = c57280SkEArr[0][0].A07;
            float f3 = c57280SkEArr[c57280SkEArr.length - 1][0].A08;
            if (fA00 < f2) {
                fA00 = f2;
            }
            if (fA00 <= f3) {
                f3 = fA00;
            }
            int length = fArr.length;
            boolean z = false;
            for (C57280SkE[] c57280SkEArr2 : c57280SkEArr) {
                int i4 = 0;
                int i5 = 0;
                while (i4 < length - 1) {
                    C57280SkE c57280SkE = c57280SkEArr2[i5];
                    if (f3 <= c57280SkE.A08) {
                        if (c57280SkE.A0G) {
                            fArr[i4] = c57280SkE.A04;
                            i = i4 + 1;
                            f = c57280SkE.A05;
                        } else {
                            c57280SkE.A00(f3);
                            float f4 = c57280SkE.A02 * c57280SkE.A09;
                            float f5 = (-c57280SkE.A03) * c57280SkE.A0A;
                            float fHypot = c57280SkE.A01 / ((float) Math.hypot(f4, f5));
                            float f6 = c57280SkE.A0B;
                            fArr[i4] = f4 * f6 * fHypot;
                            i = i4 + 1;
                            f = f5 * f6 * fHypot;
                        }
                        fArr[i] = f;
                        z = true;
                    }
                    i4 += 2;
                    i5++;
                }
                if (z) {
                    break;
                }
            }
            while (i2 < length) {
                abstractC57330SlU4.A04(i2, fArr[i2]);
                i2++;
            }
        } else {
            AbstractC57330SlU abstractC57330SlUBMk = BMk(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, (j3 - 1) * 1000000);
            AbstractC57330SlU abstractC57330SlUBMk2 = BMk(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, j3 * 1000000);
            int iA02 = abstractC57330SlUBMk.A02();
            while (i2 < iA02) {
                abstractC57330SlU4.A04(i2, (abstractC57330SlUBMk.A01(i2) - abstractC57330SlUBMk2.A01(i2)) * 1000.0f);
                i2++;
            }
        }
        return abstractC57330SlU4;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ boolean BYJ() {
        return false;
    }
}
