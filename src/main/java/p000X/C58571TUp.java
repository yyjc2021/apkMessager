package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function0;

/* renamed from: X.TUp */
/* loaded from: classes11.dex */
public final class C58571TUp {
    public Object A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final C58437TFk A04;
    public final C207809tb A05;
    public final Function0 A06;
    public final THB A07;
    public final C56376S3v A08;
    public final C57317SlG A09;

    public C58571TUp(THB thb) {
        this.A07 = thb;
        this.A04 = new C58437TFk();
        this.A05 = new C207809tb();
        this.A08 = new C56376S3v(16);
        this.A06 = new C56252Rz4(this, 20);
        C57317SlG c57317SlG = new C57317SlG();
        c57317SlG.A01 = 0.0f;
        c57317SlG.A03 = 0.0f;
        c57317SlG.A02 = 0.0f;
        c57317SlG.A00 = 0.0f;
        this.A09 = c57317SlG;
    }

    public static final long A00(S7C s7c, long j) {
        InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
        if (interfaceC60142UAi != null) {
            C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
            C58725Tbc.A00(c58725Tbc);
            float[] fArr = c58725Tbc.A0J;
            int iA00 = AbstractC201789ht.A00(fArr);
            if (iA00 != 3) {
                if ((iA00 & 2) == 0) {
                    return 9223372034707292159L;
                }
                return AbstractC57428Sn7.A00(TST.A00(fArr, AbstractC56226RyZ.A0T((int) (j >> 32), (int) (j & KeyPairVersion.UINT32MAX))));
            }
        }
        return j;
    }

