package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC92694Vo implements InterfaceC93224Yi {
    public int A00;
    public int A01;
    public C91044Mv A02;
    public C4Vn A03;
    public C4Vn A04;
    public C4OG A05;
    public C4VH A06;
    public Integer A07;
    public Integer A08;
    public boolean A09;

    public AbstractC92694Vo(C91044Mv c91044Mv) {
        C4OG c4og = new C4OG(this);
        c4og.A06 = this instanceof C4OL ? C0RG.A01 : C0RG.A0C;
        this.A05 = c4og;
        this.A01 = 0;
        this.A09 = false;
        this.A04 = new C4Vn(this);
        this.A03 = new C4Vn(this);
        this.A08 = C0RG.A00;
        this.A02 = c91044Mv;
    }

    public static int A01(C4Vn c4Vn) {
        return ((C4Vn) c4Vn.A08.get(0)).A02;
    }

    public static C91044Mv A02(AbstractList abstractList, int i) {
        return ((AbstractC92694Vo) abstractList.get(i)).A02;
    }

    public static final C4Vn A03(C84293vw c84293vw) {
        C84293vw c84293vw2 = c84293vw.A04;
        if (c84293vw2 == null) {
            return null;
        }
        C91044Mv c91044Mv = c84293vw2.A07;
        int iIntValue = c84293vw2.A08.intValue();
        if (iIntValue == 1) {
            return c91044Mv.A0k.A04;
        }
        if (iIntValue == 3) {
            return c91044Mv.A0k.A03;
        }
        if (iIntValue == 2) {
            return c91044Mv.A0l.A04;
        }
        if (iIntValue == 5) {
            return c91044Mv.A0l.A00;
        }
        if (iIntValue == 4) {
            return c91044Mv.A0l.A03;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        if (r1 != 4) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4Vn A04(C84293vw c84293vw, int i) {
        C84293vw c84293vw2 = c84293vw.A04;
        if (c84293vw2 != null) {
            C91044Mv c91044Mv = c84293vw2.A07;
            AbstractC92694Vo abstractC92694Vo = i == 0 ? c91044Mv.A0k : c91044Mv.A0l;
            int iIntValue = c84293vw2.A08.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    if (iIntValue != 2) {
                    }
                }
                return abstractC92694Vo.A03;
            }
            return abstractC92694Vo.A04;
        }
        return null;
    }

    public static void A05(C84293vw c84293vw, C4Vn c4Vn, C4Vn c4Vn2) {
        A06(c4Vn, c4Vn2, -c84293vw.A02());
    }

    public static final void A06(C4Vn c4Vn, C4Vn c4Vn2, int i) {
        c4Vn.A08.add(c4Vn2);
        c4Vn.A00 = i;
        C4Vn.A00(c4Vn2, c4Vn);
    }

    public static void A07(C4Vn c4Vn, C4Vn c4Vn2, C4Vn c4Vn3) {
        C4Vn c4Vn4 = (C4Vn) c4Vn.A08.get(0);
        C4Vn c4Vn5 = (C4Vn) c4Vn2.A08.get(0);
        int i = c4Vn4.A02 + c4Vn.A00;
        int i2 = c4Vn5.A02 + c4Vn2.A00;
        c4Vn.A02(i);
        c4Vn2.A02(i2);
        c4Vn3.A02(i2 - i);
    }

    public static void A08(C4Vn c4Vn, Object obj, List list) {
        list.add(c4Vn);
        c4Vn.A08.add(obj);
    }

    private final int A09(int i, int i2) {
        int i3;
        int i4;
        C91044Mv c91044Mv = this.A02;
        if (i2 == 0) {
            i3 = c91044Mv.A0J;
            i4 = c91044Mv.A0L;
        } else {
            i3 = c91044Mv.A0I;
            i4 = c91044Mv.A0K;
        }
        int iMax = Math.max(i4, i);
        if (i3 > 0) {
            iMax = Math.min(i3, i);
        }
        return iMax != i ? iMax : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0E(C84293vw c84293vw, C84293vw c84293vw2, int i) {
        C4Vn c4Vn;
        int iA09;
        C4Vn c4VnA03 = A03(c84293vw);
        C4Vn c4VnA032 = A03(c84293vw2);
        if (c4VnA03.A0B && c4VnA032.A0B) {
            int iA02 = c4VnA03.A02 + c84293vw.A02();
            int iA022 = c4VnA032.A02 - c84293vw2.A02();
            int i2 = iA022 - iA02;
            C4OG c4og = this.A05;
            if (!c4og.A0B) {
                Integer num = this.A07;
                Integer num2 = C0RG.A0C;
                if (num == num2) {
                    int i3 = i2;
                    int i4 = this.A00;
                    if (i4 == 0) {
                        iA09 = A09(i3, i);
                        c4og.A02(iA09);
                    } else {
                        if (i4 == 1) {
                            iA09 = Math.min(A09(c4og.A00, i), i2);
                        } else if (i4 == 2) {
                            C91044Mv c91044Mv = this.A02;
                            C91044Mv c91044Mv2 = c91044Mv.A0h;
                            if (c91044Mv2 != null) {
                                if ((i == 0 ? c91044Mv2.A0k : c91044Mv2.A0l).A05.A0B) {
                                    i3 = (int) ((r2.A02 * (i == 0 ? c91044Mv.A04 : c91044Mv.A03)) + 0.5f);
                                    iA09 = A09(i3, i);
                                }
                            }
                        } else if (i4 == 3) {
                            C91044Mv c91044Mv3 = this.A02;
                            AbstractC92694Vo abstractC92694Vo = c91044Mv3.A0k;
                            if (abstractC92694Vo.A07 == num2 && abstractC92694Vo.A00 == 3) {
                                C4OJ c4oj = c91044Mv3.A0l;
                                if (c4oj.A07 != num2 || ((AbstractC92694Vo) c4oj).A00 != 3) {
                                }
                            } else {
                                if (i == 0) {
                                    abstractC92694Vo = c91044Mv3.A0l;
                                }
                                C4OG c4og2 = abstractC92694Vo.A05;
                                if (c4og2.A0B) {
                                    float f = c91044Mv3.A01;
                                    float f2 = c4og2.A02;
                                    iA09 = (int) ((i == 1 ? f2 / f : f2 * f) + 0.5f);
                                }
                            }
                        }
                        c4og.A02(iA09);
                    }
                }
            }
            if (c4og.A0B) {
                if (c4og.A02 == i2) {
                    this.A04.A02(iA02);
                    c4Vn = this.A03;
                } else {
                    C91044Mv c91044Mv4 = this.A02;
                    float f3 = i == 0 ? c91044Mv4.A02 : c91044Mv4.A06;
                    if (c4VnA03 == c4VnA032) {
                        iA02 = c4VnA03.A02;
                        iA022 = c4VnA032.A02;
                        f3 = 0.5f;
                    }
                    C4Vn c4Vn2 = this.A04;
                    c4Vn2.A02((int) (iA02 + 0.5f + (((iA022 - iA02) - r1) * f3)));
                    c4Vn = this.A03;
                    iA022 = c4Vn2.A02 + c4og.A02;
                }
                c4Vn.A02(iA022);
            }
        }
    }

    private final void A0F(C4Vn c4Vn, C4Vn c4Vn2, C4OG c4og, int i) {
        List list = c4Vn.A08;
        list.add(c4Vn2);
        list.add(this.A05);
        c4Vn.A01 = i;
        c4Vn.A04 = c4og;
        C4Vn.A00(c4Vn2, c4Vn);
        C4Vn.A00(c4og, c4Vn);
    }

    public long A0A() {
        if (!(this instanceof C4OK)) {
            if (this.A05.A0B) {
                return r1.A02;
            }
            return 0L;
        }
        ArrayList arrayList = ((C4OK) this).A01;
        int size = arrayList.size();
        long jA0A = 0;
        for (int i = 0; i < size; i++) {
            jA0A = jA0A + r7.A04.A00 + ((AbstractC92694Vo) arrayList.get(i)).A0A() + r7.A03.A00;
        }
        return jA0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B() {
        C4Vn c4VnA04;
        int iA02;
        C91044Mv c91044MvA02;
        C84293vw c84293vw;
        C91044Mv c91044MvA022;
        List list;
        AbstractC92694Vo abstractC92694Vo;
        List list2;
        AbstractC92694Vo abstractC92694Vo2;
        C91044Mv c91044Mv;
        C91044Mv c91044Mv2;
        Integer num;
        C4Vn c4Vn;
        C4Vn c4Vn2;
        int iA022;
        int i;
        C84293vw c84293vw2;
        C91044Mv c91044Mv3;
        C4Vn c4VnA03;
        C4Vn c4Vn3;
        int iA08;
        C4Vn c4Vn4;
        C84293vw c84293vw3;
        List list3;
        InterfaceC93224Yi interfaceC93224Yi;
        C4Vn c4Vn5;
        C4Vn c4VnA032;
        int iA082;
        C91044Mv c91044Mv4;
        Integer num2;
        C91044Mv c91044Mv5;
        C91044Mv c91044Mv6;
        C4Vn c4Vn6;
        C4Vn c4Vn7;
        int i2;
        C91044Mv c91044Mv7;
        C4Vn c4VnA033;
        C4Vn c4Vn8;
        int iA09;
        C4Vn c4Vn9;
        C4Vn c4Vn10;
        C4OG c4og;
        Integer num3;
        Integer num4;
        AbstractC92694Vo abstractC92694Vo3;
        C4Vn c4VnA034;
        C4Vn c4Vn11;
        int iA092;
        C4Vn c4Vn12;
        int i3;
        C91044Mv c91044Mv8;
        if (this instanceof C4OJ) {
            C4OJ c4oj = (C4OJ) this;
            C91044Mv c91044Mv9 = c4oj.A02;
            if (c91044Mv9.A0u) {
                c4oj.A05.A02(c91044Mv9.A06());
            }
            C4OG c4og2 = c4oj.A05;
            if (c4og2.A0B) {
                if (c4oj.A07 == C0RG.A0N && (c91044Mv6 = (c91044Mv5 = c4oj.A02).A0h) != null && c91044Mv6.A11[1] == C0RG.A00) {
                    A06(c4oj.A04, c91044Mv6.A0l.A04, c91044Mv5.A0g.A02());
                    c4Vn6 = c4oj.A03;
                    c4Vn7 = c91044Mv6.A0l.A03;
                    i2 = -c4oj.A02.A0a.A02();
                }
                A06(c4Vn6, c4Vn7, i2);
                return;
            }
            C91044Mv c91044Mv10 = c4oj.A02;
            Integer num5 = c91044Mv10.A11[1];
            c4oj.A07 = num5;
            if (c91044Mv10.A0p) {
                C4OF c4of = new C4OF(c4oj);
                c4of.A06 = C0RG.A0C;
                c4oj.A01 = c4of;
            }
            if (num5 != C0RG.A0C) {
                if (num5 == C0RG.A0N && (c91044Mv8 = c91044Mv10.A0h) != null && c91044Mv8.A11[1] == C0RG.A00) {
                    int iA06 = c91044Mv8.A06();
                    int iA023 = c91044Mv10.A0g.A02();
                    int iA024 = (iA06 - iA023) - c91044Mv10.A0a.A02();
                    A06(c4oj.A04, c91044Mv8.A0l.A04, iA023);
                    A05(c4oj.A02.A0a, c4oj.A03, c91044Mv8.A0l.A03);
                    c4og2.A02(iA024);
                    return;
                }
                if (num5 == C0RG.A00) {
                    c4og2.A02(c91044Mv10.A06());
                }
            }
            boolean z = c4og2.A0B;
            if (z) {
                C91044Mv c91044Mv11 = c4oj.A02;
                if (c91044Mv11.A0u) {
                    C84293vw[] c84293vwArr = c91044Mv11.A0y;
                    C84293vw c84293vw4 = c84293vwArr[2];
                    C84293vw c84293vw5 = c84293vw4.A04;
                    if (c84293vw5 != null) {
                        C84293vw c84293vw6 = c84293vwArr[3];
                        if (c84293vw6.A04 == null) {
                            if (c84293vw5 != null) {
                                c4VnA034 = A03(c84293vw4);
                                if (c4VnA034 == null) {
                                    return;
                                }
                                c4Vn11 = c4oj.A04;
                                iA092 = c84293vw4.A02();
                            } else {
                                C84293vw c84293vw7 = c84293vwArr[3];
                                if (c84293vw7.A04 != null) {
                                    C4Vn c4VnA035 = A03(c84293vw7);
                                    if (c4VnA035 != null) {
                                        c4Vn11 = c4oj.A03;
                                        A05(c84293vw7, c4Vn11, c4VnA035);
                                        c4Vn12 = c4oj.A04;
                                        i3 = -c4og2.A02;
                                        A06(c4Vn12, c4Vn11, i3);
                                    }
                                } else {
                                    C84293vw c84293vw8 = c84293vwArr[4];
                                    if (c84293vw8.A04 != null) {
                                        C4Vn c4VnA036 = A03(c84293vw8);
                                        if (c4VnA036 == null) {
                                            return;
                                        }
                                        C4Vn c4Vn13 = c4oj.A00;
                                        A06(c4Vn13, c4VnA036, 0);
                                        c4Vn7 = c4oj.A04;
                                        A06(c4Vn7, c4Vn13, -c4oj.A02.A08);
                                        c4Vn6 = c4oj.A03;
                                        i2 = c4og2.A02;
                                    } else {
                                        if ((c91044Mv11 instanceof InterfaceC93144Ya) || c91044Mv11.A0h == null || c91044Mv11.A0A(C0RG.A0u).A04 != null) {
                                            return;
                                        }
                                        C91044Mv c91044Mv12 = c4oj.A02;
                                        c4VnA034 = c91044Mv12.A0h.A0l.A04;
                                        c4Vn11 = c4oj.A04;
                                        iA092 = c91044Mv12.A09();
                                    }
                                }
                            }
                            A06(c4Vn11, c4VnA034, iA092);
                            c4Vn12 = c4oj.A03;
                            i3 = c4og2.A02;
                            A06(c4Vn12, c4Vn11, i3);
                        } else if (c91044Mv11.A0R()) {
                            c4oj.A04.A00 = c84293vw4.A02();
                            c4oj.A03.A00 = -c84293vw6.A02();
                        } else {
                            C4Vn c4VnA037 = A03(c84293vw4);
                            if (c4VnA037 != null) {
                                A06(c4oj.A04, c4VnA037, c84293vw4.A02());
                            }
                            C84293vw c84293vw9 = c4oj.A02.A0y[3];
                            C4Vn c4VnA038 = A03(c84293vw9);
                            if (c4VnA038 != null) {
                                A05(c84293vw9, c4oj.A03, c4VnA038);
                            }
                            c4oj.A04.A09 = true;
                            c4oj.A03.A09 = true;
                        }
                        C91044Mv c91044Mv13 = c4oj.A02;
                        if (!c91044Mv13.A0p) {
                            return;
                        }
                        c4Vn6 = c4oj.A00;
                        c4Vn7 = c4oj.A04;
                        i2 = c91044Mv13.A08;
                    }
                    A06(c4Vn6, c4Vn7, i2);
                    return;
                }
            }
            if (z || c4oj.A07 != C0RG.A0C) {
                C4Vn.A00(c4og2, c4oj);
                if (c4og2.A0B) {
                    c4oj.DHV();
                }
            } else {
                C91044Mv c91044Mv14 = c4oj.A02;
                int i4 = c91044Mv14.A0G;
                if (i4 == 2) {
                    C91044Mv c91044Mv15 = c91044Mv14.A0h;
                    if (c91044Mv15 != null) {
                        abstractC92694Vo3 = c91044Mv15.A0l;
                        C4OG c4og3 = abstractC92694Vo3.A05;
                        c4og2.A08.add(c4og3);
                        C4Vn.A00(c4og3, c4og2);
                        c4og2.A09 = true;
                        List list4 = c4og2.A07;
                        list4.add(c4oj.A04);
                        list4.add(c4oj.A03);
                    }
                } else if (i4 == 3 && !c91044Mv14.A0R() && c91044Mv14.A0H != 3) {
                    abstractC92694Vo3 = c91044Mv14.A0k;
                    C4OG c4og32 = abstractC92694Vo3.A05;
                    c4og2.A08.add(c4og32);
                    C4Vn.A00(c4og32, c4og2);
                    c4og2.A09 = true;
                    List list42 = c4og2.A07;
                    list42.add(c4oj.A04);
                    list42.add(c4oj.A03);
                }
            }
            C91044Mv c91044Mv16 = c4oj.A02;
            C84293vw[] c84293vwArr2 = c91044Mv16.A0y;
            C84293vw c84293vw10 = c84293vwArr2[2];
            C84293vw c84293vw11 = c84293vw10.A04;
            if (c84293vw11 != null) {
                C84293vw c84293vw12 = c84293vwArr2[3];
                if (c84293vw12.A04 != null) {
                    if (c91044Mv16.A0R()) {
                        c4oj.A04.A00 = c84293vw10.A02();
                        c4oj.A03.A00 = -c84293vw12.A02();
                    } else {
                        C4Vn c4VnA039 = A03(c84293vw10);
                        C4Vn c4VnA0310 = A03(c84293vw12);
                        if (c4VnA039 != null) {
                            C4Vn.A00(c4VnA039, c4oj);
                            if (c4VnA039.A0B) {
                                c4oj.DHV();
                            }
                        }
                        if (c4VnA0310 != null) {
                            C4Vn.A00(c4VnA0310, c4oj);
                            if (c4VnA0310.A0B) {
                                c4oj.DHV();
                            }
                        }
                        c4oj.A08 = C0RG.A0N;
                    }
                } else if (c84293vw11 != null) {
                    c4VnA033 = A03(c84293vw10);
                    if (c4VnA033 != null) {
                        c4Vn8 = c4oj.A04;
                        iA09 = c84293vw10.A02();
                        A06(c4Vn8, c4VnA033, iA09);
                        c4oj.A0F(c4oj.A03, c4Vn8, c4og2, 1);
                        if (c4oj.A02.A0p) {
                            c4oj.A0F(c4oj.A00, c4Vn8, c4oj.A01, 1);
                        }
                        num3 = c4oj.A07;
                        num4 = C0RG.A0C;
                        if (num3 == num4) {
                            C91044Mv c91044Mv17 = c4oj.A02;
                            if (c91044Mv17.A01 > 0.0f) {
                                C4OL c4ol = c91044Mv17.A0k;
                                if (c4ol.A07 == num4) {
                                    C4Vn.A00(c4ol.A05, c4og2);
                                    c4og2.A08.add(c4oj.A02.A0k.A05);
                                    c4og2.A03 = c4oj;
                                }
                            }
                        }
                    }
                } else {
                    C84293vw c84293vw13 = c84293vwArr2[3];
                    if (c84293vw13.A04 != null) {
                        C4Vn c4VnA0311 = A03(c84293vw13);
                        if (c4VnA0311 != null) {
                            C4Vn c4Vn14 = c4oj.A03;
                            A05(c84293vw13, c4Vn14, c4VnA0311);
                            c4oj.A0F(c4oj.A04, c4Vn14, c4og2, -1);
                        }
                    } else {
                        C84293vw c84293vw14 = c84293vwArr2[4];
                        if (c84293vw14.A04 != null) {
                            C4Vn c4VnA0312 = A03(c84293vw14);
                            if (c4VnA0312 != null) {
                                C4Vn c4Vn15 = c4oj.A00;
                                A06(c4Vn15, c4VnA0312, 0);
                                c4Vn9 = c4oj.A04;
                                c4oj.A0F(c4Vn9, c4Vn15, c4oj.A01, -1);
                                c4Vn10 = c4oj.A03;
                                c4og = c4og2;
                                c4oj.A0F(c4Vn10, c4Vn9, c4og, 1);
                            }
                        } else if (!(c91044Mv16 instanceof InterfaceC93144Ya) && (c91044Mv7 = c91044Mv16.A0h) != null) {
                            c4VnA033 = c91044Mv7.A0l.A04;
                            c4Vn8 = c4oj.A04;
                            iA09 = c91044Mv16.A09();
                            A06(c4Vn8, c4VnA033, iA09);
                            c4oj.A0F(c4oj.A03, c4Vn8, c4og2, 1);
                            if (c4oj.A02.A0p) {
                            }
                            num3 = c4oj.A07;
                            num4 = C0RG.A0C;
                            if (num3 == num4) {
                            }
                        }
                    }
                }
                if (c4oj.A02.A0p) {
                    c4Vn10 = c4oj.A00;
                    c4Vn9 = c4oj.A04;
                    c4og = c4oj.A01;
                    c4oj.A0F(c4Vn10, c4Vn9, c4og, 1);
                }
            }
            if (c4og2.A08.size() == 0) {
                c4og2.A0A = true;
                return;
            }
            return;
        }
        if (!(this instanceof C4OL)) {
            if (this instanceof C4OI) {
                C91044Mv c91044Mv18 = this.A02;
                if (c91044Mv18 instanceof C125635vj) {
                    C4Vn c4Vn16 = this.A04;
                    c4Vn16.A09 = true;
                    C125635vj c125635vj = (C125635vj) c91044Mv18;
                    int i5 = c125635vj.A00;
                    boolean z2 = c125635vj.A02;
                    int i6 = 0;
                    if (i5 == 0) {
                        c4Vn16.A06 = C0RG.A0N;
                        while (i6 < ((C4OE) c125635vj).A00) {
                            C91044Mv c91044Mv19 = ((C4OE) c125635vj).A01[i6];
                            if (z2 || c91044Mv19.A0R != 8) {
                                C4Vn c4Vn17 = c91044Mv19.A0k.A04;
                                A08(c4Vn16, c4Vn17, c4Vn17.A07);
                            }
                            i6++;
                        }
                    } else {
                        if (i5 != 1) {
                            if (i5 == 2) {
                                c4Vn16.A06 = C0RG.A0j;
                                while (i6 < ((C4OE) c125635vj).A00) {
                                    C91044Mv c91044Mv20 = ((C4OE) c125635vj).A01[i6];
                                    if (z2 || c91044Mv20.A0R != 8) {
                                        C4Vn c4Vn18 = c91044Mv20.A0l.A04;
                                        A08(c4Vn16, c4Vn18, c4Vn18.A07);
                                    }
                                    i6++;
                                }
                            } else {
                                if (i5 != 3) {
                                    return;
                                }
                                c4Vn16.A06 = C0RG.A0u;
                                while (i6 < ((C4OE) c125635vj).A00) {
                                    C91044Mv c91044Mv21 = ((C4OE) c125635vj).A01[i6];
                                    if (z2 || c91044Mv21.A0R != 8) {
                                        C4Vn c4Vn19 = c91044Mv21.A0l.A03;
                                        A08(c4Vn16, c4Vn19, c4Vn19.A07);
                                    }
                                    i6++;
                                }
                            }
                            C4Vn c4Vn20 = this.A02.A0l.A04;
                            list2 = c4Vn16.A07;
                            A08(c4Vn20, c4Vn16, list2);
                            abstractC92694Vo2 = this.A02.A0l;
                            A08(abstractC92694Vo2.A03, c4Vn16, list2);
                            return;
                        }
                        c4Vn16.A06 = C0RG.A0Y;
                        while (i6 < ((C4OE) c125635vj).A00) {
                            C91044Mv c91044Mv22 = ((C4OE) c125635vj).A01[i6];
                            if (z2 || c91044Mv22.A0R != 8) {
                                C4Vn c4Vn21 = c91044Mv22.A0k.A03;
                                A08(c4Vn16, c4Vn21, c4Vn21.A07);
                            }
                            i6++;
                        }
                    }
                    C4Vn c4Vn22 = this.A02.A0k.A04;
                    list2 = c4Vn16.A07;
                    A08(c4Vn22, c4Vn16, list2);
                    abstractC92694Vo2 = this.A02.A0k;
                    A08(abstractC92694Vo2.A03, c4Vn16, list2);
                    return;
                }
                return;
            }
            if (this instanceof C4OH) {
                C91044Mv c91044Mv23 = this.A02;
                C125625vi c125625vi = (C125625vi) c91044Mv23;
                int i7 = c125625vi.A02;
                int i8 = c125625vi.A03;
                int i9 = c125625vi.A01;
                C4Vn c4Vn23 = this.A04;
                if (i9 == 1) {
                    if (i7 != -1) {
                        c4Vn23.A08.add(c91044Mv23.A0h.A0k.A04);
                        C4Vn.A00(this.A02.A0h.A0k.A04, c4Vn23);
                    } else if (i8 != -1) {
                        c4Vn23.A08.add(c91044Mv23.A0h.A0k.A03);
                        C4Vn.A00(this.A02.A0h.A0k.A03, c4Vn23);
                        i7 = -i8;
                    } else {
                        c4Vn23.A09 = true;
                        c4Vn23.A08.add(c91044Mv23.A0h.A0k.A03);
                        C4Vn.A00(this.A02.A0h.A0k.A03, c4Vn23);
                        C4Vn c4Vn24 = this.A02.A0k.A04;
                        list = c4Vn23.A07;
                        A08(c4Vn24, c4Vn23, list);
                        abstractC92694Vo = this.A02.A0k;
                    }
                    c4Vn23.A00 = i7;
                    C4Vn c4Vn242 = this.A02.A0k.A04;
                    list = c4Vn23.A07;
                    A08(c4Vn242, c4Vn23, list);
                    abstractC92694Vo = this.A02.A0k;
                } else {
                    if (i7 != -1) {
                        c4Vn23.A08.add(c91044Mv23.A0h.A0l.A04);
                        C4Vn.A00(this.A02.A0h.A0l.A04, c4Vn23);
                    } else if (i8 != -1) {
                        c4Vn23.A08.add(c91044Mv23.A0h.A0l.A03);
                        C4Vn.A00(this.A02.A0h.A0l.A03, c4Vn23);
                        i7 = -i8;
                    } else {
                        c4Vn23.A09 = true;
                        c4Vn23.A08.add(c91044Mv23.A0h.A0l.A03);
                        C4Vn.A00(this.A02.A0h.A0l.A03, c4Vn23);
                        C4Vn c4Vn25 = this.A02.A0l.A04;
                        list = c4Vn23.A07;
                        A08(c4Vn25, c4Vn23, list);
                        abstractC92694Vo = this.A02.A0l;
                    }
                    c4Vn23.A00 = i7;
                    C4Vn c4Vn252 = this.A02.A0l.A04;
                    list = c4Vn23.A07;
                    A08(c4Vn252, c4Vn23, list);
                    abstractC92694Vo = this.A02.A0l;
                }
                A08(abstractC92694Vo.A03, c4Vn23, list);
                return;
            }
            C4OK c4ok = (C4OK) this;
            ArrayList arrayList = c4ok.A01;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC92694Vo) it.next()).A0B();
            }
            int size = arrayList.size();
            if (size >= 1) {
                C91044Mv c91044MvA023 = A02(arrayList, 0);
                C91044Mv c91044MvA024 = A02(arrayList, size - 1);
                if (((AbstractC92694Vo) c4ok).A01 == 0) {
                    C84293vw c84293vw15 = c91044MvA023.A0e;
                    C84293vw c84293vw16 = c91044MvA024.A0f;
                    C4Vn c4VnA042 = A04(c84293vw15, 0);
                    int iA025 = c84293vw15.A02();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= arrayList.size()) {
                            break;
                        }
                        C91044Mv c91044MvA025 = A02(arrayList, i10);
                        if (c91044MvA025.A0R != 8) {
                            iA025 = c91044MvA025.A0e.A02();
                            break;
                        }
                        i10++;
                    }
                    if (c4VnA042 != null) {
                        A06(c4ok.A04, c4VnA042, iA025);
                    }
                    c4VnA04 = A04(c84293vw16, 0);
                    iA02 = c84293vw16.A02();
                    int size2 = arrayList.size();
                    do {
                        size2--;
                        if (size2 < 0) {
                            break;
                        } else {
                            c91044MvA022 = A02(arrayList, size2);
                        }
                    } while (c91044MvA022.A0R == 8);
                    c84293vw = c91044MvA022.A0f;
                    iA02 = c84293vw.A02();
                } else {
                    C84293vw c84293vw17 = c91044MvA023.A0g;
                    C84293vw c84293vw18 = c91044MvA024.A0a;
                    C4Vn c4VnA043 = A04(c84293vw17, 1);
                    int iA026 = c84293vw17.A02();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayList.size()) {
                            break;
                        }
                        C91044Mv c91044MvA026 = A02(arrayList, i11);
                        if (c91044MvA026.A0R != 8) {
                            iA026 = c91044MvA026.A0g.A02();
                            break;
                        }
                        i11++;
                    }
                    if (c4VnA043 != null) {
                        A06(c4ok.A04, c4VnA043, iA026);
                    }
                    c4VnA04 = A04(c84293vw18, 1);
                    iA02 = c84293vw18.A02();
                    int size3 = arrayList.size();
                    do {
                        size3--;
                        if (size3 < 0) {
                            break;
                        } else {
                            c91044MvA02 = A02(arrayList, size3);
                        }
                    } while (c91044MvA02.A0R == 8);
                    c84293vw = c91044MvA02.A0a;
                    iA02 = c84293vw.A02();
                }
                if (c4VnA04 != null) {
                    A06(c4ok.A03, c4VnA04, -iA02);
                }
                c4ok.A04.A03 = c4ok;
                c4ok.A03.A03 = c4ok;
                return;
            }
            return;
        }
        C91044Mv c91044Mv24 = this.A02;
        if (c91044Mv24.A0u) {
            this.A05.A02(c91044Mv24.A07());
        }
        C4OG c4og4 = this.A05;
        if (c4og4.A0B) {
            Integer num6 = this.A07;
            Integer num7 = C0RG.A0N;
            if (num6 == num7 && (c91044Mv2 = (c91044Mv = this.A02).A0h) != null && ((num = c91044Mv2.A11[0]) == C0RG.A00 || num == num7)) {
                A06(this.A04, c91044Mv2.A0k.A04, c91044Mv.A0e.A02());
                c4Vn = this.A03;
                c4Vn2 = c91044Mv2.A0k.A03;
                iA022 = this.A02.A0f.A02();
            }
            i = -iA022;
            A06(c4Vn, c4Vn2, i);
            return;
        }
        C91044Mv c91044Mv25 = this.A02;
        Integer num8 = c91044Mv25.A11[0];
        this.A07 = num8;
        if (num8 != C0RG.A0C) {
            Integer num9 = C0RG.A0N;
            if (num8 == num9 && (c91044Mv4 = c91044Mv25.A0h) != null && ((num2 = c91044Mv4.A11[0]) == C0RG.A00 || num2 == num9)) {
                int iA07 = c91044Mv4.A07();
                int iA027 = c91044Mv25.A0e.A02();
                int iA028 = (iA07 - iA027) - c91044Mv25.A0f.A02();
                A06(this.A04, c91044Mv4.A0k.A04, iA027);
                A05(this.A02.A0f, this.A03, c91044Mv4.A0k.A03);
                c4og4.A02(iA028);
                return;
            }
            if (num8 == C0RG.A00) {
                c4og4.A02(c91044Mv25.A07());
            }
        }
        int i12 = 1;
        if (c4og4.A0B) {
            C91044Mv c91044Mv26 = this.A02;
            if (c91044Mv26.A0u) {
                C84293vw[] c84293vwArr3 = c91044Mv26.A0y;
                c84293vw2 = c84293vwArr3[0];
                C84293vw c84293vw19 = c84293vw2.A04;
                if (c84293vw19 != null) {
                    c84293vw3 = c84293vwArr3[1];
                    if (c84293vw3.A04 != null) {
                        if (!c91044Mv26.A0Q()) {
                            C4Vn c4VnA0313 = A03(c84293vw2);
                            if (c4VnA0313 != null) {
                                A06(this.A04, c4VnA0313, c84293vw2.A02());
                            }
                            C84293vw c84293vw20 = this.A02.A0y[1];
                            C4Vn c4VnA0314 = A03(c84293vw20);
                            if (c4VnA0314 != null) {
                                A05(c84293vw20, this.A03, c4VnA0314);
                            }
                            this.A04.A09 = true;
                            this.A03.A09 = true;
                            return;
                        }
                    }
                }
                if (c84293vw19 != null) {
                    c4VnA032 = A03(c84293vw2);
                    if (c4VnA032 == null) {
                        return;
                    }
                    c4Vn2 = this.A04;
                    iA082 = c84293vw2.A02();
                } else {
                    C84293vw c84293vw21 = c84293vwArr3[1];
                    if (c84293vw21.A04 != null) {
                        C4Vn c4VnA0315 = A03(c84293vw21);
                        if (c4VnA0315 != null) {
                            c4Vn2 = this.A03;
                            A05(c84293vw21, c4Vn2, c4VnA0315);
                            c4Vn = this.A04;
                            iA022 = c4og4.A02;
                            i = -iA022;
                            A06(c4Vn, c4Vn2, i);
                            return;
                        }
                        return;
                    }
                    if ((c91044Mv26 instanceof InterfaceC93144Ya) || c91044Mv26.A0h == null || c91044Mv26.A0A(C0RG.A0u).A04 != null) {
                        return;
                    }
                    C91044Mv c91044Mv27 = this.A02;
                    c4VnA032 = c91044Mv27.A0h.A0k.A04;
                    c4Vn2 = this.A04;
                    iA082 = c91044Mv27.A08();
                }
                A06(c4Vn2, c4VnA032, iA082);
                c4Vn = this.A03;
                i = c4og4.A02;
                A06(c4Vn, c4Vn2, i);
                return;
            }
            if (this.A07 == C0RG.A0C) {
                C91044Mv c91044Mv28 = this.A02;
                int i13 = c91044Mv28.A0H;
                if (i13 == 2) {
                    C91044Mv c91044Mv29 = c91044Mv28.A0h;
                    if (c91044Mv29 != null) {
                        C4OG c4og5 = c91044Mv29.A0l.A05;
                        c4og4.A08.add(c4og5);
                        C4Vn.A00(c4og5, c4og4);
                        c4og4.A09 = true;
                        list3 = c4og4.A07;
                        list3.add(this.A04);
                        interfaceC93224Yi = this.A03;
                        list3.add(interfaceC93224Yi);
                    }
                } else if (i13 == 3) {
                    if (c91044Mv28.A0G == 3) {
                        this.A04.A03 = this;
                        this.A03.A03 = this;
                        C4OJ c4oj2 = c91044Mv28.A0l;
                        c4oj2.A04.A03 = this;
                        c4oj2.A03.A03 = this;
                        c4og4.A03 = this;
                        if (c91044Mv28.A0R()) {
                            List list5 = c4og4.A08;
                            list5.add(c4oj2.A05);
                            C4Vn.A00(this.A02.A0l.A05, c4og4);
                            C4OJ c4oj3 = this.A02.A0l;
                            c4oj3.A05.A03 = this;
                            list5.add(c4oj3.A04);
                            list5.add(this.A02.A0l.A03);
                            C4Vn.A00(this.A02.A0l.A04, c4og4);
                            list3 = this.A02.A0l.A03.A07;
                            interfaceC93224Yi = c4og4;
                            list3.add(interfaceC93224Yi);
                        } else {
                            boolean zA0Q = c91044Mv28.A0Q();
                            c4Vn5 = c4oj2.A05;
                            if (zA0Q) {
                                c4Vn5.A08.add(c4og4);
                                list3 = c4og4.A07;
                                interfaceC93224Yi = this.A02.A0l.A05;
                                list3.add(interfaceC93224Yi);
                            }
                        }
                    } else {
                        C4OG c4og6 = c91044Mv28.A0l.A05;
                        c4og4.A08.add(c4og6);
                        C4Vn.A00(c4og6, c4og4);
                        C4Vn.A00(this.A02.A0l.A04, c4og4);
                        C4Vn.A00(this.A02.A0l.A03, c4og4);
                        c4og4.A09 = true;
                        List list6 = c4og4.A07;
                        C4Vn c4Vn26 = this.A04;
                        list6.add(c4Vn26);
                        c4Vn5 = this.A03;
                        list6.add(c4Vn5);
                        c4Vn26.A08.add(c4og4);
                    }
                    list3 = c4Vn5.A08;
                    interfaceC93224Yi = c4og4;
                    list3.add(interfaceC93224Yi);
                }
            }
            C91044Mv c91044Mv30 = this.A02;
            C84293vw[] c84293vwArr4 = c91044Mv30.A0y;
            c84293vw2 = c84293vwArr4[0];
            C84293vw c84293vw22 = c84293vw2.A04;
            if (c84293vw22 != null) {
                c84293vw3 = c84293vwArr4[1];
                if (c84293vw3.A04 != null) {
                    if (!c91044Mv30.A0Q()) {
                        C4Vn c4VnA0316 = A03(c84293vw2);
                        C4Vn c4VnA0317 = A03(c84293vw3);
                        if (c4VnA0316 != null) {
                            C4Vn.A00(c4VnA0316, this);
                            if (c4VnA0316.A0B) {
                                DHV();
                            }
                        }
                        if (c4VnA0317 != null) {
                            C4Vn.A00(c4VnA0317, this);
                            if (c4VnA0317.A0B) {
                                DHV();
                            }
                        }
                        this.A08 = C0RG.A0N;
                        return;
                    }
                }
            }
            if (c84293vw22 != null) {
                c4VnA03 = A03(c84293vw2);
                if (c4VnA03 == null) {
                    return;
                }
                c4Vn3 = this.A04;
                iA08 = c84293vw2.A02();
            } else {
                C84293vw c84293vw23 = c84293vwArr4[1];
                if (c84293vw23.A04 != null) {
                    C4Vn c4VnA0318 = A03(c84293vw23);
                    if (c4VnA0318 != null) {
                        c4Vn3 = this.A03;
                        A05(c84293vw23, c4Vn3, c4VnA0318);
                        c4Vn4 = this.A04;
                        i12 = -1;
                        A0F(c4Vn4, c4Vn3, c4og4, i12);
                        return;
                    }
                    return;
                }
                if ((c91044Mv30 instanceof InterfaceC93144Ya) || (c91044Mv3 = c91044Mv30.A0h) == null) {
                    return;
                }
                c4VnA03 = c91044Mv3.A0k.A04;
                c4Vn3 = this.A04;
                iA08 = c91044Mv30.A08();
            }
            A06(c4Vn3, c4VnA03, iA08);
            c4Vn4 = this.A03;
            A0F(c4Vn4, c4Vn3, c4og4, i12);
            return;
        }
        this.A04.A00 = c84293vw2.A02();
        this.A03.A00 = -c84293vw3.A02();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004e, code lost:
    
        if (r2 == 1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C() {
        C91044Mv c91044Mv;
        int i;
        C4Vn c4Vn;
        if (!(this instanceof C4OJ)) {
            if (this instanceof C4OL) {
                C4Vn c4Vn2 = this.A04;
                if (c4Vn2.A0B) {
                    this.A02.A0V = c4Vn2.A02;
                    return;
                }
                return;
            }
            if (this instanceof C4OI) {
                c91044Mv = this.A02;
                if (!(c91044Mv instanceof C125635vj)) {
                    return;
                }
                int i2 = ((C125635vj) c91044Mv).A00;
                if (i2 == 0 || i2 == 1) {
                    i = this.A04.A02;
                } else {
                    c4Vn = this.A04;
                }
            } else if (this instanceof C4OH) {
                c91044Mv = this.A02;
                int i3 = ((C125625vi) c91044Mv).A01;
                i = this.A04.A02;
            } else {
                C4OK c4ok = (C4OK) this;
                int i4 = 0;
                while (true) {
                    ArrayList arrayList = c4ok.A01;
                    if (i4 >= arrayList.size()) {
                        return;
                    }
                    ((AbstractC92694Vo) arrayList.get(i4)).A0C();
                    i4++;
                }
            }
            c91044Mv.A0V = i;
            return;
        }
        c4Vn = this.A04;
        if (!c4Vn.A0B) {
            return;
        } else {
            c91044Mv = this.A02;
        }
        i = c4Vn.A02;
        c91044Mv.A0W = i;
    }

    public void A0D() {
        if (this instanceof C4OJ) {
            C4OJ c4oj = (C4OJ) this;
            c4oj.A06 = null;
            c4oj.A04.A01();
            c4oj.A03.A01();
            c4oj.A00.A01();
            c4oj.A05.A01();
            c4oj.A09 = false;
            return;
        }
        if (this instanceof C4OL) {
            this.A06 = null;
            this.A04.A01();
            this.A03.A01();
            this.A05.A01();
            this.A09 = false;
            return;
        }
        if (this instanceof C4OI) {
            this.A06 = null;
        } else if (!(this instanceof C4OH)) {
            C4OK c4ok = (C4OK) this;
            c4ok.A06 = null;
            Iterator it = c4ok.A01.iterator();
            while (it.hasNext()) {
                ((AbstractC92694Vo) it.next()).A0D();
            }
            return;
        }
        this.A04.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0G() {
        boolean z;
        int i;
        if (this instanceof C4OJ) {
            z = true;
            if (this.A07 == C0RG.A0C) {
                i = this.A02.A0G;
                if (i == 0) {
                    return false;
                }
            }
        } else {
            if (!(this instanceof C4OL)) {
                if ((this instanceof C4OI) || (this instanceof C4OH)) {
                    return false;
                }
                ArrayList arrayList = ((C4OK) this).A01;
                int size = arrayList.size();
                z = false;
                for (int i2 = 0; i2 < size; i2++) {
                    if (((AbstractC92694Vo) arrayList.get(i2)).A0G()) {
                    }
                }
                return true;
            }
            z = true;
            if (this.A07 == C0RG.A0C) {
                i = this.A02.A0H;
                if (i == 0) {
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0289, code lost:
    
        if (r10 != false) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x060f A[PHI: r1 r4
      0x060f: PHI (r1v5 int) = (r1v4 int), (r1v28 int), (r1v28 int) binds: [B:304:0x0544, B:349:0x0607, B:350:0x0609] A[DONT_GENERATE, DONT_INLINE]
      0x060f: PHI (r4v2 int) = (r4v1 int), (r4v13 int), (r4v13 int) binds: [B:304:0x0544, B:349:0x0607, B:350:0x0609] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0694 A[PHI: r11
      0x0694: PHI (r11v13 int) = (r11v12 int), (r11v23 int) binds: [B:375:0x0650, B:378:0x0655] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC93224Yi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DHV() {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        C4Vn c4Vn;
        C4Vn c4Vn2;
        C4Vn c4Vn3;
        C4Vn c4Vn4;
        int i6;
        int i7;
        int i8;
        C4OG c4og;
        int i9;
        C4Vn c4Vn5;
        int i10;
        int i11;
        C4Vn c4Vn6;
        int i12;
        int i13;
        int i14;
        C4OG c4og2;
        float f2;
        C4Vn c4Vn7;
        C4Vn c4Vn8;
        C4Vn c4Vn9;
        int i15;
        int i16;
        int i17;
        int i18;
        float f3;
        float f4;
        float f5;
        float f6;
        int iA09;
        int iA092;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        if (this instanceof C4OJ) {
            int iIntValue = this.A08.intValue();
            if (iIntValue != 1 && iIntValue != 2 && iIntValue == 3) {
                C91044Mv c91044Mv = this.A02;
                A0E(c91044Mv.A0g, c91044Mv.A0a, 1);
                return;
            }
            c4og2 = this.A05;
            f2 = 0.5f;
            if (c4og2.A0A && !c4og2.A0B && this.A07 == C0RG.A0C) {
                C91044Mv c91044Mv2 = this.A02;
                int i19 = c91044Mv2.A0G;
                if (i19 == 2) {
                    C91044Mv c91044Mv3 = c91044Mv2.A0h;
                    if (c91044Mv3 != null) {
                        C4OG c4og3 = c91044Mv3.A0l.A05;
                        if (c4og3.A0B) {
                            f9 = c91044Mv2.A03;
                            f10 = c4og3.A02;
                            f11 = f10 * f9;
                            c4og2.A02((int) (f11 + 0.5f));
                        }
                    }
                } else if (i19 == 3) {
                    C4OG c4og4 = c91044Mv2.A0k.A05;
                    if (c4og4.A0B) {
                        int i20 = c91044Mv2.A09;
                        if (i20 == -1 || i20 != 0) {
                            f11 = c4og4.A02 / c91044Mv2.A01;
                            c4og2.A02((int) (f11 + 0.5f));
                        } else {
                            f10 = c4og4.A02;
                            f9 = c91044Mv2.A01;
                            f11 = f10 * f9;
                            c4og2.A02((int) (f11 + 0.5f));
                        }
                    }
                }
                i12 = i13 + i14;
                c4Vn6.A02(i12);
            }
            c4Vn7 = this.A04;
            if (!c4Vn7.A0A) {
                return;
            }
            c4Vn6 = this.A03;
            if (!c4Vn6.A0A) {
                return;
            }
            if (c4Vn7.A0B && c4Vn6.A0B && c4og2.A0B) {
                return;
            }
            boolean z = c4og2.A0B;
            if (!z && this.A07 == C0RG.A0C) {
                C91044Mv c91044Mv4 = this.A02;
                if (c91044Mv4.A0H == 0 && !c91044Mv4.A0R()) {
                    A07(c4Vn7, c4Vn6, c4og2);
                    return;
                }
            }
            if (!z && this.A07 == C0RG.A0C && this.A00 == 1) {
                List list = c4Vn7.A08;
                if (list.size() > 0) {
                    List list2 = c4Vn6.A08;
                    if (list2.size() > 0) {
                        int i21 = (((C4Vn) list2.get(0)).A02 + c4Vn6.A00) - (((C4Vn) list.get(0)).A02 + c4Vn7.A00);
                        int i22 = c4og2.A00;
                        if (i21 < i22) {
                            c4og2.A02(i21);
                        } else {
                            c4og2.A02(i22);
                        }
                    }
                }
            }
            if (!c4og2.A0B) {
                return;
            }
            List list3 = c4Vn7.A08;
            if (list3.size() <= 0) {
                return;
            }
            List list4 = c4Vn6.A08;
            if (list4.size() <= 0) {
                return;
            }
            c4Vn8 = (C4Vn) list3.get(0);
            c4Vn9 = (C4Vn) list4.get(0);
            i15 = c4Vn8.A02;
            i16 = i15 + c4Vn7.A00;
            i17 = c4Vn9.A02;
            i18 = i17 + c4Vn6.A00;
            f3 = this.A02.A06;
        } else {
            if (!(this instanceof C4OL)) {
                if (this instanceof C4OI) {
                    C125635vj c125635vj = (C125635vj) this.A02;
                    int i23 = c125635vj.A00;
                    c4Vn6 = this.A04;
                    Iterator it = c4Vn6.A08.iterator();
                    i13 = 0;
                    int i24 = -1;
                    while (it.hasNext()) {
                        int i25 = ((C4Vn) it.next()).A02;
                        if (i24 == -1 || i25 < i24) {
                            i24 = i25;
                        }
                        if (i13 < i25) {
                            i13 = i25;
                        }
                    }
                    if (i23 == 0 || i23 == 2) {
                        i12 = i24 + c125635vj.A01;
                    } else {
                        i14 = c125635vj.A01;
                        i12 = i13 + i14;
                    }
                } else {
                    if (!(this instanceof C4OH)) {
                        C4OK c4ok = (C4OK) this;
                        C4Vn c4Vn10 = c4ok.A04;
                        if (c4Vn10.A0B) {
                            C4Vn c4Vn11 = c4ok.A03;
                            if (c4Vn11.A0B) {
                                C91044Mv c91044Mv5 = c4ok.A02.A0h;
                                boolean z2 = c91044Mv5 instanceof C84273vu ? ((C84273vu) c91044Mv5).A0H : false;
                                int i26 = c4Vn11.A02;
                                int i27 = c4Vn10.A02;
                                int i28 = i26 - i27;
                                ArrayList arrayList = c4ok.A01;
                                int size = arrayList.size();
                                int i29 = 0;
                                while (true) {
                                    i = -1;
                                    if (i29 >= size) {
                                        i29 = -1;
                                        break;
                                    } else if (A02(arrayList, i29).A0R != 8) {
                                        break;
                                    } else {
                                        i29++;
                                    }
                                }
                                int i30 = size - 1;
                                while (true) {
                                    if (i30 < 0) {
                                        break;
                                    }
                                    if (A02(arrayList, i30).A0R != 8) {
                                        i = i30;
                                        break;
                                    }
                                    i30--;
                                }
                                int i31 = 0;
                                while (true) {
                                    i2 = 0;
                                    i3 = 0;
                                    i4 = 0;
                                    f = 0.0f;
                                    if (i31 >= 2) {
                                        break;
                                    }
                                    for (int i32 = 0; i32 < size; i32++) {
                                        AbstractC92694Vo abstractC92694Vo = (AbstractC92694Vo) arrayList.get(i32);
                                        if (abstractC92694Vo.A02.A0R != 8) {
                                            i4++;
                                            if (i32 > 0 && i32 >= i29) {
                                                i2 += abstractC92694Vo.A04.A00;
                                            }
                                            C4OG c4og5 = abstractC92694Vo.A05;
                                            int i33 = c4og5.A02;
                                            if (abstractC92694Vo.A07 != C0RG.A0C) {
                                                int i34 = ((AbstractC92694Vo) c4ok).A01;
                                                if (i34 == 0 && !abstractC92694Vo.A02.A0k.A05.A0B) {
                                                    return;
                                                }
                                                if (i34 == 1 && !abstractC92694Vo.A02.A0l.A05.A0B) {
                                                    return;
                                                }
                                            } else if (abstractC92694Vo.A00 == 1 && i31 == 0) {
                                                i33 = c4og5.A00;
                                                i3++;
                                            } else {
                                                if (!c4og5.A0B) {
                                                    i3++;
                                                    float f12 = abstractC92694Vo.A02.A0v[((AbstractC92694Vo) c4ok).A01];
                                                    if (f12 >= 0.0f) {
                                                        f += f12;
                                                    }
                                                }
                                                if (i32 >= i30 && i32 < i) {
                                                    i2 += -abstractC92694Vo.A03.A00;
                                                }
                                            }
                                            i2 += i33;
                                            if (i32 >= i30) {
                                            }
                                        }
                                    }
                                    if (i2 < i28 || i3 == 0) {
                                        break;
                                    } else {
                                        i31++;
                                    }
                                }
                                if (z2) {
                                    i27 = i26;
                                }
                                if (i2 > i28) {
                                    int i35 = (int) (((i2 - i28) / 2.0f) + 0.5f);
                                    i27 = z2 ? i27 + i35 : i27 - i35;
                                }
                                if (i3 > 0) {
                                    float f13 = i28 - i2;
                                    int i36 = (int) ((f13 / i3) + 0.5f);
                                    int i37 = 0;
                                    for (int i38 = 0; i38 < size; i38++) {
                                        AbstractC92694Vo abstractC92694Vo2 = (AbstractC92694Vo) arrayList.get(i38);
                                        if (abstractC92694Vo2.A02.A0R != 8 && abstractC92694Vo2.A07 == C0RG.A0C) {
                                            C4OG c4og6 = abstractC92694Vo2.A05;
                                            if (!c4og6.A0B) {
                                                int i39 = f > 0.0f ? (int) (((abstractC92694Vo2.A02.A0v[((AbstractC92694Vo) c4ok).A01] * f13) / f) + 0.5f) : i36;
                                                if (((AbstractC92694Vo) c4ok).A01 == 0) {
                                                    C91044Mv c91044Mv6 = abstractC92694Vo2.A02;
                                                    i10 = c91044Mv6.A0J;
                                                    i11 = c91044Mv6.A0L;
                                                } else {
                                                    C91044Mv c91044Mv7 = abstractC92694Vo2.A02;
                                                    i10 = c91044Mv7.A0I;
                                                    i11 = c91044Mv7.A0K;
                                                }
                                                int iMax = Math.max(i11, abstractC92694Vo2.A00 == 1 ? Math.min(i39, c4og6.A00) : i39);
                                                if (i10 > 0) {
                                                    iMax = Math.min(i10, iMax);
                                                }
                                                if (iMax != i39) {
                                                    i37++;
                                                    i39 = iMax;
                                                }
                                                c4og6.A02(i39);
                                            }
                                        }
                                    }
                                    if (i37 > 0) {
                                        i3 -= i37;
                                        i2 = 0;
                                        for (int i40 = 0; i40 < size; i40++) {
                                            AbstractC92694Vo abstractC92694Vo3 = (AbstractC92694Vo) arrayList.get(i40);
                                            if (abstractC92694Vo3.A02.A0R != 8) {
                                                if (i40 > 0 && i40 >= i29) {
                                                    i2 += abstractC92694Vo3.A04.A00;
                                                }
                                                i2 += abstractC92694Vo3.A05.A02;
                                                if (i40 < i30 && i40 < i) {
                                                    i2 += -abstractC92694Vo3.A03.A00;
                                                }
                                            }
                                        }
                                    }
                                    if (c4ok.A00 == 2 && i37 == 0) {
                                        i5 = 0;
                                        c4ok.A00 = 0;
                                    } else {
                                        i5 = 0;
                                    }
                                }
                                if (i2 > i28) {
                                    c4ok.A00 = 2;
                                }
                                if (i4 > 0 && i3 == 0 && i29 == i) {
                                    c4ok.A00 = 2;
                                }
                                int i41 = c4ok.A00;
                                if (i41 == 1) {
                                    if (i4 > 1) {
                                        i7 = i28 - i2;
                                        i8 = i4 - 1;
                                    } else {
                                        if (i4 != 1) {
                                            i6 = 0;
                                            if (i3 > 0) {
                                                i6 = 0;
                                            }
                                            while (i5 < size) {
                                                int i42 = i5;
                                                if (z2) {
                                                    i42 = size - (i5 + 1);
                                                }
                                                AbstractC92694Vo abstractC92694Vo4 = (AbstractC92694Vo) arrayList.get(i42);
                                                if (abstractC92694Vo4.A02.A0R == 8) {
                                                    abstractC92694Vo4.A04.A02(i27);
                                                    abstractC92694Vo4.A03.A02(i27);
                                                } else if (i5 <= 0) {
                                                    C4Vn c4Vn12 = z2 ? abstractC92694Vo4.A03 : abstractC92694Vo4.A04;
                                                    c4Vn12.A02(i27);
                                                    c4og = abstractC92694Vo4.A05;
                                                    i9 = c4og.A02;
                                                    if (abstractC92694Vo4.A07 == C0RG.A0C && abstractC92694Vo4.A00 == 1) {
                                                        i9 = c4og.A00;
                                                    }
                                                    if (z2) {
                                                        i27 += i9;
                                                        c4Vn5 = abstractC92694Vo4.A03;
                                                    } else {
                                                        i27 -= i9;
                                                        c4Vn5 = abstractC92694Vo4.A04;
                                                    }
                                                    c4Vn5.A02(i27);
                                                    abstractC92694Vo4.A09 = true;
                                                    if (i5 >= i30 && i5 < i) {
                                                        int i43 = -abstractC92694Vo4.A03.A00;
                                                        i27 = z2 ? i27 - i43 : i27 + i43;
                                                    }
                                                } else {
                                                    i27 = z2 ? i27 - i6 : i27 + i6;
                                                    if (i5 >= i29) {
                                                        int i44 = abstractC92694Vo4.A04.A00;
                                                        if (z2) {
                                                            i27 -= i44;
                                                        } else {
                                                            i27 += i44;
                                                        }
                                                    }
                                                    c4Vn12.A02(i27);
                                                    c4og = abstractC92694Vo4.A05;
                                                    i9 = c4og.A02;
                                                    if (abstractC92694Vo4.A07 == C0RG.A0C) {
                                                        i9 = c4og.A00;
                                                    }
                                                    if (z2) {
                                                    }
                                                    c4Vn5.A02(i27);
                                                    abstractC92694Vo4.A09 = true;
                                                    if (i5 >= i30) {
                                                    }
                                                }
                                                i5++;
                                            }
                                            return;
                                        }
                                        i7 = i28 - i2;
                                        i8 = 2;
                                    }
                                    i6 = i7 / i8;
                                    if (i3 > 0) {
                                    }
                                    while (i5 < size) {
                                    }
                                    return;
                                }
                                if (i41 == 0) {
                                    int i45 = (i28 - i2) / (i4 + 1);
                                    if (i3 > 0) {
                                        i45 = 0;
                                    }
                                    while (i5 < size) {
                                        int i46 = i5;
                                        if (z2) {
                                            i46 = size - (i5 + 1);
                                        }
                                        AbstractC92694Vo abstractC92694Vo5 = (AbstractC92694Vo) arrayList.get(i46);
                                        if (abstractC92694Vo5.A02.A0R == 8) {
                                            abstractC92694Vo5.A04.A02(i27);
                                            abstractC92694Vo5.A03.A02(i27);
                                        } else {
                                            int i47 = i27 + i45;
                                            if (z2) {
                                                i47 = i27 - i45;
                                            }
                                            if (i5 <= 0 || i5 < i29) {
                                                c4Vn3 = z2 ? abstractC92694Vo5.A03 : abstractC92694Vo5.A04;
                                            } else {
                                                int i48 = abstractC92694Vo5.A04.A00;
                                                if (z2) {
                                                    i47 -= i48;
                                                } else {
                                                    i47 += i48;
                                                }
                                            }
                                            c4Vn3.A02(i47);
                                            C4OG c4og7 = abstractC92694Vo5.A05;
                                            int iMin = c4og7.A02;
                                            if (abstractC92694Vo5.A07 == C0RG.A0C && abstractC92694Vo5.A00 == 1) {
                                                iMin = Math.min(iMin, c4og7.A00);
                                            }
                                            if (z2) {
                                                i27 = i47 - iMin;
                                                c4Vn4 = abstractC92694Vo5.A04;
                                            } else {
                                                i27 = i47 + iMin;
                                                c4Vn4 = abstractC92694Vo5.A03;
                                            }
                                            c4Vn4.A02(i27);
                                            if (i5 < i30 && i5 < i) {
                                                int i49 = -abstractC92694Vo5.A03.A00;
                                                i27 = z2 ? i27 - i49 : i27 + i49;
                                            }
                                        }
                                        i5++;
                                    }
                                    return;
                                }
                                if (i41 == 2) {
                                    int i50 = ((AbstractC92694Vo) c4ok).A01;
                                    C91044Mv c91044Mv8 = c4ok.A02;
                                    float f14 = i50 == 0 ? c91044Mv8.A02 : c91044Mv8.A06;
                                    if (z2) {
                                        f14 = 1.0f - f14;
                                    }
                                    int i51 = (int) (((i28 - i2) * f14) + 0.5f);
                                    if (i51 < 0 || i3 > 0) {
                                        i51 = 0;
                                    }
                                    int i52 = i27 + i51;
                                    if (z2) {
                                        i52 = i27 - i51;
                                    }
                                    while (i5 < size) {
                                        int i53 = i5;
                                        if (z2) {
                                            i53 = size - (i5 + 1);
                                        }
                                        AbstractC92694Vo abstractC92694Vo6 = (AbstractC92694Vo) arrayList.get(i53);
                                        if (abstractC92694Vo6.A02.A0R == 8) {
                                            abstractC92694Vo6.A04.A02(i52);
                                            abstractC92694Vo6.A03.A02(i52);
                                        } else {
                                            if (i5 <= 0 || i5 < i29) {
                                                c4Vn = z2 ? abstractC92694Vo6.A03 : abstractC92694Vo6.A04;
                                            } else {
                                                int i54 = abstractC92694Vo6.A04.A00;
                                                if (z2) {
                                                    i52 -= i54;
                                                } else {
                                                    i52 += i54;
                                                }
                                            }
                                            c4Vn.A02(i52);
                                            C4OG c4og8 = abstractC92694Vo6.A05;
                                            int i55 = c4og8.A02;
                                            if (abstractC92694Vo6.A07 == C0RG.A0C && abstractC92694Vo6.A00 == 1) {
                                                i55 = c4og8.A00;
                                            }
                                            if (z2) {
                                                i52 -= i55;
                                                c4Vn2 = abstractC92694Vo6.A04;
                                            } else {
                                                i52 += i55;
                                                c4Vn2 = abstractC92694Vo6.A03;
                                            }
                                            c4Vn2.A02(i52);
                                            if (i5 < i30 && i5 < i) {
                                                int i56 = -abstractC92694Vo6.A03.A00;
                                                i52 = z2 ? i52 - i56 : i52 + i56;
                                            }
                                        }
                                        i5++;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c4Vn6 = this.A04;
                    if (!c4Vn6.A0A || c4Vn6.A0B) {
                        return;
                    } else {
                        i12 = (int) ((((C4Vn) C18N.A0p(c4Vn6.A08)).A02 * ((C125625vi) this.A02).A00) + 0.5f);
                    }
                }
                c4Vn6.A02(i12);
            }
            int iIntValue2 = this.A08.intValue();
            if (iIntValue2 != 1 && iIntValue2 != 2 && iIntValue2 == 3) {
                C91044Mv c91044Mv9 = this.A02;
                A0E(c91044Mv9.A0e, c91044Mv9.A0f, 0);
                return;
            }
            c4og2 = this.A05;
            f2 = 0.5f;
            if (!c4og2.A0B && this.A07 == C0RG.A0C) {
                C91044Mv c91044Mv10 = this.A02;
                int i57 = c91044Mv10.A0H;
                if (i57 == 2) {
                    C91044Mv c91044Mv11 = c91044Mv10.A0h;
                    if (c91044Mv11 != null) {
                        C4OG c4og9 = c91044Mv11.A0k.A05;
                        if (c4og9.A0B) {
                            f4 = c91044Mv10.A04;
                            f5 = c4og9.A02;
                            f6 = f5 * f4;
                            c4og2.A02((int) (f6 + 0.5f));
                        }
                    }
                } else if (i57 == 3) {
                    int i58 = c91044Mv10.A0G;
                    if (i58 == 0 || i58 == 3) {
                        C4OJ c4oj = c91044Mv10.A0l;
                        C4Vn c4Vn13 = c4oj.A04;
                        C4Vn c4Vn14 = c4oj.A03;
                        boolean zA1S = AnonymousClass001.A1S(c91044Mv10.A0e.A04);
                        boolean zA1S2 = AnonymousClass001.A1S(c91044Mv10.A0g.A04);
                        boolean zA1S3 = AnonymousClass001.A1S(c91044Mv10.A0f.A04);
                        boolean zA1S4 = AnonymousClass001.A1S(c91044Mv10.A0a.A04);
                        int i59 = c91044Mv10.A09;
                        if (zA1S) {
                            if (zA1S2) {
                                if (zA1S3) {
                                    if (zA1S4) {
                                        float f15 = c91044Mv10.A01;
                                        if (c4Vn13.A0B && c4Vn14.A0B) {
                                            C4Vn c4Vn15 = this.A04;
                                            if (c4Vn15.A0A) {
                                                C4Vn c4Vn16 = this.A03;
                                                if (c4Vn16.A0A) {
                                                    int iA01 = A01(c4Vn15) + c4Vn15.A00;
                                                    int iA012 = A01(c4Vn16) - c4Vn16.A00;
                                                    int i60 = c4Vn13.A02 + c4Vn13.A00;
                                                    int i61 = c4Vn14.A02 - c4Vn14.A00;
                                                    int[] iArr = C4OL.A00;
                                                    C4OL.A00(iArr, f15, iA01, iA012, i60, i61, i59);
                                                    c4og2.A02(iArr[0]);
                                                    this.A02.A0l.A05.A02(iArr[1]);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        C4Vn c4Vn17 = this.A04;
                                        if (c4Vn17.A0B) {
                                            C4Vn c4Vn18 = this.A03;
                                            if (c4Vn18.A0B) {
                                                if (!c4Vn13.A0A || !c4Vn14.A0A) {
                                                    return;
                                                }
                                                int i62 = c4Vn17.A02 + c4Vn17.A00;
                                                int i63 = c4Vn18.A02 - c4Vn18.A00;
                                                int iA013 = A01(c4Vn13) + c4Vn13.A00;
                                                int iA014 = A01(c4Vn14) - c4Vn14.A00;
                                                int[] iArr2 = C4OL.A00;
                                                C4OL.A00(iArr2, f15, i62, i63, iA013, iA014, i59);
                                                c4og2.A02(iArr2[0]);
                                                this.A02.A0l.A05.A02(iArr2[1]);
                                            }
                                        }
                                        if (!c4Vn17.A0A) {
                                            return;
                                        }
                                        C4Vn c4Vn19 = this.A03;
                                        if (!c4Vn19.A0A || !c4Vn13.A0A || !c4Vn14.A0A) {
                                            return;
                                        }
                                        int iA015 = A01(c4Vn17) + c4Vn17.A00;
                                        int iA016 = A01(c4Vn19) - c4Vn19.A00;
                                        int iA017 = A01(c4Vn13) + c4Vn13.A00;
                                        int iA018 = A01(c4Vn14) - c4Vn14.A00;
                                        int[] iArr3 = C4OL.A00;
                                        C4OL.A00(iArr3, f15, iA015, iA016, iA017, iA018, i59);
                                        c4og2.A02(iArr3[0]);
                                        this.A02.A0l.A05.A02(iArr3[1]);
                                    }
                                    C4Vn c4Vn20 = this.A04;
                                    if (!c4Vn20.A0A) {
                                        return;
                                    }
                                    C4Vn c4Vn21 = this.A03;
                                    if (!c4Vn21.A0A) {
                                        return;
                                    }
                                    float f16 = c91044Mv10.A01;
                                    int iA019 = A01(c4Vn20) + c4Vn20.A00;
                                    int iA0110 = A01(c4Vn21) - c4Vn21.A00;
                                    if (i59 == -1 || i59 == 0) {
                                        iA092 = A09(iA0110 - iA019, 0);
                                        int i64 = (int) ((iA092 * f16) + 0.5f);
                                        iA09 = A09(i64, 1);
                                        if (i64 != iA09) {
                                            f8 = iA09 / f16;
                                            iA092 = (int) (f8 + 0.5f);
                                        }
                                        c4og2.A02(iA092);
                                        this.A02.A0l.A05.A02(iA09);
                                    } else {
                                        iA092 = A09(iA0110 - iA019, 0);
                                        int i65 = (int) ((iA092 / f16) + 0.5f);
                                        iA09 = A09(i65, 1);
                                        if (i65 != iA09) {
                                            f8 = iA09 * f16;
                                            iA092 = (int) (f8 + 0.5f);
                                        }
                                        c4og2.A02(iA092);
                                        this.A02.A0l.A05.A02(iA09);
                                    }
                                } else if (zA1S4) {
                                    if (!c4Vn13.A0A || !c4Vn14.A0A) {
                                        return;
                                    }
                                    float f17 = c91044Mv10.A01;
                                    int iA0111 = A01(c4Vn13) + c4Vn13.A00;
                                    int iA0112 = A01(c4Vn14) - c4Vn14.A00;
                                    if (i59 == -1 || i59 != 0) {
                                        iA09 = A09(iA0112 - iA0111, 1);
                                        int i66 = (int) ((iA09 / f17) + 0.5f);
                                        iA092 = A09(i66, 0);
                                        if (i66 != iA092) {
                                            f7 = iA092 * f17;
                                            iA09 = (int) (f7 + 0.5f);
                                        }
                                        c4og2.A02(iA092);
                                        this.A02.A0l.A05.A02(iA09);
                                    } else {
                                        iA09 = A09(iA0112 - iA0111, 1);
                                        int i67 = (int) ((iA09 * f17) + 0.5f);
                                        iA092 = A09(i67, 0);
                                        if (i67 != iA092) {
                                            f7 = iA092 / f17;
                                            iA09 = (int) (f7 + 0.5f);
                                        }
                                        c4og2.A02(iA092);
                                        this.A02.A0l.A05.A02(iA09);
                                    }
                                }
                            }
                        } else if (zA1S2) {
                        }
                        c4Vn6.A02(i12);
                    }
                    int i68 = c91044Mv10.A09;
                    if (i68 == -1 || i68 != 0) {
                        f5 = c91044Mv10.A0l.A05.A02;
                        f4 = c91044Mv10.A01;
                        f6 = f5 * f4;
                        c4og2.A02((int) (f6 + 0.5f));
                    } else {
                        f6 = c91044Mv10.A0l.A05.A02 / c91044Mv10.A01;
                        c4og2.A02((int) (f6 + 0.5f));
                    }
                }
                i12 = i13 + i14;
                c4Vn6.A02(i12);
            }
            c4Vn7 = this.A04;
            if (!c4Vn7.A0A) {
                return;
            }
            c4Vn6 = this.A03;
            if (!c4Vn6.A0A) {
                return;
            }
            if (c4Vn7.A0B && c4Vn6.A0B && c4og2.A0B) {
                return;
            }
            boolean z3 = c4og2.A0B;
            if (!z3 && this.A07 == C0RG.A0C) {
                C91044Mv c91044Mv12 = this.A02;
                if (c91044Mv12.A0H == 0 && !c91044Mv12.A0Q()) {
                    A07(c4Vn7, c4Vn6, c4og2);
                    return;
                }
            }
            if (!z3 && this.A07 == C0RG.A0C && this.A00 == 1) {
                List list5 = c4Vn7.A08;
                if (list5.size() > 0) {
                    List list6 = c4Vn6.A08;
                    if (list6.size() > 0) {
                        int iMin2 = Math.min((((C4Vn) list6.get(0)).A02 + c4Vn6.A00) - (((C4Vn) list5.get(0)).A02 + c4Vn7.A00), c4og2.A00);
                        C91044Mv c91044Mv13 = this.A02;
                        int i69 = c91044Mv13.A0J;
                        int iMax2 = Math.max(c91044Mv13.A0L, iMin2);
                        if (i69 > 0) {
                            iMax2 = Math.min(i69, iMax2);
                        }
                        c4og2.A02(iMax2);
                    }
                }
            }
            if (!c4og2.A0B) {
                return;
            }
            c4Vn8 = (C4Vn) c4Vn7.A08.get(0);
            c4Vn9 = (C4Vn) c4Vn6.A08.get(0);
            i15 = c4Vn8.A02;
            i16 = i15 + c4Vn7.A00;
            i17 = c4Vn9.A02;
            i18 = i17 + c4Vn6.A00;
            f3 = this.A02.A02;
        }
        if (c4Vn8 == c4Vn9) {
            i16 = i15;
            i18 = i17;
            f3 = 0.5f;
        }
        c4Vn7.A02((int) (i16 + f2 + (((i18 - i16) - c4og2.A02) * f3)));
        i13 = c4Vn7.A02;
        i14 = c4og2.A02;
        i12 = i13 + i14;
        c4Vn6.A02(i12);
    }
}
