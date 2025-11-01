package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.5vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125645vk {
    public static int A00;
    public static int A01;
    public static C84313vy A02 = new C84313vy();

    public static void A00(C91044Mv c91044Mv, C91044Mv c91044Mv2, InterfaceC93214Yh interfaceC93214Yh, int i) {
        float f = c91044Mv2.A06;
        C84293vw c84293vw = c91044Mv2.A0g;
        int iA01 = c84293vw.A04.A01() + c84293vw.A02();
        C84293vw c84293vw2 = c91044Mv2.A0a;
        int iA012 = c84293vw2.A04.A01() - c84293vw2.A02();
        if (iA012 >= iA01) {
            int iA06 = c91044Mv2.A06();
            if (c91044Mv2.A0R != 8) {
                int i2 = c91044Mv2.A0G;
                if (i2 == 2) {
                    if (!(c91044Mv instanceof C84273vu)) {
                        c91044Mv = c91044Mv.A0h;
                    }
                    iA06 = (int) (f * 0.5f * c91044Mv.A06());
                } else if (i2 == 0) {
                    iA06 = iA012 - iA01;
                }
                iA06 = Math.max(c91044Mv2.A0K, iA06);
                int i3 = c91044Mv2.A0I;
                if (i3 > 0) {
                    iA06 = Math.min(i3, iA06);
                }
            }
            int i4 = iA01 + ((int) ((f * ((iA012 - iA01) - iA06)) + 0.5f));
            c91044Mv2.A0H(i4, iA06 + i4);
            A03(c91044Mv2, interfaceC93214Yh, i + 1);
        }
    }

    public static void A01(C91044Mv c91044Mv, C91044Mv c91044Mv2, InterfaceC93214Yh interfaceC93214Yh, int i, boolean z) {
        float f = c91044Mv2.A02;
        C84293vw c84293vw = c91044Mv2.A0e;
        int iA01 = c84293vw.A04.A01() + c84293vw.A02();
        C84293vw c84293vw2 = c91044Mv2.A0f;
        int iA012 = c84293vw2.A04.A01() - c84293vw2.A02();
        if (iA012 >= iA01) {
            int iA07 = c91044Mv2.A07();
            if (c91044Mv2.A0R != 8) {
                int i2 = c91044Mv2.A0H;
                if (i2 == 2) {
                    if (!(c91044Mv instanceof C84273vu)) {
                        c91044Mv = c91044Mv.A0h;
                    }
                    iA07 = (int) (f * 0.5f * c91044Mv.A07());
                } else if (i2 == 0) {
                    iA07 = iA012 - iA01;
                }
                iA07 = Math.max(c91044Mv2.A0L, iA07);
                int i3 = c91044Mv2.A0J;
                if (i3 > 0) {
                    iA07 = Math.min(i3, iA07);
                }
            }
            int i4 = iA01 + ((int) ((f * ((iA012 - iA01) - iA07)) + 0.5f));
            c91044Mv2.A0G(i4, iA07 + i4);
            A05(c91044Mv2, interfaceC93214Yh, i + 1, z);
        }
    }

    @NeverInline
    public static void A02(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh) {
        C84273vu.A00(c91044Mv, new C84313vy(), interfaceC93214Yh);
    }

    public static void A03(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh, int i) {
        C84293vw c84293vw;
        C84293vw c84293vw2;
        C84293vw c84293vw3;
        C84293vw c84293vw4;
        C84293vw c84293vw5;
        C84293vw c84293vw6;
        C84293vw c84293vw7;
        if (c91044Mv.A0t) {
            return;
        }
        A01++;
        if (!(c91044Mv instanceof C84273vu) && c91044Mv.A0S() && A07(c91044Mv)) {
            A02(c91044Mv, interfaceC93214Yh);
        }
        Integer num = C0RG.A0C;
        C84293vw c84293vwA0A = c91044Mv.A0A(num);
        C84293vw c84293vwA0A2 = c91044Mv.A0A(C0RG.A0Y);
        int iA01 = c84293vwA0A.A01();
        int iA012 = c84293vwA0A2.A01();
        HashSet hashSet = c84293vwA0A.A05;
        if (hashSet != null && c84293vwA0A.A06) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C84293vw c84293vw8 = (C84293vw) it.next();
                C91044Mv c91044Mv2 = c84293vw8.A07;
                int i2 = i + 1;
                boolean zA07 = A07(c91044Mv2);
                if (c91044Mv2.A0S() && zA07) {
                    A02(c91044Mv2, interfaceC93214Yh);
                }
                C84293vw c84293vw9 = c91044Mv2.A0g;
                boolean z = (c84293vw8 == c84293vw9 && (c84293vw7 = (c84293vw5 = c91044Mv2.A0a).A04) != null && c84293vw7.A06) || (c84293vw8 == (c84293vw5 = c91044Mv2.A0a) && (c84293vw6 = c84293vw9.A04) != null && c84293vw6.A06);
                if (c91044Mv2.A11[1] != num || zA07) {
                    if (!c91044Mv2.A0S()) {
                        if (c84293vw8 == c84293vw9 && c84293vw5.A04 == null) {
                            int iA02 = c84293vw9.A02() + iA01;
                            c91044Mv2.A0H(iA02, c91044Mv2.A06() + iA02);
                        } else if (c84293vw8 == c84293vw5 && c84293vw9.A04 == null) {
                            int iA022 = iA01 - c84293vw5.A02();
                            c91044Mv2.A0H(iA022 - c91044Mv2.A06(), iA022);
                        } else if (z && !c91044Mv2.A0R()) {
                            A04(c91044Mv2, interfaceC93214Yh, i2);
                        }
                        A03(c91044Mv2, interfaceC93214Yh, i2);
                    }
                } else if (c91044Mv2.A0I >= 0 && c91044Mv2.A0K >= 0 && (c91044Mv2.A0R == 8 || (c91044Mv2.A0G == 0 && c91044Mv2.A01 == 0.0f))) {
                    if (!c91044Mv2.A0R() && z) {
                        A00(c91044Mv, c91044Mv2, interfaceC93214Yh, i2);
                    }
                }
            }
        }
        if (c91044Mv instanceof C125625vi) {
            return;
        }
        HashSet hashSet2 = c84293vwA0A2.A05;
        if (hashSet2 != null && c84293vwA0A2.A06) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C84293vw c84293vw10 = (C84293vw) it2.next();
                C91044Mv c91044Mv3 = c84293vw10.A07;
                int i3 = i + 1;
                boolean zA072 = A07(c91044Mv3);
                if (c91044Mv3.A0S() && zA072) {
                    A02(c91044Mv3, interfaceC93214Yh);
                }
                C84293vw c84293vw11 = c91044Mv3.A0g;
                boolean z2 = (c84293vw10 == c84293vw11 && (c84293vw4 = (c84293vw2 = c91044Mv3.A0a).A04) != null && c84293vw4.A06) || (c84293vw10 == (c84293vw2 = c91044Mv3.A0a) && (c84293vw3 = c84293vw11.A04) != null && c84293vw3.A06);
                if (c91044Mv3.A11[1] != num || zA072) {
                    if (c91044Mv3.A0S()) {
                        continue;
                    } else if (c84293vw10 == c84293vw11 && c84293vw2.A04 == null) {
                        int iA023 = c84293vw11.A02() + iA012;
                        c91044Mv3.A0H(iA023, c91044Mv3.A06() + iA023);
                        A03(c91044Mv3, interfaceC93214Yh, i3);
                    } else if (c84293vw10 == c84293vw2 && c84293vw11.A04 == null) {
                        int iA024 = iA012 - c84293vw2.A02();
                        c91044Mv3.A0H(iA024 - c91044Mv3.A06(), iA024);
                        A03(c91044Mv3, interfaceC93214Yh, i3);
                    } else if (z2 && !c91044Mv3.A0R()) {
                        A04(c91044Mv3, interfaceC93214Yh, i3);
                    }
                } else if (c91044Mv3.A0I >= 0 && c91044Mv3.A0K >= 0 && (c91044Mv3.A0R == 8 || (c91044Mv3.A0G == 0 && c91044Mv3.A01 == 0.0f))) {
                    if (!c91044Mv3.A0R() && z2) {
                        A00(c91044Mv, c91044Mv3, interfaceC93214Yh, i3);
                    }
                }
            }
        }
        C84293vw c84293vwA0A3 = c91044Mv.A0A(C0RG.A0j);
        HashSet hashSet3 = c84293vwA0A3.A05;
        if (hashSet3 != null && c84293vwA0A3.A06) {
            int iA013 = c84293vwA0A3.A01();
            Iterator it3 = hashSet3.iterator();
            while (it3.hasNext()) {
                C84293vw c84293vw12 = (C84293vw) it3.next();
                C91044Mv c91044Mv4 = c84293vw12.A07;
                int i4 = i + 1;
                boolean zA073 = A07(c91044Mv4);
                if (c91044Mv4.A0S() && zA073) {
                    A02(c91044Mv4, interfaceC93214Yh);
                }
                if (c91044Mv4.A11[1] != num || zA073) {
                    if (!c91044Mv4.A0S() && c84293vw12 == (c84293vw = c91044Mv4.A0Z)) {
                        int iA025 = c84293vw12.A02() + iA013;
                        if (c91044Mv4.A0p) {
                            int i5 = iA025 - c91044Mv4.A08;
                            int i6 = c91044Mv4.A0A + i5;
                            c91044Mv4.A0W = i5;
                            C84293vw c84293vw13 = c91044Mv4.A0g;
                            c84293vw13.A00 = i5;
                            c84293vw13.A06 = true;
                            C84293vw c84293vw14 = c91044Mv4.A0a;
                            c84293vw14.A00 = i6;
                            c84293vw14.A06 = true;
                            c84293vw.A00 = iA025;
                            c84293vw.A06 = true;
                            c91044Mv4.A0s = true;
                        }
                        A03(c91044Mv4, interfaceC93214Yh, i4);
                    }
                }
            }
        }
        c91044Mv.A0t = true;
    }

    public static void A04(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh, int i) {
        float f = c91044Mv.A06;
        C84293vw c84293vw = c91044Mv.A0g;
        int iA01 = c84293vw.A04.A01();
        C84293vw c84293vw2 = c91044Mv.A0a;
        int iA012 = c84293vw2.A04.A01();
        int iA02 = c84293vw.A02() + iA01;
        int iA022 = iA012 - c84293vw2.A02();
        if (iA01 == iA012) {
            f = 0.5f;
        } else {
            iA01 = iA02;
            iA012 = iA022;
        }
        int iA06 = c91044Mv.A06();
        int i2 = (iA012 - iA01) - iA06;
        if (iA01 > iA012) {
            i2 = (iA01 - iA012) - iA06;
        }
        float f2 = f * i2;
        if (i2 > 0) {
            f2 += 0.5f;
        }
        int i3 = (int) f2;
        int i4 = iA01 + i3;
        int i5 = i4 + iA06;
        if (iA01 > iA012) {
            i4 = iA01 - i3;
            i5 = i4 - iA06;
        }
        c91044Mv.A0H(i4, i5);
        A03(c91044Mv, interfaceC93214Yh, i + 1);
    }

    public static void A05(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh, int i, boolean z) {
        C84293vw c84293vw;
        C84293vw c84293vw2;
        C84293vw c84293vw3;
        C84293vw c84293vw4;
        C84293vw c84293vw5;
        C84293vw c84293vw6;
        if (c91044Mv.A0q) {
            return;
        }
        A00++;
        if (!(c91044Mv instanceof C84273vu) && c91044Mv.A0S() && A07(c91044Mv)) {
            A02(c91044Mv, interfaceC93214Yh);
        }
        C84293vw c84293vwA0A = c91044Mv.A0A(C0RG.A01);
        C84293vw c84293vwA0A2 = c91044Mv.A0A(C0RG.A0N);
        int iA01 = c84293vwA0A.A01();
        int iA012 = c84293vwA0A2.A01();
        HashSet hashSet = c84293vwA0A.A05;
        if (hashSet != null && c84293vwA0A.A06) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C84293vw c84293vw7 = (C84293vw) it.next();
                C91044Mv c91044Mv2 = c84293vw7.A07;
                int i2 = i + 1;
                boolean zA07 = A07(c91044Mv2);
                if (c91044Mv2.A0S() && zA07) {
                    A02(c91044Mv2, interfaceC93214Yh);
                }
                C84293vw c84293vw8 = c91044Mv2.A0e;
                boolean z2 = (c84293vw7 == c84293vw8 && (c84293vw6 = (c84293vw4 = c91044Mv2.A0f).A04) != null && c84293vw6.A06) || (c84293vw7 == (c84293vw4 = c91044Mv2.A0f) && (c84293vw5 = c84293vw8.A04) != null && c84293vw5.A06);
                if (c91044Mv2.A11[0] != C0RG.A0C || zA07) {
                    if (!c91044Mv2.A0S()) {
                        if (c84293vw7 == c84293vw8 && c84293vw4.A04 == null) {
                            int iA02 = c84293vw8.A02() + iA01;
                            c91044Mv2.A0G(iA02, c91044Mv2.A07() + iA02);
                        } else if (c84293vw7 == c84293vw4 && c84293vw8.A04 == null) {
                            int iA022 = iA01 - c84293vw4.A02();
                            c91044Mv2.A0G(iA022 - c91044Mv2.A07(), iA022);
                        } else if (z2 && !c91044Mv2.A0Q()) {
                            A06(c91044Mv2, interfaceC93214Yh, i2, z);
                        }
                        A05(c91044Mv2, interfaceC93214Yh, i2, z);
                    }
                } else if (c91044Mv2.A0J >= 0 && c91044Mv2.A0L >= 0 && (c91044Mv2.A0R == 8 || (c91044Mv2.A0H == 0 && c91044Mv2.A01 == 0.0f))) {
                    if (!c91044Mv2.A0Q() && z2) {
                        A01(c91044Mv, c91044Mv2, interfaceC93214Yh, i2, z);
                    }
                }
            }
        }
        if (c91044Mv instanceof C125625vi) {
            return;
        }
        HashSet hashSet2 = c84293vwA0A2.A05;
        if (hashSet2 != null && c84293vwA0A2.A06) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C84293vw c84293vw9 = (C84293vw) it2.next();
                C91044Mv c91044Mv3 = c84293vw9.A07;
                int i3 = i + 1;
                boolean zA072 = A07(c91044Mv3);
                if (c91044Mv3.A0S() && zA072) {
                    A02(c91044Mv3, interfaceC93214Yh);
                }
                C84293vw c84293vw10 = c91044Mv3.A0e;
                boolean z3 = (c84293vw9 == c84293vw10 && (c84293vw3 = (c84293vw = c91044Mv3.A0f).A04) != null && c84293vw3.A06) || (c84293vw9 == (c84293vw = c91044Mv3.A0f) && (c84293vw2 = c84293vw10.A04) != null && c84293vw2.A06);
                if (c91044Mv3.A11[0] != C0RG.A0C || zA072) {
                    if (!c91044Mv3.A0S()) {
                        if (c84293vw9 == c84293vw10 && c84293vw.A04 == null) {
                            int iA023 = c84293vw10.A02() + iA012;
                            c91044Mv3.A0G(iA023, c91044Mv3.A07() + iA023);
                        } else if (c84293vw9 == c84293vw && c84293vw10.A04 == null) {
                            int iA024 = iA012 - c84293vw.A02();
                            c91044Mv3.A0G(iA024 - c91044Mv3.A07(), iA024);
                        } else if (z3 && !c91044Mv3.A0Q()) {
                            A06(c91044Mv3, interfaceC93214Yh, i3, z);
                        }
                        A05(c91044Mv3, interfaceC93214Yh, i3, z);
                    }
                } else if (c91044Mv3.A0J >= 0 && c91044Mv3.A0L >= 0 && (c91044Mv3.A0R == 8 || (c91044Mv3.A0H == 0 && c91044Mv3.A01 == 0.0f))) {
                    if (!c91044Mv3.A0Q() && z3) {
                        A01(c91044Mv, c91044Mv3, interfaceC93214Yh, i3, z);
                    }
                }
            }
        }
        c91044Mv.A0q = true;
    }

    public static void A06(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh, int i, boolean z) {
        float f = c91044Mv.A02;
        C84293vw c84293vw = c91044Mv.A0e;
        int iA01 = c84293vw.A04.A01();
        C84293vw c84293vw2 = c91044Mv.A0f;
        int iA012 = c84293vw2.A04.A01();
        int iA02 = c84293vw.A02() + iA01;
        int iA022 = iA012 - c84293vw2.A02();
        if (iA01 == iA012) {
            f = 0.5f;
        } else {
            iA01 = iA02;
            iA012 = iA022;
        }
        int iA07 = c91044Mv.A07();
        int i2 = (iA012 - iA01) - iA07;
        if (iA01 > iA012) {
            i2 = (iA01 - iA012) - iA07;
        }
        float f2 = f * i2;
        if (i2 > 0) {
            f2 += 0.5f;
        }
        int i3 = iA01 + ((int) f2);
        int i4 = i3 + iA07;
        if (iA01 > iA012) {
            i4 = i3 - iA07;
        }
        c91044Mv.A0G(i3, i4);
        A05(c91044Mv, interfaceC93214Yh, i + 1, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C91044Mv c91044Mv) {
        boolean z;
        boolean z2;
        Integer num;
        C84293vw c84293vw;
        C84293vw c84293vw2;
        Integer num2;
        C84293vw c84293vw3;
        C84293vw c84293vw4;
        Integer[] numArr = c91044Mv.A11;
        Integer num3 = numArr[0];
        Integer num4 = numArr[1];
        Integer num5 = C0RG.A00;
        if (num3 == num5 || c91044Mv.A0T() || num3 == C0RG.A01 || (num3 == (num2 = C0RG.A0C) && c91044Mv.A0H == 0 && c91044Mv.A01 == 0.0f && c91044Mv.A0V(0))) {
            z = true;
        } else {
            if (num3 == num2 && c91044Mv.A0H == 1) {
                int iA07 = c91044Mv.A07();
                C84293vw c84293vw5 = c91044Mv.A0e;
                C84293vw c84293vw6 = c84293vw5.A04;
                if (c84293vw6 == null || !c84293vw6.A06 || (c84293vw4 = (c84293vw3 = c91044Mv.A0f).A04) == null || !c84293vw4.A06 || (c84293vw4.A01() - c84293vw3.A02()) - (c84293vw6.A01() + c84293vw5.A02()) < iA07) {
                }
            }
            z = false;
        }
        if (num4 == num5 || c91044Mv.A0U() || num4 == C0RG.A01 || (num4 == (num = C0RG.A0C) && c91044Mv.A0G == 0 && c91044Mv.A01 == 0.0f && c91044Mv.A0V(1))) {
            z2 = true;
        } else {
            if (num4 == num && c91044Mv.A0G == 1) {
                int iA06 = c91044Mv.A06();
                C84293vw c84293vw7 = c91044Mv.A0g;
                C84293vw c84293vw8 = c84293vw7.A04;
                if (c84293vw8 == null || !c84293vw8.A06 || (c84293vw2 = (c84293vw = c91044Mv.A0a).A04) == null || !c84293vw2.A06 || (c84293vw2.A01() - c84293vw.A02()) - (c84293vw8.A01() + c84293vw7.A02()) < iA06) {
                }
            }
            z2 = false;
        }
        if (c91044Mv.A01 > 0.0f) {
            if (!z) {
            }
        }
        if (z) {
        }
        return z2;
    }
}
