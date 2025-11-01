package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.3vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84323vz {
    public C84273vu A00;
    public C84273vu A01;
    public C84313vy A02;
    public InterfaceC93214Yh A03;
    public ArrayList A04;
    public ArrayList A05;
    public ArrayList A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ca, code lost:
    
        if ((r11 instanceof p000X.C4OL) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        if ((r11 instanceof p000X.C4OJ) == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C84273vu c84273vu, C84323vz c84323vz, int i) {
        long jMax;
        long j;
        long jA0A;
        long j2;
        long jA01;
        ArrayList arrayList = c84323vz.A04;
        int size = arrayList.size();
        long jMax2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C4VH c4vh = (C4VH) arrayList.get(i2);
            AbstractC92694Vo abstractC92694Vo = c4vh.A00;
            if (abstractC92694Vo instanceof C4OK) {
                if (abstractC92694Vo.A01 == i) {
                    AbstractC92694Vo abstractC92694Vo2 = i == 0 ? c84273vu.A0k : c84273vu.A0l;
                    C4Vn c4Vn = abstractC92694Vo2.A04;
                    C4Vn c4Vn2 = abstractC92694Vo2.A03;
                    C4Vn c4Vn3 = abstractC92694Vo.A04;
                    boolean zContains = c4Vn3.A08.contains(c4Vn);
                    C4Vn c4Vn4 = abstractC92694Vo.A03;
                    boolean zContains2 = c4Vn4.A08.contains(c4Vn2);
                    long jA0A2 = abstractC92694Vo.A0A();
                    if (zContains) {
                        if (zContains2) {
                            long jA012 = C4VH.A01(c4Vn3, c4vh, 0L);
                            long jA00 = C4VH.A00(c4Vn4, c4vh, 0L);
                            long j3 = jA012 - jA0A2;
                            int i3 = c4Vn4.A00;
                            if (j3 >= (-i3)) {
                                j3 += i3;
                            }
                            j = c4Vn3.A00;
                            long j4 = ((-jA00) - jA0A2) - j;
                            if (j4 >= j) {
                                j4 -= j;
                            }
                            C91044Mv c91044Mv = abstractC92694Vo.A02;
                            float f = i == 0 ? c91044Mv.A02 : c91044Mv.A06;
                            float f2 = f > 0.0f ? (long) ((j4 / f) + (j3 / (1.0f - f))) : 0L;
                            jA0A = ((long) ((f2 * f) + 0.5f)) + jA0A2 + ((long) ((f2 * (1.0f - f)) + 0.5f));
                            jMax = (j + jA0A) - c4Vn4.A00;
                        } else {
                            jA01 = C4VH.A01(c4Vn3, c4vh, c4Vn3.A00);
                            j2 = c4Vn3.A00 + jA0A2;
                            jMax = Math.max(jA01, j2);
                        }
                    } else if (zContains2) {
                        j2 = (-c4Vn4.A00) + jA0A2;
                        jA01 = -C4VH.A00(c4Vn4, c4vh, c4Vn4.A00);
                        jMax = Math.max(jA01, j2);
                    } else {
                        j = c4Vn3.A00;
                        jA0A = abstractC92694Vo.A0A();
                        jMax = (j + jA0A) - c4Vn4.A00;
                    }
                }
                jMax = 0;
            } else {
                if (i == 0) {
                }
                jMax = 0;
            }
            jMax2 = Math.max(jMax2, jMax);
        }
        return (int) jMax2;
    }

    private void A01(C91044Mv c91044Mv, Integer num, Integer num2, int i, int i2) {
        C84313vy c84313vy = this.A02;
        c84313vy.A06 = num;
        c84313vy.A07 = num2;
        c84313vy.A00 = i;
        c84313vy.A05 = i2;
        this.A03.Bjq(c91044Mv, c84313vy);
        c91044Mv.A0F(c84313vy.A04);
        c91044Mv.A0E(c84313vy.A03);
        c91044Mv.A0p = c84313vy.A08;
        int i3 = c84313vy.A02;
        c91044Mv.A08 = i3;
        c91044Mv.A0p = C18O.A1T(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x014e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C84273vu c84273vu, C84323vz c84323vz) {
        int iA06;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        int iA07;
        float fA06;
        int iA062;
        C4OG c4og;
        int iA063;
        Iterator it = ((AbstractC91034Mu) c84273vu).A00.iterator();
        while (true) {
            int iA072 = 0;
            if (!it.hasNext()) {
                return;
            }
            C91044Mv c91044Mv = (C91044Mv) it.next();
            Integer[] numArr = c91044Mv.A11;
            Integer num5 = numArr[0];
            Integer num6 = numArr[1];
            if (c91044Mv.A0R != 8) {
                float f = c91044Mv.A04;
                if (f < 1.0f && num5 == C0RG.A0C) {
                    c91044Mv.A0H = 2;
                }
                float f2 = c91044Mv.A03;
                if (f2 < 1.0f && num6 == C0RG.A0C) {
                    c91044Mv.A0G = 2;
                }
                if (c91044Mv.A01 > 0.0f) {
                    Integer num7 = C0RG.A0C;
                    if (num5 == num7 && (num6 == C0RG.A01 || num6 == C0RG.A00)) {
                        c91044Mv.A0H = 3;
                    } else if (num6 != num7 || (num5 != C0RG.A01 && num5 != C0RG.A00)) {
                        if (num5 == num7 && num6 == num7) {
                            if (c91044Mv.A0H == 0) {
                                c91044Mv.A0H = 3;
                            }
                            if (c91044Mv.A0G == 0) {
                                c91044Mv.A0G = 3;
                            }
                        }
                    }
                }
                Integer num8 = C0RG.A0C;
                if (num5 == num8 && c91044Mv.A0H == 1 && (c91044Mv.A0e.A04 == null || c91044Mv.A0f.A04 == null)) {
                    num5 = C0RG.A01;
                }
                if (num6 == num8 && c91044Mv.A0G == 1 && (c91044Mv.A0g.A04 == null || c91044Mv.A0a.A04 == null)) {
                    num6 = C0RG.A01;
                }
                C4OL c4ol = c91044Mv.A0k;
                c4ol.A07 = num5;
                int i = c91044Mv.A0H;
                c4ol.A00 = i;
                C4OJ c4oj = c91044Mv.A0l;
                c4oj.A07 = num6;
                int i2 = c91044Mv.A0G;
                ((AbstractC92694Vo) c4oj).A00 = i2;
                Integer num9 = C0RG.A0N;
                if ((num5 == num9 || num5 == (num3 = C0RG.A00) || num5 == (num4 = C0RG.A01)) && (num6 == num9 || num6 == (num3 = C0RG.A00) || num6 == (num4 = C0RG.A01))) {
                    iA072 = c91044Mv.A07();
                    if (num5 == num9) {
                        iA072 = (c84273vu.A07() - c91044Mv.A0e.A02) - c91044Mv.A0f.A02;
                        num5 = C0RG.A00;
                    }
                    iA06 = c91044Mv.A06();
                    if (num6 == num9) {
                        iA06 = (c84273vu.A06() - c91044Mv.A0g.A02) - c91044Mv.A0a.A02;
                        num6 = C0RG.A00;
                    }
                    num = num5;
                    num2 = num6;
                    c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                    c91044Mv.A0k.A05.A02(c91044Mv.A07());
                    c91044Mv.A0l.A05.A02(c91044Mv.A06());
                } else if (num5 == num8 && (num6 == num4 || num6 == num3)) {
                    if (i == 3) {
                        if (num6 == num4) {
                            c84323vz.A01(c91044Mv, num4, num4, 0, 0);
                        }
                        iA062 = c91044Mv.A06();
                        iA07 = (int) ((iA062 * c91044Mv.A01) + 0.5f);
                        num = num3;
                        num2 = num3;
                        iA072 = iA07;
                        iA06 = iA062;
                        c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                        c91044Mv.A0k.A05.A02(c91044Mv.A07());
                        c91044Mv.A0l.A05.A02(c91044Mv.A06());
                    } else if (i == 1) {
                        c84323vz.A01(c91044Mv, num4, num6, 0, 0);
                        c4og = c91044Mv.A0k.A05;
                        iA063 = c91044Mv.A07();
                        c4og.A00 = iA063;
                    } else {
                        if (i == 2) {
                            Integer num10 = c84273vu.A11[0];
                            if (num10 == num3 || num10 == num9) {
                                int iA073 = (int) ((f * c84273vu.A07()) + 0.5f);
                                iA06 = c91044Mv.A06();
                                num = num3;
                                num2 = num6;
                                iA072 = iA073;
                                c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                                c91044Mv.A0k.A05.A02(c91044Mv.A07());
                                c91044Mv.A0l.A05.A02(c91044Mv.A06());
                            }
                        } else {
                            C84293vw[] c84293vwArr = c91044Mv.A0y;
                            if (c84293vwArr[0].A04 == null || c84293vwArr[1].A04 == null) {
                            }
                            num = num4;
                            num2 = num6;
                            iA06 = 0;
                            c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                            c91044Mv.A0k.A05.A02(c91044Mv.A07());
                            c91044Mv.A0l.A05.A02(c91044Mv.A06());
                        }
                        if (num6 == num8) {
                            if (num5 == num8) {
                            }
                        }
                    }
                } else if (num6 == num8 || !(num5 == num4 || num5 == num3)) {
                    if (num5 == num8 && num6 == num8) {
                        if (i == 1 || i2 == 1) {
                            c84323vz.A01(c91044Mv, num4, num4, 0, 0);
                            c91044Mv.A0k.A05.A00 = c91044Mv.A07();
                            c4og = c91044Mv.A0l.A05;
                            iA063 = c91044Mv.A06();
                            c4og.A00 = iA063;
                        } else if (i2 == 2 && i == 2) {
                            Integer[] numArr2 = c84273vu.A11;
                            if (numArr2[0] == num3 && numArr2[1] == num3) {
                                iA07 = (int) ((f * c84273vu.A07()) + 0.5f);
                                fA06 = c84273vu.A06();
                                iA062 = (int) ((f2 * fA06) + 0.5f);
                                num = num3;
                                num2 = num3;
                                iA072 = iA07;
                                iA06 = iA062;
                                c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                                c91044Mv.A0k.A05.A02(c91044Mv.A07());
                                c91044Mv.A0l.A05.A02(c91044Mv.A06());
                            }
                        }
                    }
                } else if (i2 == 3) {
                    if (num5 == num4) {
                        c84323vz.A01(c91044Mv, num4, num4, 0, 0);
                    }
                    iA07 = c91044Mv.A07();
                    fA06 = c91044Mv.A01;
                    if (c91044Mv.A09 == -1) {
                        fA06 = 1.0f / fA06;
                    }
                    f2 = iA07;
                    iA062 = (int) ((f2 * fA06) + 0.5f);
                    num = num3;
                    num2 = num3;
                    iA072 = iA07;
                    iA06 = iA062;
                    c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                    c91044Mv.A0k.A05.A02(c91044Mv.A07());
                    c91044Mv.A0l.A05.A02(c91044Mv.A06());
                } else if (i2 == 1) {
                    c84323vz.A01(c91044Mv, num5, num4, 0, 0);
                    c4og = c91044Mv.A0l.A05;
                    iA063 = c91044Mv.A06();
                    c4og.A00 = iA063;
                } else {
                    if (i2 == 2) {
                        Integer num11 = c84273vu.A11[1];
                        if (num11 == num3 || num11 == num9) {
                            iA072 = c91044Mv.A07();
                            num = num5;
                            num2 = num3;
                            iA06 = (int) ((f2 * c84273vu.A06()) + 0.5f);
                            c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                            c91044Mv.A0k.A05.A02(c91044Mv.A07());
                            c91044Mv.A0l.A05.A02(c91044Mv.A06());
                        }
                    } else {
                        C84293vw[] c84293vwArr2 = c91044Mv.A0y;
                        if (c84293vwArr2[2].A04 == null || c84293vwArr2[3].A04 == null) {
                            num = num4;
                            num2 = num6;
                            iA06 = 0;
                            c84323vz.A01(c91044Mv, num, num2, iA072, iA06);
                            c91044Mv.A0k.A05.A02(c91044Mv.A07());
                            c91044Mv.A0l.A05.A02(c91044Mv.A06());
                        }
                    }
                    if (num5 == num8) {
                    }
                }
            }
            c91044Mv.A0u = true;
        }
    }

    public static void A03(C84323vz c84323vz) {
        AbstractC92694Vo c4oh;
        ArrayList arrayList = c84323vz.A06;
        arrayList.clear();
        C84273vu c84273vu = c84323vz.A00;
        c84273vu.A0k.A0D();
        c84273vu.A0l.A0D();
        arrayList.add(c84273vu.A0k);
        arrayList.add(c84273vu.A0l);
        Iterator it = ((AbstractC91034Mu) c84273vu).A00.iterator();
        HashSet hashSetA0x = null;
        while (it.hasNext()) {
            C91044Mv c91044Mv = (C91044Mv) it.next();
            if (c91044Mv instanceof C125625vi) {
                c4oh = new C4OH(c91044Mv);
                c91044Mv.A0k.A0D();
                c91044Mv.A0l.A0D();
                c4oh.A01 = ((C125625vi) c91044Mv).A01;
            } else {
                if (c91044Mv.A0Q()) {
                    C4OK c4ok = c91044Mv.A0i;
                    if (c4ok == null) {
                        c4ok = new C4OK(c91044Mv, 0);
                        c91044Mv.A0i = c4ok;
                    }
                    if (hashSetA0x == null) {
                        hashSetA0x = AnonymousClass001.A0x();
                    }
                    hashSetA0x.add(c4ok);
                } else {
                    arrayList.add(c91044Mv.A0k);
                }
                if (c91044Mv.A0R()) {
                    C4OK c4ok2 = c91044Mv.A0j;
                    if (c4ok2 == null) {
                        c4ok2 = new C4OK(c91044Mv, 1);
                        c91044Mv.A0j = c4ok2;
                    }
                    if (hashSetA0x == null) {
                        hashSetA0x = AnonymousClass001.A0x();
                    }
                    hashSetA0x.add(c4ok2);
                } else {
                    arrayList.add(c91044Mv.A0l);
                }
                if (c91044Mv instanceof C4OE) {
                    c4oh = new C4OI(c91044Mv);
                }
            }
            arrayList.add(c4oh);
        }
        if (hashSetA0x != null) {
            arrayList.addAll(hashSetA0x);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((AbstractC92694Vo) it2.next()).A0D();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC92694Vo abstractC92694Vo = (AbstractC92694Vo) it3.next();
            if (abstractC92694Vo.A02 != c84273vu) {
                abstractC92694Vo.A0B();
            }
        }
        ArrayList arrayList2 = c84323vz.A04;
        arrayList2.clear();
        C4VH.A03 = 0;
        C84273vu c84273vu2 = c84323vz.A01;
        c84323vz.A06(c84273vu2.A0k, arrayList2, 0);
        c84323vz.A06(c84273vu2.A0l, arrayList2, 1);
        c84323vz.A07 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r5 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        if (r4 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009f, code lost:
    
        r3.A00 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        r3.A02(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x000a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C84323vz c84323vz) {
        C4OG c4og;
        int iA07;
        C4OG c4og2;
        Iterator it = ((AbstractC91034Mu) c84323vz.A01).A00.iterator();
        while (it.hasNext()) {
            C91044Mv c91044Mv = (C91044Mv) it.next();
            if (!c91044Mv.A0u) {
                Integer[] numArr = c91044Mv.A11;
                boolean z = false;
                Integer num = numArr[0];
                Integer num2 = numArr[1];
                int i = c91044Mv.A0H;
                int i2 = c91044Mv.A0G;
                Integer num3 = C0RG.A01;
                boolean z2 = num == num3 || (num == C0RG.A0C && i == 1);
                if (num2 == num3 || (num2 == C0RG.A0C && i2 == 1)) {
                    z = true;
                }
                C4OG c4og3 = c91044Mv.A0k.A05;
                boolean z3 = c4og3.A0B;
                C4OG c4og4 = c91044Mv.A0l.A05;
                boolean z4 = c4og4.A0B;
                if (!z3) {
                    if (z4 && z2) {
                        c84323vz.A01(c91044Mv, num3, C0RG.A00, c4og3.A02, c4og4.A02);
                        Integer num4 = C0RG.A0C;
                        c4og = c91044Mv.A0k.A05;
                        iA07 = c91044Mv.A07();
                    }
                    if (c91044Mv.A0u) {
                    }
                } else if (z4) {
                    Integer num5 = C0RG.A00;
                    c84323vz.A01(c91044Mv, num5, num5, c4og3.A02, c4og4.A02);
                    c91044Mv.A0u = true;
                    if (c91044Mv.A0u && (c4og2 = c91044Mv.A0l.A01) != null) {
                        c4og2.A02(c91044Mv.A08);
                    }
                } else {
                    if (z) {
                        c84323vz.A01(c91044Mv, C0RG.A00, num3, c4og3.A02, c4og4.A02);
                        Integer num6 = C0RG.A0C;
                        c4og = c91044Mv.A0l.A05;
                        iA07 = c91044Mv.A06();
                    }
                    if (c91044Mv.A0u) {
                    }
                }
            }
        }
    }

    private void A05(C4Vn c4Vn, C4Vn c4Vn2, C4VH c4vh, ArrayList arrayList, int i) {
        C4VH c4vh2 = c4vh;
        AbstractC92694Vo abstractC92694Vo = c4Vn.A05;
        if (abstractC92694Vo.A06 == null) {
            C84273vu c84273vu = this.A01;
            if (abstractC92694Vo == c84273vu.A0k || abstractC92694Vo == c84273vu.A0l) {
                return;
            }
            if (c4vh == null) {
                c4vh2 = new C4VH();
                c4vh2.A01 = null;
                c4vh2.A02 = AnonymousClass001.A0t();
                C4VH.A03++;
                c4vh2.A00 = abstractC92694Vo;
                c4vh2.A01 = abstractC92694Vo;
                arrayList.add(c4vh2);
            }
            abstractC92694Vo.A06 = c4vh2;
            c4vh2.A02.add(abstractC92694Vo);
            c4vh2.A01 = abstractC92694Vo;
            C4Vn c4Vn3 = abstractC92694Vo.A04;
            for (InterfaceC93224Yi interfaceC93224Yi : c4Vn3.A07) {
                if (interfaceC93224Yi instanceof C4Vn) {
                    A05((C4Vn) interfaceC93224Yi, c4Vn2, c4vh2, arrayList, i);
                }
            }
            C4Vn c4Vn4 = abstractC92694Vo.A03;
            for (InterfaceC93224Yi interfaceC93224Yi2 : c4Vn4.A07) {
                if (interfaceC93224Yi2 instanceof C4Vn) {
                    A05((C4Vn) interfaceC93224Yi2, c4Vn2, c4vh2, arrayList, i);
                }
            }
            if (i == 1 && (abstractC92694Vo instanceof C4OJ)) {
                for (InterfaceC93224Yi interfaceC93224Yi3 : ((C4OJ) abstractC92694Vo).A00.A07) {
                    if (interfaceC93224Yi3 instanceof C4Vn) {
                        A05((C4Vn) interfaceC93224Yi3, c4Vn2, c4vh2, arrayList, 1);
                    }
                }
            }
            Iterator it = c4Vn3.A08.iterator();
            while (it.hasNext()) {
                A05((C4Vn) it.next(), c4Vn2, c4vh2, arrayList, i);
            }
            Iterator it2 = c4Vn4.A08.iterator();
            while (it2.hasNext()) {
                A05((C4Vn) it2.next(), c4Vn2, c4vh2, arrayList, i);
            }
            if (i == 1 && (abstractC92694Vo instanceof C4OJ)) {
                Iterator it3 = ((C4OJ) abstractC92694Vo).A00.A08.iterator();
                while (it3.hasNext()) {
                    A05((C4Vn) it3.next(), c4Vn2, c4vh2, arrayList, 1);
                }
            }
        }
    }

    private void A06(AbstractC92694Vo abstractC92694Vo, ArrayList arrayList, int i) {
        C4Vn c4Vn;
        C4Vn c4Vn2;
        C4Vn c4Vn3 = abstractC92694Vo.A04;
        for (InterfaceC93224Yi interfaceC93224Yi : c4Vn3.A07) {
            if (interfaceC93224Yi instanceof C4Vn) {
                c4Vn2 = (C4Vn) interfaceC93224Yi;
            } else if (interfaceC93224Yi instanceof AbstractC92694Vo) {
                c4Vn2 = ((AbstractC92694Vo) interfaceC93224Yi).A04;
            }
            A05(c4Vn2, abstractC92694Vo.A03, null, arrayList, i);
        }
        for (InterfaceC93224Yi interfaceC93224Yi2 : abstractC92694Vo.A03.A07) {
            if (interfaceC93224Yi2 instanceof C4Vn) {
                c4Vn = (C4Vn) interfaceC93224Yi2;
            } else if (interfaceC93224Yi2 instanceof AbstractC92694Vo) {
                c4Vn = ((AbstractC92694Vo) interfaceC93224Yi2).A03;
            }
            A05(c4Vn, c4Vn3, null, arrayList, i);
        }
        if (i == 1) {
            for (InterfaceC93224Yi interfaceC93224Yi3 : ((C4OJ) abstractC92694Vo).A00.A07) {
                if (interfaceC93224Yi3 instanceof C4Vn) {
                    A05((C4Vn) interfaceC93224Yi3, null, null, arrayList, 1);
                }
            }
        }
    }
}
