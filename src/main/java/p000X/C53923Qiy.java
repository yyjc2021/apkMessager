package p000X;

/* renamed from: X.Qiy */
/* loaded from: classes10.dex */
public final class C53923Qiy {
    public int A00;
    public C53997QlF A04;
    public C53997QlF A05;
    public C53997QlF A06;
    public int A03 = -1;
    public int A01 = -1;
    public int A02 = 0;

    public C53923Qiy() {
        C53997QlF c53997QlF = new C53997QlF(-1, -1);
        this.A06 = c53997QlF;
        c53997QlF.A02 = 0;
        c53997QlF.A03 = 0;
        c53997QlF.A04 = 0;
        this.A04 = c53997QlF;
        this.A05 = c53997QlF;
        this.A00 = 0;
    }

    private String A00(C53997QlF c53997QlF, int i) {
        if (i < 0) {
            return "<snip>";
        }
        if (c53997QlF == null) {
            return "\n{x}";
        }
        String strA0u = AbstractC93744aC.A0u("\n", c53997QlF);
        C53997QlF[] c53997QlFArr = c53997QlF.A09;
        int i2 = 0;
        do {
            strA0u = AbstractC10760Rg.A0Z(strA0u, A00(c53997QlFArr[i2], i - 1).replace("\n", "\n-"));
            i2++;
        } while (i2 < 4);
        return strA0u;
    }

    public static void A01(C53923Qiy c53923Qiy, C53997QlF c53997QlF) {
        if (c53997QlF == c53923Qiy.A04) {
            c53923Qiy.A04 = c53997QlF.A07;
        }
        if (c53997QlF == c53923Qiy.A05) {
            c53923Qiy.A05 = c53997QlF.A06;
        }
        C53997QlF c53997QlF2 = c53997QlF.A07;
        if (c53997QlF2 != null) {
            c53997QlF2.A06 = c53997QlF.A06;
        }
        C53997QlF c53997QlF3 = c53997QlF.A06;
        if (c53997QlF3 != null) {
            c53997QlF3.A07 = c53997QlF2;
        }
        c53997QlF.A07 = null;
        c53997QlF.A06 = null;
    }

    public void A02() {
        boolean z;
        C53997QlF[] c53997QlFArr;
        long jNanoTime = System.nanoTime();
        try {
            int i = this.A01;
            if (i != -1) {
                int i2 = i - this.A02;
                int i3 = this.A03;
                int i4 = i2 + (i3 != -1 ? 1 << (i3 << 1) : 0);
                if (this.A00 > i4) {
                    for (C53997QlF c53997QlF = this.A04; this.A00 > i4 && c53997QlF != null; c53997QlF = c53997QlF.A07) {
                        if (c53997QlF.A02() != null && c53997QlF.A04 != this.A03 && c53997QlF.A0B == 0) {
                            synchronized (c53997QlF) {
                                if (c53997QlF.A05 != null) {
                                    C53997QlF.A01(c53997QlF);
                                }
                                c53997QlF.A05 = null;
                            }
                            this.A00--;
                        }
                    }
                    do {
                        z = false;
                        for (C53997QlF c53997QlF2 = this.A04; c53997QlF2 != null; c53997QlF2 = c53997QlF2.A07) {
                            for (int i5 = 0; i5 < 4; i5++) {
                                C53997QlF c53997QlF3 = c53997QlF2.A09[i5];
                                if (c53997QlF3 != null && c53997QlF3.A0B == 0 && c53997QlF3.A02() == null) {
                                    int i6 = 0;
                                    int i7 = 0;
                                    int i8 = -1;
                                    do {
                                        c53997QlFArr = c53997QlF3.A09;
                                        if (c53997QlFArr[i6] != null) {
                                            i7++;
                                            i8 = i6;
                                        }
                                        i6++;
                                    } while (i6 < 4);
                                    if (i7 == 1) {
                                        c53997QlF2.A09[i5] = c53997QlFArr[i8];
                                        A01(this, c53997QlF3);
                                        c53997QlF3.A03();
                                    } else if (i7 == 0) {
                                        c53997QlF2.A09[i5] = null;
                                        A01(this, c53997QlF3);
                                        c53997QlF3.A03();
                                    }
                                    z = true;
                                }
                            }
                        }
                    } while (z);
                }
            }
        } finally {
            AbstractC50864Ofz.A1N(C53996QlE.A0X, jNanoTime);
        }
    }