    private final void A01(C58734Tbl c58734Tbl) {
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            A03(c58734Tbl2, false);
            A01(c58734Tbl2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C58734Tbl c58734Tbl) {
        long jA00;
        long jA002;
        S7C s7c = c58734Tbl.A0a.A09;
        long jA003 = A00(s7c, 0L);
        if (!AnonymousClass001.A1O((jA003 > 9223372034707292159L ? 1 : (jA003 == 9223372034707292159L ? 0 : -1)))) {
            jA00 = C58542TMw.A00(jA003, s7c.A01);
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            if (c58734TblA0F != null) {
                if (!(!AnonymousClass001.A1O((c58734TblA0F.A04 > 9223372034707292159L ? 1 : (c58734TblA0F.A04 == 9223372034707292159L ? 0 : -1))))) {
                    A02(c58734TblA0F);
                }
                long j = c58734TblA0F.A04;
                if (!AnonymousClass001.A1O((j > 9223372034707292159L ? 1 : (j == 9223372034707292159L ? 0 : -1)))) {
                    if (c58734TblA0F.A0R) {
                        TV7 tv7 = c58734TblA0F.A0a;
                        S7C s7c2 = tv7.A09;
                        jA002 = 0;
                        S7C s7c3 = tv7.A05;
                        while (true) {
                            if (s7c3 == null || s7c3 == s7c2) {
                                break;
                            }
                            long jA004 = A00(s7c3, jA002);
                            if (jA004 == 9223372034707292159L) {
                                jA002 = 9223372034707292159L;
                                break;
                            } else {
                                jA002 = C58542TMw.A00(jA004, s7c3.A01);
                                s7c3 = s7c3.A08;
                            }
                        }
                        c58734TblA0F.A05 = jA002;
                        c58734TblA0F.A0R = false;
                    } else {
                        jA002 = c58734TblA0F.A05;
                    }
                    if (!AnonymousClass001.A1O((jA002 > 9223372034707292159L ? 1 : (jA002 == 9223372034707292159L ? 0 : -1)))) {
                        jA00 = C58542TMw.A00(C58542TMw.A00(j, jA002), jA00);
                    }
                } else {
                    jA00 = 9223372034707292159L;
                }
            }
        }
        c58734Tbl.A04 = jA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(C58734Tbl c58734Tbl, boolean z) {
        TV7 tv7 = c58734Tbl.A0a;
        C56445S6u c56445S6u = c58734Tbl.A0Y.A06;
        int iA0T = c56445S6u.A0T();
        int iA0S = c56445S6u.A0S();
        C57317SlG c57317SlG = this.A09;
        float f = iA0T;
        float f2 = iA0S;
        float f3 = 0.0f;
        c57317SlG.A01 = 0.0f;
        float f4 = 0.0f;
        c57317SlG.A03 = 0.0f;
        c57317SlG.A02 = f;
        c57317SlG.A00 = f2;
        for (S7C s7c = tv7.A09; s7c != null; s7c = s7c.A08) {
            InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
            if (interfaceC60142UAi != null) {
                C58725Tbc c58725Tbc = (C58725Tbc) interfaceC60142UAi;
                C58725Tbc.A00(c58725Tbc);
                float[] fArr = c58725Tbc.A0J;
                if (!AbstractC57396Sma.A00(fArr)) {
                    TST.A01(c57317SlG, fArr);
                }
            }
            long j = s7c.A01;
            long jA0S = AbstractC56226RyZ.A0S((int) (j >> 32), (int) (j & KeyPairVersion.UINT32MAX));
            float fA01 = AbstractC36439HSu.A01(jA0S);
            float fA04 = AbstractC56224RyX.A04(jA0S, KeyPairVersion.UINT32MAX);
            f4 = c57317SlG.A01 + fA01;
            c57317SlG.A01 = f4;
            f3 = c57317SlG.A03 + fA04;
            c57317SlG.A03 = f3;
            f = c57317SlG.A02 + fA01;
            c57317SlG.A02 = f;
            f2 = c57317SlG.A00 + fA04;
            c57317SlG.A00 = f2;
        }
        int i = (int) f4;
        int i2 = (int) f3;
        int i3 = (int) f;
        int i4 = (int) f2;
        int i5 = c58734Tbl.A02;
        if (z) {
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            this.A04.A00(i5, i, i2, tv7.A09(1024), tv7.A09(16), i3, i4, c58734TblA0F == null ? c58734TblA0F.A02 : -1);
        } else {
            C58437TFk c58437TFk = this.A04;
            int i6 = i5 & 67108863;
            long[] jArr = c58437TFk.A01;
            int i7 = c58437TFk.A00;
            for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
                int i9 = i8 + 2;
                long j2 = jArr[i9];
                if ((((int) j2) & 67108863) == i6) {
                    jArr[i8] = (i << 32) | (i2 & KeyPairVersion.UINT32MAX);
                    jArr[i8 + 1] = AbstractC56225RyY.A0P(i3, i4);
                    jArr[i9] = 2305843009213693952L | j2;
                    break;
                }
            }
            C58734Tbl c58734TblA0F2 = c58734Tbl.A0F();
            this.A04.A00(i5, i, i2, tv7.A09(1024), tv7.A09(16), i3, i4, c58734TblA0F2 == null ? c58734TblA0F2.A02 : -1);
        }
        this.A01 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04() {
        int length;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.A01) {
            this.A01 = false;
            C56376S3v c56376S3v = this.A08;
            Object[] objArr = c56376S3v.A01;
            int i2 = c56376S3v.A00;
            for (int i3 = 0; i3 < i2; i3++) {
                ((Function0) objArr[i3]).invoke();
            }
            C58437TFk c58437TFk = this.A04;
            long[] jArr = c58437TFk.A01;
            int i4 = c58437TFk.A00;
            int i5 = 0;
            while (true) {
                length = jArr.length - 2;
                if (i5 >= length || i5 >= i4) {
                    break;
                } else {
                    i5 += 3;
                }
            }
            long[] jArr2 = this.A05.A04.A03;
            int length2 = jArr2.length - 2;
            int i6 = 0;
            if (length2 >= 0) {
                do {
                    if ((AbstractC56224RyX.A0M(jArr2[i6]) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i6, length2);
                        for (int i7 = 0; i7 < iA09; i7++) {
                        }
                        if (iA09 != 8) {
                            break;
                        }
                        i = i6;
                        i6++;
                    }
                } while (i != length2);
            }
            for (int i8 = 0; i8 < length && i8 < i4; i8 += 3) {
                int i9 = i8 + 2;
                jArr[i9] = jArr[i9] & (-2305843009213693953L);
            }
        }
        if (this.A02) {
            this.A02 = false;
        }
        if (this.A03) {
            this.A03 = false;
            C58437TFk c58437TFk2 = this.A04;
            long[] jArr3 = c58437TFk2.A01;
            int i10 = c58437TFk2.A00;
            long[] jArr4 = c58437TFk2.A02;
            int i11 = 0;
            for (int i12 = 0; i12 < jArr3.length - 2 && i11 < jArr4.length - 2 && i12 < i10; i12 += 3) {
                if (jArr3[i12 + 2] != 2305843009213693951L) {
                    jArr4[i11] = jArr3[i12];
                    jArr4[i11 + 1] = jArr3[i12 + 1];
                    jArr4[i11 + 2] = jArr3[i12 + 2];
                    i11 += 3;
                }
            }
            c58437TFk2.A00 = i11;
            c58437TFk2.A01 = jArr4;
            c58437TFk2.A02 = jArr3;
        }
        C207809tb c207809tb = this.A05;
        if (-1 > jCurrentTimeMillis) {
            return;
        }
        long[] jArr5 = c207809tb.A04.A03;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j = jArr5[i13];
            if ((((j ^ (-1)) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA092 = AbstractC56224RyX.A09(i13, length3);
                for (int i14 = 0; i14 < iA092; i14++) {
                }
                if (iA092 != 8) {
                    return;
                }
            }
            if (i13 == length3) {
                return;
            } else {
                i13++;
            }
        }
    }

    public final void A05(C58734Tbl c58734Tbl) {
        this.A01 = true;
        C58437TFk c58437TFk = this.A04;
        int i = c58734Tbl.A02 & 67108863;
        long[] jArr = c58437TFk.A01;
        int i2 = c58437TFk.A00;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            long j = jArr[i4];
            if ((((int) j) & 67108863) == i) {
                jArr[i4] = j | 2305843009213693952L;
                break;
            }
            i3 += 3;
        }
        if (this.A00 == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(-1L, 16 + jCurrentTimeMillis) - jCurrentTimeMillis;
            final Function0 function0 = this.A06;
            Runnable runnable = new Runnable() { // from class: X.Tsv
                public static final String __redex_internal_original_name = "Actual_androidKt$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            };
            AbstractC57757Suf.A00.postDelayed(runnable, jMax);
            this.A00 = runnable;
        }
    }

    public final void A06(C58734Tbl c58734Tbl) {
        TV7 tv7 = c58734Tbl.A0a;
        S7C s7c = tv7.A09;
        long jA00 = 0;
        S7C s7c2 = tv7.A05;
        while (true) {
            if (s7c2 == null || s7c2 == s7c) {
                break;
            }
            long jA002 = A00(s7c2, jA00);
            if (jA002 == 9223372034707292159L) {
                jA00 = 9223372034707292159L;
                break;
            } else {
                jA00 = C58542TMw.A00(jA002, s7c2.A01);
                s7c2 = s7c2.A08;
            }
        }
        if (!(!AnonymousClass001.A1O((jA00 > 9223372034707292159L ? 1 : (jA00 == 9223372034707292159L ? 0 : -1))))) {
            A01(c58734Tbl);
            return;
        }
        c58734Tbl.A05 = jA00;
        c58734Tbl.A0R = false;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A08((C58734Tbl) objArr[i2], false);
        }
        A05(c58734Tbl);
    }

    public final void A07(C58734Tbl c58734Tbl) {
        C58437TFk c58437TFk = this.A04;
        int i = c58734Tbl.A02 & 67108863;
        long[] jArr = c58437TFk.A01;
        int i2 = c58437TFk.A00;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            if ((((int) jArr[i4]) & 67108863) == i) {
                jArr[i3] = -1;
                jArr[i3 + 1] = -1;
                jArr[i4] = 2305843009213693951L;
                break;
            }
            i3 += 3;
        }
        this.A01 = true;
        this.A03 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08(C58734Tbl c58734Tbl, boolean z) {
        C56445S6u c56445S6u = c58734Tbl.A0Y.A06;
        int iA0T = c56445S6u.A0T();
        int iA0S = c56445S6u.A0S();
        long j = c58734Tbl.A04;
        long j2 = c58734Tbl.A03;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & KeyPairVersion.UINT32MAX);
        A02(c58734Tbl);
        long j3 = c58734Tbl.A04;
        if (!(!AnonymousClass001.A1O((j3 > 9223372034707292159L ? 1 : (j3 == 9223372034707292159L ? 0 : -1))))) {
            A03(c58734Tbl, z);
            return;
        }
        c58734Tbl.A03 = (iA0T << 32) | (KeyPairVersion.UINT32MAX & iA0S);
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & KeyPairVersion.UINT32MAX);
        int i5 = i3 + iA0T;
        int i6 = i4 + iA0S;
        if (!z && j3 == j && i == iA0T && i2 == iA0S) {
            return;
        }
        int i7 = c58734Tbl.A02;
        if (z) {
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            if (c58734TblA0F == null) {
            }
            C58437TFk c58437TFk = this.A04;
            TV7 tv7 = c58734Tbl.A0a;
            c58437TFk.A00(i7, i3, i4, tv7.A09(1024), tv7.A09(16), i5, i6, i);
        } else {
            C58437TFk c58437TFk2 = this.A04;
            int i8 = i7 & 67108863;
            long[] jArr = c58437TFk2.A01;
            int i9 = c58437TFk2.A00;
            int i10 = 0;
            while (true) {
                int length = jArr.length;
                int i11 = length - 2;
                if (i10 >= i11 || i10 >= i9) {
                    break;
                }
                int i12 = i10 + 2;
                long j4 = jArr[i12];
                if ((((int) j4) & 67108863) == i8) {
                    long j5 = jArr[i10];
                    jArr[i10] = AbstractC56225RyY.A0Q(i3, i4);
                    jArr[i10 + 1] = AbstractC56225RyY.A0P(i5, i6);
                    jArr[i12] = 2305843009213693952L | j4;
                    int i13 = i3 - ((int) (j5 >> 32));
                    int i14 = i4 - ((int) j5);
                    boolean zA1N = AnonymousClass001.A1N(i13);
                    if (i14 != 0 || zA1N) {
                        long[] jArr2 = c58437TFk2.A02;
                        jArr2[0] = ((-4503599560261633L) & j4) | ((67108863 & (i10 + 3)) << 26);
                        int i15 = 1;
                        do {
                            i15--;
                            long j6 = jArr2[i15];
                            int i16 = ((int) j6) & 67108863;
                            int i17 = ((int) (j6 >> 26)) & 67108863;
                            int i18 = ((int) (j6 >> 52)) & 511;
                            int i19 = i18 + i17;
                            if (i18 == 511) {
                                i19 = length;
                            }
                            if (i17 < 0) {
                                break;
                            }
                            while (i17 < i11 && i17 < i19) {
                                long j7 = jArr[i17 + 2];
                                if ((((int) (j7 >> 26)) & 67108863) == i16) {
                                    long j8 = jArr[i17];
                                    int i20 = i17 + 1;
                                    long j9 = jArr[i20];
                                    jArr[i17] = AbstractC56225RyY.A0Q(((int) (j8 >> 32)) + i13, ((int) j8) + i14);
                                    jArr[i20] = AbstractC56225RyY.A0Q(((int) (j9 >> 32)) + i13, ((int) j9) + i14);
                                    jArr[i17 + 2] = 2305843009213693952L | j7;
                                    if ((((int) (j7 >> 52)) & 511) > 0) {
                                        jArr2[i15] = (j7 & (-4503599560261633L)) | (((i17 + 3) & 67108863) << 26);
                                        i15++;
                                    }
                                }
                                i17 += 3;
                            }
                        } while (i15 > 0);
                    }
                } else {
                    i10 += 3;
                }
            }
            C58734Tbl c58734TblA0F2 = c58734Tbl.A0F();
            int i21 = c58734TblA0F2 == null ? c58734TblA0F2.A02 : -1;
            C58437TFk c58437TFk3 = this.A04;
            TV7 tv72 = c58734Tbl.A0a;
            c58437TFk3.A00(i7, i3, i4, tv72.A09(1024), tv72.A09(16), i5, i6, i21);
        }
        this.A01 = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C58571TUp() {
        C56373S3s c56373S3s = AbstractC57733SuH.A00;
        C24750yX.A0K(c56373S3s, AbstractC165597oP.A00(653));
        this(c56373S3s);
    }
}
