package p000X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.4Mv */
/* loaded from: classes3.dex */
public class C91044Mv {
    public float A01;
    public float A02;
    public float A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0C;
    public int A0M;
    public int A0N;
    public int A0P;
    public int A0R;
    public int A0S;
    public int A0V;
    public int A0W;
    public int A0X;
    public C84293vw A0Z;
    public C84293vw A0a;
    public C84293vw A0b;
    public C84293vw A0c;
    public C84293vw A0d;
    public C84293vw A0e;
    public C84293vw A0f;
    public C84293vw A0g;
    public C91044Mv A0h;
    public C4OK A0i;
    public C4OK A0j;
    public Object A0m;
    public String A0n;
    public ArrayList A0o;
    public float[] A0v;
    public C84293vw[] A0y;
    public C91044Mv[] A0z;
    public C91044Mv[] A10;
    public Integer[] A11;
    public boolean[] A13;
    public boolean A0u = false;
    public C4OL A0k = null;
    public C4OJ A0l = null;
    public boolean[] A12 = {true, true};
    public boolean A0r = true;
    public int A0T = -1;
    public int A0B = -1;
    public C84283vv A0Y = new C84283vv(this);
    public boolean A14 = false;
    public boolean A0s = false;
    public boolean A0q = false;
    public boolean A0t = false;
    public int A0D = -1;
    public int A0Q = -1;
    public int A0U = 0;
    public int A0H = 0;
    public int A0G = 0;
    public int[] A0x = new int[2];
    public int A0L = 0;
    public int A0J = 0;
    public float A04 = 1.0f;
    public int A0K = 0;
    public int A0I = 0;
    public float A03 = 1.0f;
    public int A0O = -1;
    public float A05 = 1.0f;
    public int[] A0w = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float A00 = Float.NaN;
    public boolean A0p = false;
    public int A0E = 0;
    public int A0F = 0;

    public C91044Mv() {
        C84293vw c84293vw = new C84293vw(this, C0RG.A01);
        this.A0e = c84293vw;
        C84293vw c84293vw2 = new C84293vw(this, C0RG.A0C);
        this.A0g = c84293vw2;
        C84293vw c84293vw3 = new C84293vw(this, C0RG.A0N);
        this.A0f = c84293vw3;
        C84293vw c84293vw4 = new C84293vw(this, C0RG.A0Y);
        this.A0a = c84293vw4;
        C84293vw c84293vw5 = new C84293vw(this, C0RG.A0j);
        this.A0Z = c84293vw5;
        this.A0c = new C84293vw(this, C0RG.A15);
        this.A0d = new C84293vw(this, C0RG.A1G);
        C84293vw c84293vw6 = new C84293vw(this, C0RG.A0u);
        this.A0b = c84293vw6;
        this.A0y = new C84293vw[]{c84293vw, c84293vw3, c84293vw2, c84293vw4, c84293vw5, c84293vw6};
        this.A0o = new ArrayList();
        this.A13 = new boolean[2];
        Integer num = C0RG.A00;
        this.A11 = new Integer[]{num, num};
        this.A0h = null;
        this.A0S = 0;
        this.A0A = 0;
        this.A01 = 0.0f;
        this.A09 = -1;
        this.A0V = 0;
        this.A0W = 0;
        this.A08 = 0;
        this.A02 = 0.5f;
        this.A06 = 0.5f;
        this.A0R = 0;
        this.A0n = null;
        this.A0C = 0;
        this.A0P = 0;
        this.A0v = new float[]{-1.0f, -1.0f};
        this.A0z = new C91044Mv[]{null, null};
        this.A10 = new C91044Mv[]{null, null};
        this.A07 = -1;
        this.A0X = -1;
        ArrayList arrayList = this.A0o;
        arrayList.add(this.A0e);
        arrayList.add(this.A0g);
        arrayList.add(this.A0f);
        arrayList.add(this.A0a);
        arrayList.add(this.A0c);
        arrayList.add(this.A0d);
        arrayList.add(this.A0b);
        arrayList.add(this.A0Z);
    }

    public static C84343w1 A03(C84333w0 c84333w0, C91044Mv c91044Mv, Integer num) {
        return c84333w0.A09(c91044Mv.A0A(num));
    }