    public void A03(C53997QlF c53997QlF) {
        int i;
        int i2;
        int i3;
        int iA05;
        C53997QlF[] c53997QlFArr;
        int i4;
        if (c53997QlF.A02() != null) {
            this.A00++;
        }
        C53997QlF c53997QlF2 = this.A06;
        while (true) {
            i = c53997QlF.A02;
            i2 = c53997QlF.A03;
            i3 = c53997QlF.A04;
            iA05 = AbstractC50865Og0.A05(i3, c53997QlF2.A04, i, i2);
            c53997QlFArr = c53997QlF2.A09;
            C53997QlF c53997QlF3 = c53997QlFArr[iA05];
            if (c53997QlF3 == null || i3 <= (i4 = c53997QlF3.A04)) {
                break;
            }
            int i5 = i3 - i4;
            if ((i >> i5) != c53997QlF3.A02 || (i2 >> i5) != c53997QlF3.A03) {
                break;
            } else {
                c53997QlF2 = c53997QlFArr[iA05];
            }
        }
        C53997QlF c53997QlF4 = c53997QlFArr[iA05];
        if (c53997QlF4 == null) {
            c53997QlFArr[iA05] = c53997QlF;
        } else {
            int i6 = c53997QlF4.A04;
            if (i3 < i6) {
                c53997QlFArr[iA05] = c53997QlF;
                c53997QlF.A09[AbstractC50865Og0.A05(c53997QlF4.A04, i3, c53997QlF4.A02, c53997QlF4.A03)] = c53997QlF4;
            } else if (i6 == i3 && c53997QlF4.A02 == i && c53997QlF4.A03 == i2) {
                A01(this, c53997QlF4);
                System.arraycopy(c53997QlF4.A09, 0, c53997QlF.A09, 0, 4);
                c53997QlFArr[iA05] = c53997QlF;
                if (c53997QlF4.A02() != null) {
                    this.A00--;
                }
                c53997QlF4.A03();
            } else {
                int i7 = i3 - i6;
                int i8 = i >> i7;
                int i9 = i2 >> i7;
                int i10 = c53997QlF4.A02;
                int i11 = c53997QlF4.A03;
                while (true) {
                    if (i8 == i10 && i9 == i11) {
                        break;
                    }
                    i8 >>= 1;
                    i9 >>= 1;
                    i10 >>= 1;
                    i11 >>= 1;
                    i6--;
                }
                C53997QlF c53997QlF5 = new C53997QlF(-1, -1);
                c53997QlF5.A02 = i8;
                c53997QlF5.A03 = i9;
                c53997QlF5.A04 = i6;
                c53997QlFArr[iA05] = c53997QlF5;
                C53997QlF[] c53997QlFArr2 = c53997QlF5.A09;
                c53997QlFArr2[AbstractC50865Og0.A05(c53997QlF4.A04, i6, c53997QlF4.A02, c53997QlF4.A03)] = c53997QlF4;
                c53997QlFArr2[AbstractC50865Og0.A05(c53997QlF.A04, i6, c53997QlF.A02, c53997QlF.A03)] = c53997QlF;
                A01(this, c53997QlF5);
                C53997QlF c53997QlF6 = this.A05;
                c53997QlF6.A07 = c53997QlF5;
                c53997QlF5.A06 = c53997QlF6;
                this.A05 = c53997QlF5;
            }
        }
        A01(this, c53997QlF);
        C53997QlF c53997QlF7 = this.A05;
        c53997QlF7.A07 = c53997QlF;
        c53997QlF.A06 = c53997QlF7;
        this.A05 = c53997QlF;
        A02();
    }

    public String toString() {
        return AbstractC10760Rg.A0Z(A00(this.A06, 10), "\n");
    }
}