    /* JADX WARN: Code restructure failed: missing block: B:434:0x0170, code lost:
    
        if ((r5 instanceof p000X.C125635vj) != false) goto L435;
     */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x021c A[PHI: r4 r17 r18 r19 r20 r32
      0x021c: PHI (r4v51 int) = (r4v52 int), (r4v58 int), (r4v62 int), (r4v64 int) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x021c: PHI (r17v7 int) = (r17v8 int), (r17v9 int), (r17v12 int), (r17v15 int) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x021c: PHI (r18v8 boolean) = (r18v9 boolean), (r18v12 boolean), (r18v15 boolean), (r18v17 boolean) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x021c: PHI (r19v8 boolean) = (r19v9 boolean), (r19v12 boolean), (r19v15 boolean), (r19v17 boolean) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x021c: PHI (r20v7 boolean) = (r20v9 boolean), (r20v11 boolean), (r20v13 boolean), (r20v15 boolean) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x021c: PHI (r32v7 int) = (r32v8 int), (r32v10 int), (r32v12 int), (r32v17 int) binds: [B:481:0x021a, B:474:0x01f7, B:460:0x01bc, B:442:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:517:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0292 A[PHI: r8 r9
      0x0292: PHI (r8v6 int) = (r8v5 int), (r8v14 int) binds: [B:518:0x0290, B:516:0x028b] A[DONT_GENERATE, DONT_INLINE]
      0x0292: PHI (r9v2 int) = (r9v1 int), (r9v3 int) binds: [B:518:0x0290, B:516:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x02f4 A[PHI: r4 r17 r18 r19 r20 r32
      0x02f4: PHI (r4v34 int) = (r4v51 int), (r4v51 int), (r4v52 int) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x02f4: PHI (r17v4 int) = (r17v7 int), (r17v7 int), (r17v8 int) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x02f4: PHI (r18v7 boolean) = (r18v8 boolean), (r18v8 boolean), (r18v9 boolean) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x02f4: PHI (r19v5 boolean) = (r19v8 boolean), (r19v8 boolean), (r19v9 boolean) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x02f4: PHI (r20v4 boolean) = (r20v7 boolean), (r20v7 boolean), (r20v9 boolean) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]
      0x02f4: PHI (r32v3 int) = (r32v7 int), (r32v7 int), (r32v8 int) binds: [B:482:0x021c, B:483:0x021e, B:481:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:627:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:635:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(C84333w0 c84333w0, C84343w1 c84343w1, C84343w1 c84343w12, C84293vw c84293vw, C84293vw c84293vw2, Integer num, float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        C84343w1 c84343w1A03;
        C91044Mv c91044Mv;
        Integer num2;
        int i9;
        int iA02;
        C84293vw c84293vw3;
        int i10;
        boolean z14;
        boolean z15;
        boolean z16;
        int i11;
        int i12;
        boolean z17;
        int iMin;
        int i13;
        HashSet hashSet;
        int i14 = i5;
        int i15 = i7;
        int i16 = i8;
        C84343w1 c84343w1A09 = c84333w0.A09(c84293vw);
        C84343w1 c84343w1A092 = c84333w0.A09(c84293vw2);
        C84343w1 c84343w1A093 = c84333w0.A09(c84293vw.A04);
        C84343w1 c84343w1A094 = c84333w0.A09(c84293vw2.A04);
        boolean z18 = c84293vw.A04 != null;
        boolean z19 = c84293vw2.A04 != null;
        boolean z20 = this.A0b.A04 != null;
        int i17 = z18 ? 1 : 0;
        if (z19) {
            i17++;
        }
        if (z20) {
            i17++;
        }
        if (z6) {
            i14 = 3;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1 || iIntValue != 2) {
            z12 = false;
        } else {
            z12 = true;
            if (i14 == 4) {
            }
        }
        int i18 = this.A0T;
        if (i18 != -1 && z) {
            this.A0T = -1;
            i2 = i18;
            z12 = false;
        }
        int iMin2 = this.A0B;
        if (iMin2 == -1 || z) {
            iMin2 = i2;
        } else {
            this.A0B = -1;
            z12 = false;
        }
        if (this.A0R == 8) {
            iMin2 = 0;
            z12 = false;
        }
        if (z11) {
            if (z18) {
                if (!z19) {
                    c84333w0.A0E(c84343w1A09, c84343w1A093, c84293vw.A02(), 8);
                }
            } else if (!z19 && !z20) {
                c84333w0.A0D(c84343w1A09, i);
            }
        }
        if (!z12) {
            if (z5) {
                c84333w0.A0E(c84343w1A092, c84343w1A09, 0, 3);
                if (i3 > 0) {
                    c84333w0.A0F(c84343w1A092, c84343w1A09, i3, 8);
                }
                if (i4 < Integer.MAX_VALUE) {
                    c84333w0.A0G(c84343w1A092, c84343w1A09, i4, 8);
                }
            } else {
                c84333w0.A0E(c84343w1A092, c84343w1A09, iMin2, 8);
            }
            z13 = false;
        } else if (i17 == 2 || z6 || !(i14 == 1 || i14 == 0)) {
            if (i15 == -2) {
                i15 = iMin2;
            }
            if (i16 == -2) {
                i16 = iMin2;
            }
            if (iMin2 > 0 && i14 != 1) {
                iMin2 = 0;
            }
            if (i15 > 0) {
                int i19 = i15;
                c84333w0.A0F(c84343w1A092, c84343w1A09, i19, 8);
                iMin2 = Math.max(iMin2, i19);
            }
            if (i16 > 0) {
                if (!z2 || i14 != 1) {
                    c84333w0.A0G(c84343w1A092, c84343w1A09, i16, 8);
                }
                iMin2 = Math.min(iMin2, i16);
            }
            if (i14 == 1) {
                if (z2) {
                    c84333w0.A0E(c84343w1A092, c84343w1A09, iMin2, 8);
                } else {
                    c84333w0.A0E(c84343w1A092, c84343w1A09, iMin2, 5);
                    c84333w0.A0G(c84343w1A092, c84343w1A09, iMin2, 8);
                }
                i14 = 1;
                z13 = true;
            } else if (i14 == 2) {
                Integer num3 = c84293vw.A08;
                Integer num4 = C0RG.A0C;
                if (num3 == num4 || num3 == C0RG.A0Y) {
                    c84343w1A03 = A03(c84333w0, this.A0h, num4);
                    c91044Mv = this.A0h;
                    num2 = C0RG.A0Y;
                } else {
                    c84343w1A03 = A03(c84333w0, this.A0h, C0RG.A01);
                    c91044Mv = this.A0h;
                    num2 = C0RG.A0N;
                }
                C84343w1 c84343w1A032 = A03(c84333w0, c91044Mv, num2);
                C84353w2 c84353w2A07 = c84333w0.A07();
                i14 = 2;
                InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
                interfaceC93414Zb.Cjt(c84343w1A092, -1.0f);
                interfaceC93414Zb.Cjt(c84343w1A09, 1.0f);
                interfaceC93414Zb.Cjt(c84343w1A032, f2);
                interfaceC93414Zb.Cjt(c84343w1A03, -f2);
                c84333w0.A0C(c84353w2A07);
                z13 = true;
                if (z2) {
                    z13 = false;
                }
            } else {
                z13 = true;
                z4 = true;
            }
        } else {
            iMin2 = Math.max(i15, iMin2);
            if (i8 > 0) {
                iMin2 = Math.min(i16, iMin2);
            }
            c84333w0.A0E(c84343w1A092, c84343w1A09, iMin2, 8);
            z13 = false;
        }
        if (!z11 || z8) {
            i9 = 8;
            if (i17 >= 2 || !z2 || !z4) {
                return;
            }
            iA02 = 0;
            c84333w0.A0F(c84343w1A09, c84343w1, 0, 8);
            if (!z && (c84293vw3 = this.A0Z.A04) != null) {
                C91044Mv c91044Mv2 = c84293vw3.A07;
                if (c91044Mv2.A01 == 0.0f) {
                    return;
                }
                Integer[] numArr = c91044Mv2.A11;
                Integer num5 = numArr[0];
                Integer num6 = C0RG.A0C;
                if (num5 != num6 || numArr[1] != num6) {
                    return;
                }
            }
        } else {
            if (z18) {
                C84293vw c84293vw4 = c84293vw.A04;
                if (z19) {
                    C91044Mv c91044Mv3 = c84293vw4.A07;
                    C91044Mv c91044Mv4 = c84293vw2.A04.A07;
                    C91044Mv c91044Mv5 = this.A0h;
                    int i20 = 6;
                    if (z13) {
                        if (i14 == 0) {
                            if (i16 != 0 || i15 != 0) {
                                z14 = true;
                                z15 = false;
                                z16 = true;
                                i12 = 5;
                            } else if (c84343w1A093.A08 && c84343w1A094.A08) {
                                c84333w0.A0E(c84343w1A09, c84343w1A093, c84293vw.A02(), 8);
                                c84333w0.A0E(c84343w1A092, c84343w1A094, -c84293vw2.A02(), 8);
                                return;
                            } else {
                                z14 = false;
                                z15 = true;
                                z16 = false;
                                i12 = 8;
                            }
                            if (!(c91044Mv3 instanceof C125635vj)) {
                                i11 = i12;
                                i10 = 6;
                                if (c91044Mv4 instanceof C125635vj) {
                                    i10 = 6;
                                    i11 = 4;
                                }
                                if (!z16) {
                                    if (c84343w1A093 != c84343w1A094 || c91044Mv3 == c91044Mv5) {
                                        z17 = true;
                                        if (z16) {
                                        }
                                        if (this.A0R != 8 && ((hashSet = c84293vw2.A05) == null || hashSet.size() <= 0)) {
                                            return;
                                        }
                                        if (z14) {
                                            if (z2 && c84343w1A093 != c84343w1A094 && !z13 && ((c91044Mv3 instanceof C125635vj) || (c91044Mv4 instanceof C125635vj))) {
                                                i12 = 6;
                                            }
                                            c84333w0.A0F(c84343w1A09, c84343w1A093, c84293vw.A02(), i12);
                                            c84333w0.A0G(c84343w1A092, c84343w1A094, -c84293vw2.A02(), i12);
                                        }
                                        if (!z2 || !z10 || (c91044Mv3 instanceof C125635vj) || (c91044Mv4 instanceof C125635vj)) {
                                            iMin = i11;
                                            i13 = i12;
                                            if (z17) {
                                                if (z15 && (!z9 || z3)) {
                                                    if (c91044Mv3 != c91044Mv5 && c91044Mv4 != c91044Mv5) {
                                                        i20 = iMin;
                                                    }
                                                    if ((c91044Mv3 instanceof C125625vi) || (c91044Mv4 instanceof C125625vi)) {
                                                        i20 = 5;
                                                    }
                                                    if ((c91044Mv3 instanceof C125635vj) || (c91044Mv4 instanceof C125635vj)) {
                                                        i20 = 5;
                                                    }
                                                    if (z9) {
                                                        i20 = 5;
                                                    }
                                                    iMin = Math.max(i20, iMin);
                                                }
                                                if (z2) {
                                                    iMin = Math.min(i13, iMin);
                                                    if (z6 && !z9 && (c91044Mv3 == c91044Mv5 || c91044Mv4 == c91044Mv5)) {
                                                        iMin = 4;
                                                    }
                                                }
                                                c84333w0.A0E(c84343w1A09, c84343w1A093, c84293vw.A02(), iMin);
                                                c84333w0.A0E(c84343w1A092, c84343w1A094, -c84293vw2.A02(), iMin);
                                            }
                                            if (z2) {
                                                return;
                                            }
                                            int iA022 = c84343w1 == c84343w1A093 ? c84293vw.A02() : 0;
                                            if (c84343w1A093 != c84343w1) {
                                                c84333w0.A0F(c84343w1A09, c84343w1, iA022, 5);
                                            }
                                            if (!z13 || i3 != 0 || i15 != 0) {
                                                i9 = 5;
                                            } else if (i14 == 3) {
                                                c84333w0.A0F(c84343w1A092, c84343w1A09, 0, 8);
                                                i9 = 5;
                                            } else {
                                                i9 = 5;
                                                c84333w0.A0F(c84343w1A092, c84343w1A09, 0, 5);
                                            }
                                        } else {
                                            iMin = 6;
                                            i13 = 6;
                                            if (c91044Mv4 == c91044Mv5) {
                                            }
                                        }
                                    } else {
                                        z14 = false;
                                        z17 = false;
                                    }
                                    if (!z13 && !z7 && !z9 && c84343w1A093 == c84343w1 && c84343w1A094 == c84343w12) {
                                        z2 = false;
                                        i10 = 8;
                                        i12 = 8;
                                        z17 = false;
                                    }
                                    c84333w0.A0H(c84343w1A09, c84343w1A093, c84343w1A094, c84343w1A092, f, c84293vw.A02(), c84293vw2.A02(), i10);
                                    if (this.A0R != 8) {
                                    }
                                    if (z14) {
                                    }
                                    if (z2) {
                                        iMin = i11;
                                        i13 = i12;
                                        if (z17) {
                                        }
                                        if (z2) {
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i14 != 2) {
                                if (i14 == 1) {
                                    z16 = true;
                                    z15 = false;
                                    i10 = 6;
                                    z14 = true;
                                    i11 = 4;
                                } else if (i14 != 3) {
                                    z16 = false;
                                    z15 = false;
                                    i10 = 6;
                                    z14 = false;
                                    i11 = 4;
                                    i12 = 5;
                                    if (!z16) {
                                    }
                                } else if (this.A0O == -1) {
                                    z16 = true;
                                    z15 = true;
                                    if (z9) {
                                        i10 = 4;
                                        if (z2) {
                                            i10 = 5;
                                        }
                                    } else {
                                        i10 = 8;
                                    }
                                    z14 = true;
                                    i11 = 5;
                                } else {
                                    if (z6) {
                                        if (i6 != 2) {
                                            i12 = 8;
                                            i11 = 5;
                                            if (i6 == 1) {
                                                i12 = 5;
                                                i11 = 4;
                                            }
                                            z16 = true;
                                            z15 = true;
                                            i10 = 6;
                                            z14 = true;
                                        }
                                    } else if (i16 > 0) {
                                        z16 = true;
                                        z15 = true;
                                    } else if (i16 != 0 || i15 != 0) {
                                        z16 = true;
                                        z15 = true;
                                        i10 = 6;
                                        z14 = true;
                                        i11 = 4;
                                        i12 = 5;
                                        if (!z16) {
                                        }
                                    } else if (!z9) {
                                        z16 = true;
                                        z15 = true;
                                        i10 = 6;
                                        z14 = true;
                                        i11 = 8;
                                        i12 = 5;
                                        if (!z16) {
                                        }
                                    } else if (c91044Mv3 != c91044Mv5) {
                                        i12 = c91044Mv4 == c91044Mv5 ? 5 : 4;
                                        z16 = true;
                                        z15 = true;
                                        i10 = 6;
                                        z14 = true;
                                        i11 = 4;
                                    }
                                    if (c84343w1A093 != c84343w1A094) {
                                        z17 = true;
                                        if (z16) {
                                            if (!z13) {
                                                z2 = false;
                                                i10 = 8;
                                                i12 = 8;
                                                z17 = false;
                                            }
                                            c84333w0.A0H(c84343w1A09, c84343w1A093, c84343w1A094, c84343w1A092, f, c84293vw.A02(), c84293vw2.A02(), i10);
                                        }
                                        if (this.A0R != 8) {
                                        }
                                        if (z14) {
                                        }
                                        if (z2) {
                                        }
                                    }
                                }
                                i12 = 8;
                                if (c84343w1A093 != c84343w1A094) {
                                }
                            } else if (!(c91044Mv3 instanceof C125635vj)) {
                                z16 = true;
                                z15 = false;
                            }
                            i10 = 6;
                            z14 = true;
                            i11 = 5;
                            i12 = 5;
                            if (!z16) {
                            }
                        }
                    } else if (c84343w1A093.A08 && c84343w1A094.A08) {
                        c84333w0.A0H(c84343w1A09, c84343w1A093, c84343w1A094, c84343w1A092, f, c84293vw.A02(), c84293vw2.A02(), 8);
                        if (z2 && z4) {
                            int iA023 = c84293vw2.A04 != null ? c84293vw2.A02() : 0;
                            if (c84343w1A094 != c84343w12) {
                                c84333w0.A0F(c84343w12, c84343w1A092, iA023, 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    z16 = true;
                    z15 = false;
                    i10 = 6;
                    z14 = true;
                    i11 = 4;
                    i12 = 5;
                    if (!z16) {
                    }
                } else {
                    C91044Mv c91044Mv6 = c84293vw4.A07;
                    if (!z2) {
                        return;
                    }
                    i9 = 8;
                    if (!(c91044Mv6 instanceof C125635vj)) {
                    }
                }
                if (z4) {
                    return;
                }
                iA02 = c84293vw2.A04 != null ? c84293vw2.A02() : 0;
                if (c84343w1A094 == c84343w12) {
                    return;
                }
            } else if (z19) {
                c84333w0.A0E(c84343w1A092, c84343w1A094, -c84293vw2.A02(), 8);
                if (!z2) {
                    return;
                } else {
                    c84333w0.A0F(c84343w1A09, c84343w1, 0, 5);
                }
            }
            i9 = 5;
            if (!z2) {
                return;
            }
            if (z4) {
            }
        }
        c84333w0.A0F(c84343w12, c84343w1A092, iA02, i9);
    }

    public static void A05(C84333w0 c84333w0, C84293vw c84293vw, C84293vw c84293vw2, C91044Mv c91044Mv, Integer num, Integer num2) {
        C91044Mv c91044Mv2 = c84293vw2.A07;
        float radians = (float) Math.toRadians(c91044Mv.A00 + 90.0f);
        int iA02 = c84293vw.A02();
        C84343w1 c84343w1A03 = A03(c84333w0, c91044Mv, num2);
        C84343w1 c84343w1A032 = A03(c84333w0, c91044Mv, num);
        Integer num3 = C0RG.A0N;
        C84343w1 c84343w1A033 = A03(c84333w0, c91044Mv, num3);
        Integer num4 = C0RG.A0Y;
        C84343w1 c84343w1A034 = A03(c84333w0, c91044Mv, num4);
        C84343w1 c84343w1A035 = A03(c84333w0, c91044Mv2, num2);
        C84343w1 c84343w1A036 = A03(c84333w0, c91044Mv2, num);
        C84343w1 c84343w1A037 = A03(c84333w0, c91044Mv2, num3);
        C84343w1 c84343w1A038 = A03(c84333w0, c91044Mv2, num4);
        C84353w2 c84353w2A07 = c84333w0.A07();
        double d = radians;
        double d2 = iA02;
        float fSin = (float) (Math.sin(d) * d2);
        InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
        interfaceC93414Zb.Cjt(c84343w1A036, 0.5f);
        interfaceC93414Zb.Cjt(c84343w1A038, 0.5f);
        interfaceC93414Zb.Cjt(c84343w1A032, -0.5f);
        interfaceC93414Zb.Cjt(c84343w1A034, -0.5f);
        c84353w2A07.A00 = -fSin;
        c84333w0.A0C(c84353w2A07);
        C84353w2 c84353w2A072 = c84333w0.A07();
        float fCos = (float) (Math.cos(d) * d2);
        InterfaceC93414Zb interfaceC93414Zb2 = c84353w2A072.A01;
        interfaceC93414Zb2.Cjt(c84343w1A035, 0.5f);
        interfaceC93414Zb2.Cjt(c84343w1A037, 0.5f);
        interfaceC93414Zb2.Cjt(c84343w1A03, -0.5f);
        interfaceC93414Zb2.Cjt(c84343w1A033, -0.5f);
        c84353w2A072.A00 = -fCos;
        c84333w0.A0C(c84353w2A072);
        c91044Mv.A14 = false;
        c91044Mv.A0s = false;
    }

    public int A06() {
        if (this.A0R == 8) {
            return 0;
        }
        return this.A0A;
    }

    public int A07() {
        if (this.A0R == 8) {
            return 0;
        }
        return this.A0S;
    }

    public int A08() {
        C91044Mv c91044Mv = this.A0h;
        return (c91044Mv == null || !(c91044Mv instanceof C84273vu)) ? this.A0V : ((C84273vu) c91044Mv).A02 + this.A0V;
    }

    public int A09() {
        C91044Mv c91044Mv = this.A0h;
        return (c91044Mv == null || !(c91044Mv instanceof C84273vu)) ? this.A0W : ((C84273vu) c91044Mv).A03 + this.A0W;
    }

    public C84293vw A0A(Integer num) {
        switch (num.intValue()) {
            case 1:
                return this.A0e;
            case 2:
                return this.A0g;
            case 3:
                return this.A0f;
            case 4:
                return this.A0a;
            case 5:
                return this.A0Z;
            default:
                return this.A0b;
        }
    }

    public void A0B() {
        if (this.A0k == null) {
            C4OL c4ol = new C4OL(this);
            c4ol.A04.A06 = C0RG.A0N;
            c4ol.A03.A06 = C0RG.A0Y;
            c4ol.A01 = 0;
            this.A0k = c4ol;
        }
        if (this.A0l == null) {
            C4OJ c4oj = new C4OJ(this);
            C4Vn c4Vn = new C4Vn(c4oj);
            c4oj.A00 = c4Vn;
            c4oj.A01 = null;
            c4oj.A04.A06 = C0RG.A0j;
            c4oj.A03.A06 = C0RG.A0u;
            c4Vn.A06 = C0RG.A15;
            ((AbstractC92694Vo) c4oj).A01 = 1;
            this.A0l = c4oj;
        }
    }

    public void A0C() {
        this.A0e.A03();
        this.A0g.A03();
        this.A0f.A03();
        this.A0a.A03();
        this.A0Z.A03();
        this.A0c.A03();
        this.A0d.A03();
        this.A0b.A03();
        this.A0h = null;
        this.A00 = Float.NaN;
        this.A0S = 0;
        this.A0A = 0;
        this.A01 = 0.0f;
        this.A09 = -1;
        this.A0V = 0;
        this.A0W = 0;
        this.A08 = 0;
        this.A0N = 0;
        this.A0M = 0;
        this.A02 = 0.5f;
        this.A06 = 0.5f;
        Integer[] numArr = this.A11;
        Integer num = C0RG.A00;
        numArr[0] = num;
        numArr[1] = num;
        this.A0m = null;
        this.A0R = 0;
        this.A0C = 0;
        this.A0P = 0;
        float[] fArr = this.A0v;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.A0D = -1;
        this.A0Q = -1;
        int[] iArr = this.A0w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.A0H = 0;
        this.A0G = 0;
        this.A04 = 1.0f;
        this.A03 = 1.0f;
        this.A0J = Integer.MAX_VALUE;
        this.A0I = Integer.MAX_VALUE;
        this.A0L = 0;
        this.A0K = 0;
        this.A0O = -1;
        this.A05 = 1.0f;
        boolean[] zArr = this.A12;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.A13;
        zArr2[0] = false;
        zArr2[1] = false;
        this.A0r = true;
        int[] iArr2 = this.A0x;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.A0T = -1;
        this.A0B = -1;
    }

    public void A0D() {
        this.A14 = false;
        this.A0s = false;
        this.A0q = false;
        this.A0t = false;
        ArrayList arrayList = this.A0o;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C84293vw c84293vw = (C84293vw) arrayList.get(i);
            c84293vw.A06 = false;
            c84293vw.A00 = 0;
        }
    }

    public void A0E(int i) {
        this.A0A = i;
        int i2 = this.A0M;
        if (i < i2) {
            this.A0A = i2;
        }
    }

    public void A0F(int i) {
        this.A0S = i;
        int i2 = this.A0N;
        if (i < i2) {
            this.A0S = i2;
        }
    }

    public void A0G(int i, int i2) {
        if (this.A14) {
            return;
        }
        C84293vw c84293vw = this.A0e;
        c84293vw.A00 = i;
        c84293vw.A06 = true;
        C84293vw c84293vw2 = this.A0f;
        c84293vw2.A00 = i2;
        c84293vw2.A06 = true;
        this.A0V = i;
        this.A0S = i2 - i;
        this.A14 = true;
    }

    public void A0H(int i, int i2) {
        if (this.A0s) {
            return;
        }
        C84293vw c84293vw = this.A0g;
        c84293vw.A00 = i;
        c84293vw.A06 = true;
        C84293vw c84293vw2 = this.A0a;
        c84293vw2.A00 = i2;
        c84293vw2.A06 = true;
        this.A0W = i;
        this.A0A = i2 - i;
        if (this.A0p) {
            C84293vw c84293vw3 = this.A0Z;
            c84293vw3.A00 = i + this.A08;
            c84293vw3.A06 = true;
        }
        this.A0s = true;
    }

    public void A0I(C84363w3 c84363w3) {
        this.A0e.A04();
        this.A0g.A04();
        this.A0f.A04();
        this.A0a.A04();
        this.A0Z.A04();
        this.A0b.A04();
        this.A0c.A04();
        this.A0d.A04();
    }

    public void A0J(C84333w0 c84333w0) {
        c84333w0.A09(this.A0e);
        c84333w0.A09(this.A0g);
        c84333w0.A09(this.A0f);
        c84333w0.A09(this.A0a);
        if (this.A08 > 0) {
            c84333w0.A09(this.A0Z);
        }
    }

    public void A0K(C84333w0 c84333w0, C84273vu c84273vu, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            AbstractC125655vl.A00(c84333w0, this, c84273vu);
            hashSet.remove(this);
            A0L(c84333w0, AnonymousClass001.A1P(c84273vu.A01 & 64, 64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.A0e.A05;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((C84293vw) it.next()).A07.A0K(c84333w0, c84273vu, hashSet, 0, true);
                }
            }
            HashSet hashSet3 = this.A0f.A05;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((C84293vw) it2.next()).A07.A0K(c84333w0, c84273vu, hashSet, 0, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.A0g.A05;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((C84293vw) it3.next()).A07.A0K(c84333w0, c84273vu, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.A0a.A05;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((C84293vw) it4.next()).A07.A0K(c84333w0, c84273vu, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.A0Z.A05;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((C84293vw) it5.next()).A07.A0K(c84333w0, c84273vu, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:380:0x004d, code lost:
    
        if (r4 != 3) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x0530, code lost:
    
        if (r9 != null) goto L545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x0541, code lost:
    
        if (r84.A0K > 0) goto L670;
     */
    /* JADX WARN: Removed duplicated region for block: B:423:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x04cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L(C84333w0 c84333w0, boolean z) {
        boolean z2;
        boolean z3;
        C91044Mv c91044Mv;
        boolean zA0R;
        boolean zA0Q;
        boolean z4;
        boolean z5;
        boolean z6;
        Integer num;
        boolean z7;
        C84293vw c84293vw;
        float f;
        C84343w1 c84343w1;
        boolean z8;
        int iA02;
        C4OJ c4oj;
        C4OL c4ol;
        C84293vw c84293vw2;
        C84293vw c84293vw3;
        C84293vw c84293vw4;
        C84293vw c84293vw5;
        C4OL c4ol2;
        C4OJ c4oj2;
        C91044Mv c91044Mv2;
        C84293vw c84293vw6 = this.A0e;
        C84343w1 c84343w1A09 = c84333w0.A09(c84293vw6);
        C84293vw c84293vw7 = this.A0f;
        C84343w1 c84343w1A092 = c84333w0.A09(c84293vw7);
        C84293vw c84293vw8 = this.A0g;
        C84343w1 c84343w1A093 = c84333w0.A09(c84293vw8);
        C84293vw c84293vw9 = this.A0a;
        C84343w1 c84343w1A094 = c84333w0.A09(c84293vw9);
        C84293vw c84293vw10 = this.A0Z;
        C84343w1 c84343w1A095 = c84333w0.A09(c84293vw10);
        C91044Mv c91044Mv3 = this.A0h;
        if (c91044Mv3 != null) {
            Integer[] numArr = c91044Mv3.A11;
            Integer num2 = numArr[0];
            Integer num3 = C0RG.A01;
            z2 = num2 == num3;
            z3 = numArr[1] == num3;
            int i = this.A0U;
            if (i == 1) {
                z3 = false;
            } else if (i == 2) {
                z2 = false;
            }
        } else {
            z2 = false;
            z3 = false;
        }
        if (this.A0R == 8) {
            ArrayList arrayList = this.A0o;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    HashSet hashSet = ((C84293vw) arrayList.get(i2)).A05;
                    if (hashSet != null && hashSet.size() > 0) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    boolean[] zArr = this.A13;
                    if (!zArr[0] && !zArr[1]) {
                        return;
                    }
                }
            }
        }
        if (!this.A14) {
            if (!this.A0s) {
                if (!z || (c4ol2 = this.A0k) == null || (c4oj2 = this.A0l) == null) {
                    C91044Mv c91044Mv4 = this.A0h;
                    if (c91044Mv4 != null) {
                        C84293vw[] c84293vwArr = this.A0y;
                        C84293vw c84293vw11 = c84293vwArr[0];
                        C84293vw c84293vw12 = c84293vw11.A04;
                        if (c84293vw12 == null || c84293vw12.A04 == c84293vw11 || (c84293vw5 = (c84293vw4 = c84293vwArr[1]).A04) == null || c84293vw5.A04 != c84293vw4) {
                            zA0Q = A0Q();
                        } else {
                            C84273vu c84273vu = (C84273vu) c91044Mv4;
                            int i3 = c84273vu.A00 + 1;
                            C84413w8[] c84413w8Arr = c84273vu.A0J;
                            int length = c84413w8Arr.length;
                            if (i3 >= length) {
                                c84413w8Arr = (C84413w8[]) Arrays.copyOf(c84413w8Arr, length * 2);
                                c84273vu.A0J = c84413w8Arr;
                            }
                            int i4 = c84273vu.A00;
                            boolean z9 = c84273vu.A0H;
                            C84413w8 c84413w8 = new C84413w8();
                            c84413w8.A00 = 0.0f;
                            c84413w8.A07 = this;
                            c84413w8.A01 = 0;
                            c84413w8.A0J = z9;
                            c84413w8Arr[i4] = c84413w8;
                            c84273vu.A00 = i4 + 1;
                            zA0Q = true;
                        }
                        C84293vw c84293vw13 = c84293vwArr[2];
                        C84293vw c84293vw14 = c84293vw13.A04;
                        if (c84293vw14 == null || c84293vw14.A04 == c84293vw13 || (c84293vw3 = (c84293vw2 = c84293vwArr[3]).A04) == null || c84293vw3.A04 != c84293vw2) {
                            zA0R = A0R();
                        } else {
                            C84273vu c84273vu2 = (C84273vu) this.A0h;
                            int i5 = c84273vu2.A05 + 1;
                            C84413w8[] c84413w8Arr2 = c84273vu2.A0K;
                            int length2 = c84413w8Arr2.length;
                            if (i5 >= length2) {
                                c84413w8Arr2 = (C84413w8[]) Arrays.copyOf(c84413w8Arr2, length2 * 2);
                                c84273vu2.A0K = c84413w8Arr2;
                            }
                            int i6 = c84273vu2.A05;
                            boolean z10 = c84273vu2.A0H;
                            C84413w8 c84413w82 = new C84413w8();
                            c84413w82.A00 = 0.0f;
                            c84413w82.A07 = this;
                            c84413w82.A01 = 1;
                            c84413w82.A0J = z10;
                            c84413w8Arr2[i6] = c84413w82;
                            c84273vu2.A05 = i6 + 1;
                            zA0R = true;
                        }
                        if (!zA0Q && z2 && this.A0R != 8 && c84293vw6.A04 == null && c84293vw7.A04 == null) {
                            c84333w0.A0F(c84333w0.A09(this.A0h.A0f), c84343w1A092, 0, 1);
                        }
                        if (!zA0R && z3 && this.A0R != 8 && c84293vw8.A04 == null && c84293vw9.A04 == null && c84293vw10 == null) {
                            c84333w0.A0F(c84333w0.A09(this.A0h.A0a), c84343w1A094, 0, 1);
                        }
                    } else {
                        zA0R = false;
                        zA0Q = false;
                    }
                    int i7 = this.A0S;
                    int i8 = i7;
                    int i9 = this.A0N;
                    if (i7 < i9) {
                        i8 = i9;
                    }
                    int i10 = this.A0A;
                    int i11 = i10;
                    int i12 = this.A0M;
                    if (i10 < i12) {
                        i11 = i12;
                    }
                    Integer[] numArr2 = this.A11;
                    Integer num4 = numArr2[0];
                    Integer num5 = C0RG.A0C;
                    boolean z11 = num4 != num5;
                    Integer num6 = numArr2[1];
                    boolean z12 = num6 != num5;
                    int i13 = this.A09;
                    this.A0O = i13;
                    int i14 = i13;
                    float f2 = this.A01;
                    this.A05 = f2;
                    float f3 = f2;
                    int i15 = this.A0H;
                    int i16 = this.A0G;
                    if (f2 <= 0.0f || this.A0R == 8) {
                        z4 = false;
                    } else {
                        if (num4 == num5 && i15 == 0) {
                            i15 = 3;
                        }
                        if (num6 == num5 && i16 == 0) {
                            i16 = 3;
                        }
                        if (num4 == num5 && num6 == num5 && i15 == 3 && i16 == 3) {
                            if (i13 == -1) {
                                if (z11) {
                                    if (!z12) {
                                        this.A0O = 0;
                                        i14 = 0;
                                        if (c84293vw8.A04 != null || c84293vw9.A04 == null) {
                                            this.A0O = 1;
                                            i14 = 1;
                                        }
                                    }
                                } else if (z12) {
                                    this.A0O = 1;
                                    i14 = 1;
                                    f2 = 1.0f / f2;
                                    this.A05 = f2;
                                    if (c84293vw6.A04 != null || c84293vw7.A04 == null) {
                                        this.A0O = 0;
                                        i14 = 0;
                                    }
                                }
                                if (i14 == -1) {
                                    if (c84293vw8.A04 == null) {
                                        if (c84293vw6.A04 == null || c84293vw7.A04 == null) {
                                            int i17 = this.A0L;
                                            if (i17 > 0) {
                                                if (this.A0K == 0) {
                                                }
                                            } else if (i17 == 0) {
                                            }
                                        }
                                        this.A05 = 1.0f / f2;
                                        this.A0O = 1;
                                        i14 = 1;
                                    } else {
                                        C84293vw c84293vw15 = c84293vw9.A04;
                                        if (c84293vw15 == null || c84293vw6.A04 == null || c84293vw7.A04 == null) {
                                        }
                                        this.A0O = 0;
                                        i14 = 0;
                                    }
                                }
                            } else {
                                if (i13 == 0) {
                                    if (c84293vw8.A04 != null) {
                                    }
                                    this.A0O = 1;
                                    i14 = 1;
                                } else {
                                    if (c84293vw6.A04 != null) {
                                    }
                                    this.A0O = 0;
                                    i14 = 0;
                                }
                                if (i14 == -1) {
                                }
                            }
                        } else if (num4 == num5 && i15 == 3) {
                            this.A0O = 0;
                            i14 = 0;
                            i8 = (int) (f2 * i10);
                            i15 = 3;
                            if (num6 != num5) {
                                z4 = false;
                                i15 = 4;
                            }
                        } else if (num6 == num5 && i16 == 3) {
                            this.A0O = 1;
                            i14 = 1;
                            if (i13 == -1) {
                                f3 = 1.0f / f2;
                                this.A05 = f3;
                            }
                            i11 = (int) (f3 * i7);
                            if (num4 != num5) {
                                z4 = false;
                                i16 = 4;
                            }
                        }
                        z4 = true;
                    }
                    int[] iArr = this.A0x;
                    iArr[0] = i15;
                    iArr[1] = i16;
                    if (z4 && (i14 == 0 || i14 == -1)) {
                        z5 = true;
                    } else {
                        z5 = false;
                        if (z4) {
                            if (i14 != 1) {
                            }
                            num = C0RG.A01;
                            if (num4 == num) {
                                boolean z13 = true;
                                int i18 = 0;
                                if (!(this instanceof C84273vu)) {
                                    z13 = false;
                                    i18 = i8;
                                }
                                C84293vw c84293vw16 = this.A0b;
                                boolean z14 = !(c84293vw16.A04 != null);
                                boolean[] zArr2 = this.A13;
                                boolean z15 = zArr2[0];
                                boolean z16 = zArr2[1];
                                if (this.A0D != 2 && !this.A14) {
                                    if (!z || (c4ol = this.A0k) == null) {
                                        C91044Mv c91044Mv5 = this.A0h;
                                        C84343w1 c84343w1A096 = c91044Mv5 != null ? c84333w0.A09(c91044Mv5.A0f) : null;
                                        C91044Mv c91044Mv6 = this.A0h;
                                        A04(c84333w0, c91044Mv6 != null ? c84333w0.A09(c91044Mv6.A0e) : null, c84343w1A096, c84293vw6, c84293vw7, numArr2[0], this.A02, this.A04, this.A0V, i18, this.A0N, this.A0w[0], i15, i16, this.A0L, this.A0J, true, z2, z3, this.A12[0], z13, z5, numArr2[1] == num5, zA0Q, zA0R, z15, z14);
                                    } else {
                                        C4Vn c4Vn = c4ol.A04;
                                        if (c4Vn.A0B && c4ol.A03.A0B) {
                                            c84333w0.A0D(c84343w1A09, c4Vn.A02);
                                            c84333w0.A0D(c84343w1A092, this.A0k.A03.A02);
                                            C91044Mv c91044Mv7 = this.A0h;
                                            if (c91044Mv7 != null && z2 && this.A12[0] && !A0Q()) {
                                                c84333w0.A0F(c84333w0.A09(c91044Mv7.A0f), c84343w1A092, 0, 8);
                                            }
                                        }
                                    }
                                }
                                if (!z || (c4oj = this.A0l) == null) {
                                    z7 = true;
                                    if (this.A0Q != 2 && z7 && !this.A0s) {
                                        if (numArr2[1] == num || !(this instanceof C84273vu)) {
                                            z8 = false;
                                        } else {
                                            z8 = true;
                                            i11 = 0;
                                        }
                                        C91044Mv c91044Mv8 = this.A0h;
                                        C84343w1 c84343w1A097 = c91044Mv8 == null ? c84333w0.A09(c91044Mv8.A0a) : null;
                                        C91044Mv c91044Mv9 = this.A0h;
                                        C84343w1 c84343w1A098 = c91044Mv9 != null ? c84333w0.A09(c91044Mv9.A0g) : null;
                                        iA02 = this.A08;
                                        if (iA02 <= 0 || this.A0R == 8) {
                                            if (c84293vw10.A04 == null) {
                                                c84333w0.A0E(c84343w1A095, c84343w1A093, iA02, 8);
                                                c84333w0.A0E(c84343w1A095, c84333w0.A09(c84293vw10.A04), c84293vw10.A02(), 8);
                                                if (z3) {
                                                    c84333w0.A0F(c84343w1A097, c84333w0.A09(c84293vw9), 0, 5);
                                                }
                                                z14 = false;
                                            } else {
                                                if (this.A0R == 8) {
                                                    iA02 = c84293vw10.A02();
                                                }
                                                c84333w0.A0E(c84343w1A095, c84343w1A093, iA02, 8);
                                            }
                                        }
                                        A04(c84333w0, c84343w1A098, c84343w1A097, c84293vw8, c84293vw9, numArr2[1], this.A06, this.A03, this.A0W, i11, this.A0M, this.A0w[1], i16, i15, this.A0K, this.A0I, false, z3, z2, this.A12[1], z8, z6, numArr2[0] == num5, zA0R, zA0Q, z16, z14);
                                    }
                                    if (z4) {
                                        int i19 = this.A0O;
                                        float f4 = this.A05;
                                        C84353w2 c84353w2A07 = c84333w0.A07();
                                        InterfaceC93414Zb interfaceC93414Zb = c84353w2A07.A01;
                                        if (i19 == 1) {
                                            interfaceC93414Zb.Cjt(c84343w1A094, -1.0f);
                                            interfaceC93414Zb.Cjt(c84343w1A093, 1.0f);
                                            interfaceC93414Zb.Cjt(c84343w1A092, f4);
                                            f = -f4;
                                            c84343w1 = c84343w1A09;
                                        } else {
                                            interfaceC93414Zb.Cjt(c84343w1A092, -1.0f);
                                            interfaceC93414Zb.Cjt(c84343w1A09, 1.0f);
                                            interfaceC93414Zb.Cjt(c84343w1A094, f4);
                                            f = -f4;
                                            c84343w1 = c84343w1A093;
                                        }
                                        interfaceC93414Zb.Cjt(c84343w1, f);
                                        c84333w0.A0C(c84353w2A07);
                                    }
                                    c84293vw = c84293vw16.A04;
                                    if (c84293vw != null) {
                                        A05(c84333w0, c84293vw16, c84293vw, this, num5, num);
                                        return;
                                    }
                                } else {
                                    C4Vn c4Vn2 = c4oj.A04;
                                    if (c4Vn2.A0B && c4oj.A03.A0B) {
                                        c84333w0.A0D(c84343w1A093, c4Vn2.A02);
                                        c84333w0.A0D(c84343w1A094, this.A0l.A03.A02);
                                        c84333w0.A0D(c84343w1A095, this.A0l.A00.A02);
                                        C91044Mv c91044Mv10 = this.A0h;
                                        if (c91044Mv10 != null && !zA0R && z3 && this.A12[1]) {
                                            c84333w0.A0F(c84333w0.A09(c91044Mv10.A0a), c84343w1A094, 0, 8);
                                        }
                                        z7 = false;
                                    }
                                    if (this.A0Q != 2) {
                                        if (numArr2[1] == num) {
                                            z8 = false;
                                            C91044Mv c91044Mv82 = this.A0h;
                                            if (c91044Mv82 == null) {
                                            }
                                            C91044Mv c91044Mv92 = this.A0h;
                                            if (c91044Mv92 != null) {
                                            }
                                            iA02 = this.A08;
                                            if (iA02 <= 0) {
                                                if (c84293vw10.A04 == null) {
                                                }
                                                A04(c84333w0, c84343w1A098, c84343w1A097, c84293vw8, c84293vw9, numArr2[1], this.A06, this.A03, this.A0W, i11, this.A0M, this.A0w[1], i16, i15, this.A0K, this.A0I, false, z3, z2, this.A12[1], z8, z6, numArr2[0] == num5, zA0R, zA0Q, z16, z14);
                                            }
                                        }
                                    }
                                    if (z4) {
                                    }
                                    c84293vw = c84293vw16.A04;
                                    if (c84293vw != null) {
                                    }
                                }
                            }
                        }
                        num = C0RG.A01;
                        if (num4 == num) {
                        }
                    }
                    z6 = i14 == -1;
                    num = C0RG.A01;
                    if (num4 == num) {
                    }
                } else {
                    C4Vn c4Vn3 = c4ol2.A04;
                    if (c4Vn3.A0B && c4ol2.A03.A0B && c4oj2.A04.A0B && c4oj2.A03.A0B) {
                        c84333w0.A0D(c84343w1A09, c4Vn3.A02);
                        c84333w0.A0D(c84343w1A092, this.A0k.A03.A02);
                        c84333w0.A0D(c84343w1A093, this.A0l.A04.A02);
                        c84333w0.A0D(c84343w1A094, this.A0l.A03.A02);
                        c84333w0.A0D(c84343w1A095, this.A0l.A00.A02);
                        C91044Mv c91044Mv11 = this.A0h;
                        if (c91044Mv11 != null) {
                            if (z2 && this.A12[0] && !A0Q()) {
                                c84333w0.A0F(c84333w0.A09(c91044Mv11.A0f), c84343w1A092, 0, 8);
                            }
                            if (z3 && this.A12[1] && !A0R()) {
                                c84333w0.A0F(c84333w0.A09(this.A0h.A0a), c84343w1A094, 0, 8);
                            }
                        }
                    }
                }
            }
            this.A14 = false;
            this.A0s = false;
        }
        c84333w0.A0D(c84343w1A09, this.A0V);
        c84333w0.A0D(c84343w1A092, this.A0V + this.A0S);
        if (z2 && (c91044Mv = this.A0h) != null) {
            C84273vu c84273vu3 = (C84273vu) c91044Mv;
            WeakReference weakReference = c84273vu3.A0C;
            if (weakReference == null || weakReference.get() == null || c84293vw6.A01() > ((C84293vw) weakReference.get()).A01()) {
                c84273vu3.A0C = new WeakReference(c84293vw6);
            }
            WeakReference weakReference2 = c84273vu3.A0B;
            if (weakReference2 == null || weakReference2.get() == null || c84293vw7.A01() > ((C84293vw) weakReference2.get()).A01()) {
                c84273vu3.A0B = new WeakReference(c84293vw7);
            }
        }
        if (this.A0s) {
            c84333w0.A0D(c84343w1A093, this.A0W);
            c84333w0.A0D(c84343w1A094, this.A0W + this.A0A);
            HashSet hashSet2 = c84293vw10.A05;
            if (hashSet2 != null && hashSet2.size() > 0) {
                c84333w0.A0D(c84343w1A095, this.A0W + this.A08);
            }
            if (z3 && (c91044Mv2 = this.A0h) != null) {
                C84273vu c84273vu4 = (C84273vu) c91044Mv2;
                WeakReference weakReference3 = c84273vu4.A0E;
                if (weakReference3 == null || weakReference3.get() == null || c84293vw8.A01() > ((C84293vw) weakReference3.get()).A01()) {
                    c84273vu4.A0E = new WeakReference(c84293vw8);
                }
                WeakReference weakReference4 = c84273vu4.A0D;
                if (weakReference4 == null || weakReference4.get() == null || c84293vw9.A01() > ((C84293vw) weakReference4.get()).A01()) {
                    c84273vu4.A0D = new WeakReference(c84293vw9);
                }
            }
        }
        if (!this.A14 || !this.A0s) {
        }
        this.A14 = false;
        this.A0s = false;
    }

    public void A0M(C91044Mv c91044Mv, Integer num, Integer num2, int i, int i2) {
        C84293vw c84293vwA0A = A0A(num);
        C84293vw c84293vwA0A2 = c91044Mv.A0A(num2);
        if (c84293vwA0A2 == null) {
            c84293vwA0A.A03();
            return;
        }
        c84293vwA0A.A04 = c84293vwA0A2;
        HashSet hashSet = c84293vwA0A2.A05;
        if (hashSet == null) {
            hashSet = new HashSet();
            c84293vwA0A2.A05 = hashSet;
        }
        hashSet.add(c84293vwA0A);
        c84293vwA0A.A02 = i;
        c84293vwA0A.A01 = i2;
    }

    public void A0N(boolean z) {
        int i;
        int i2;
        int iA00 = C84333w0.A00(this.A0e);
        int iA002 = C84333w0.A00(this.A0g);
        int iA003 = C84333w0.A00(this.A0f);
        int iA004 = C84333w0.A00(this.A0a);
        if (z) {
            C4OL c4ol = this.A0k;
            if (c4ol != null) {
                C4Vn c4Vn = c4ol.A04;
                if (c4Vn.A0B) {
                    C4Vn c4Vn2 = c4ol.A03;
                    if (c4Vn2.A0B) {
                        iA00 = c4Vn.A02;
                        iA003 = c4Vn2.A02;
                    }
                }
            }
            C4OJ c4oj = this.A0l;
            if (c4oj != null) {
                C4Vn c4Vn3 = c4oj.A04;
                if (c4Vn3.A0B) {
                    C4Vn c4Vn4 = c4oj.A03;
                    if (c4Vn4.A0B) {
                        iA002 = c4Vn3.A02;
                        iA004 = c4Vn4.A02;
                    }
                }
            }
        }
        int i3 = iA004 - iA002;
        if (iA003 - iA00 < 0 || i3 < 0 || iA00 == Integer.MIN_VALUE || iA00 == Integer.MAX_VALUE || iA002 == Integer.MIN_VALUE || iA002 == Integer.MAX_VALUE || iA003 == Integer.MIN_VALUE || iA003 == Integer.MAX_VALUE || iA004 == Integer.MIN_VALUE || iA004 == Integer.MAX_VALUE) {
            iA00 = 0;
            iA004 = 0;
            iA002 = 0;
            iA003 = 0;
        }
        int i4 = iA003 - iA00;
        int i5 = iA004 - iA002;
        this.A0V = iA00;
        this.A0W = iA002;
        if (this.A0R == 8) {
            this.A0S = 0;
            this.A0A = 0;
            return;
        }
        Integer[] numArr = this.A11;
        Integer num = numArr[0];
        Integer num2 = C0RG.A00;
        if (num == num2 && i4 < (i2 = this.A0S)) {
            i4 = i2;
        }
        Integer num3 = numArr[1];
        if (num3 == num2 && i5 < (i = this.A0A)) {
            i5 = i;
        }
        this.A0S = i4;
        int iMin = i4;
        this.A0A = i5;
        int iMin2 = i5;
        int i6 = this.A0M;
        if (i5 < i6) {
            this.A0A = i6;
            iMin2 = i6;
        }
        int i7 = this.A0N;
        if (i4 < i7) {
            this.A0S = i7;
            iMin = i7;
        }
        int i8 = this.A0J;
        if (i8 > 0 && num == C0RG.A0C) {
            iMin = Math.min(iMin, i8);
            this.A0S = iMin;
        }
        int i9 = this.A0I;
        if (i9 > 0 && num3 == C0RG.A0C) {
            iMin2 = Math.min(iMin2, i9);
            this.A0A = iMin2;
        }
        if (i4 != iMin) {
            this.A0T = iMin;
        }
        if (i5 != iMin2) {
            this.A0B = iMin2;
        }
    }

    public void A0O(boolean z, boolean z2) {
        int i;
        int i2;
        C4OL c4ol = this.A0k;
        boolean z3 = z & c4ol.A09;
        C4OJ c4oj = this.A0l;
        boolean z4 = z2 & c4oj.A09;
        int i3 = c4ol.A04.A02;
        int i4 = c4oj.A04.A02;
        int i5 = c4ol.A03.A02;
        int i6 = c4oj.A03.A02;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.A0V = i3;
        }
        if (z4) {
            this.A0W = i4;
        }
        if (this.A0R == 8) {
            this.A0S = 0;
            this.A0A = 0;
            return;
        }
        if (z3) {
            if (this.A11[0] == C0RG.A00 && i8 < (i2 = this.A0S)) {
                i8 = i2;
            }
            this.A0S = i8;
            int i10 = this.A0N;
            if (i8 < i10) {
                this.A0S = i10;
            }
        }
        if (z4) {
            if (this.A11[1] == C0RG.A00 && i9 < (i = this.A0A)) {
                i9 = i;
            }
            this.A0A = i9;
            int i11 = this.A0M;
            if (i9 < i11) {
                this.A0A = i11;
            }
        }
    }

    public boolean A0P() {
        return this.A0R != 8;
    }

    public boolean A0Q() {
        C84293vw c84293vw = this.A0e;
        C84293vw c84293vw2 = c84293vw.A04;
        if (c84293vw2 != null && c84293vw2.A04 == c84293vw) {
            return true;
        }
        C84293vw c84293vw3 = this.A0f;
        C84293vw c84293vw4 = c84293vw3.A04;
        return c84293vw4 != null && c84293vw4.A04 == c84293vw3;
    }

    public boolean A0R() {
        C84293vw c84293vw = this.A0g;
        C84293vw c84293vw2 = c84293vw.A04;
        if (c84293vw2 != null && c84293vw2.A04 == c84293vw) {
            return true;
        }
        C84293vw c84293vw3 = this.A0a;
        C84293vw c84293vw4 = c84293vw3.A04;
        return c84293vw4 != null && c84293vw4.A04 == c84293vw3;
    }

    public boolean A0S() {
        return this.A0r && this.A0R != 8;
    }

    public boolean A0T() {
        if (this.A14) {
            return true;
        }
        return this.A0e.A06 && this.A0f.A06;
    }

    public boolean A0U() {
        if (this.A0s) {
            return true;
        }
        return this.A0g.A06 && this.A0a.A06;
    }

    public boolean A0V(int i) {
        int i2;
        C84293vw c84293vw;
        if (i == 0) {
            i2 = this.A0e.A04 != null ? 1 : 0;
            c84293vw = this.A0f;
        } else {
            i2 = (this.A0g.A04 != null ? 1 : 0) + (this.A0a.A04 != null ? 1 : 0);
            c84293vw = this.A0Z;
        }
        return i2 + (c84293vw.A04 != null ? 1 : 0) < 2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("");
        String str = this.A0n;
        sbA0k.append(str != null ? AbstractC10760Rg.A0k("id: ", str, " ") : "");
        sbA0k.append("(");
        sbA0k.append(this.A0V);
        sbA0k.append(", ");
        sbA0k.append(this.A0W);
        sbA0k.append(") - (");
        sbA0k.append(this.A0S);
        sbA0k.append(" x ");
        sbA0k.append(this.A0A);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
