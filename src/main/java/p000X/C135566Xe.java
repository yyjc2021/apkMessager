package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.text.BreakIterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.6Xe */
/* loaded from: classes4.dex */
public final class C135566Xe {
    public C135556Xb A01;
    public InterfaceC162307iW A02;
    public String A04;
    public boolean A05;
    public final C46O A06;
    public InterfaceC141116it A00 = null;
    public String A03 = "";
    public final Map A0D = new HashMap();
    public final Map A0A = new HashMap();
    public final HashMap A07 = new HashMap();
    public final Map A0B = new HashMap();
    public final Map A08 = new HashMap();
    public final Map A09 = new HashMap();
    public final Map A0C = new HashMap();

    public /* synthetic */ C135566Xe(C135556Xb c135556Xb, InterfaceC162307iW interfaceC162307iW, C46O c46o) {
        this.A01 = c135556Xb;
        this.A02 = interfaceC162307iW;
        this.A06 = c46o;
    }

    public static final Op1 A00(C135566Xe c135566Xe, C184638mJ c184638mJ) {
        C184658mL c184658mL = c184638mJ.A01;
        C184658mL c184658mLA00 = AbstractC184648mK.A00(c184658mL.A01);
        C1518478p c1518478p = new C1518478p();
        c1518478p.A01 = c184658mL;
        c1518478p.A00 = c184658mLA00;
        List listSingletonList = Collections.singletonList(c1518478p);
        C24750yX.A0C(listSingletonList);
        return new Op1(new C7BZ(), null, c184638mJ.A00, c184638mJ.A02, c135566Xe.A03, c184638mJ.A03, c184638mJ.A04, listSingletonList);
    }

    public static C52819Pty A01(C135566Xe c135566Xe, Object obj, Object obj2, Map map) {
        C52819Pty c52819Pty = (C52819Pty) map.get(obj);
        InterfaceC141116it interfaceC141116it = c135566Xe.A00;
        return interfaceC141116it == null ? c52819Pty : interfaceC141116it.CEt(c52819Pty, new C22450Alq(obj2, 14));
    }

    public static final C1518478p A02(InterfaceC55983Rtk interfaceC55983Rtk, C135566Xe c135566Xe) {
        C1518478p c1518478pA00;
        String strAug = interfaceC55983Rtk.Aug();
        synchronized (c135566Xe) {
            C24750yX.A0G(strAug, 0);
            c1518478pA00 = (C1518478p) c135566Xe.A0D.get(strAug);
            if (c1518478pA00 == null) {
                c1518478pA00 = C1518478p.A00(strAug);
            }
        }
        C54068Qnb c54068Qnb = C54068Qnb.A00;
        C184658mL c184658mLA00 = c1518478pA00.A00;
        C184658mL c184658mL = c1518478pA00.A01;
        if (interfaceC55983Rtk.BFV() == CKK.A05 && !c184658mLA00.A01()) {
            c184658mLA00 = C54068Qnb.A00(interfaceC55983Rtk, c184658mLA00, c54068Qnb);
        }
        C184658mL c184658mLA002 = C54068Qnb.A00(interfaceC55983Rtk, c184658mL, c54068Qnb);
        C1518478p c1518478p = new C1518478p();
        c1518478p.A01 = c184658mLA002;
        c1518478p.A00 = c184658mLA00;
        return c1518478p;
    }

    @NeverInline
    public static final String A03(C135566Xe c135566Xe, String str) {
        String strA17 = AbstractC93734aB.A17(str, c135566Xe.A07);
        return strA17 == null ? c135566Xe.A04 : strA17;
    }

    public static final void A04(InterfaceC55983Rtk interfaceC55983Rtk, C135566Xe c135566Xe) {
        String strAug = interfaceC55983Rtk.Aug();
        String strB3c = interfaceC55983Rtk.B3c();
        if (strB3c != null) {
            HashMap map = c135566Xe.A07;
            if (map.containsKey(strAug)) {
                return;
            }
            map.put(strAug, strB3c);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r25v0 X.6Xe) */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00be A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:53:0x0003, B:56:0x0029, B:57:0x002e, B:59:0x0038, B:61:0x0044, B:63:0x0051, B:64:0x0055, B:66:0x005b, B:67:0x005d, B:69:0x0083, B:89:0x00dc, B:90:0x00e0, B:81:0x00c2, B:83:0x00c6, B:84:0x00cd, B:77:0x0098, B:78:0x00b7, B:80:0x00be), top: B:94:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A05(InterfaceC55983Rtk interfaceC55983Rtk, C135566Xe c135566Xe, C22630Aos c22630Aos) {
        String str;
        synchronized (c135566Xe) {
            C24750yX.A0G(c22630Aos, 1);
            C1518478p c1518478pA02 = A02(interfaceC55983Rtk, c135566Xe);
            String strAug = interfaceC55983Rtk.Aug();
            Map map = c135566Xe.A0A;
            C52819Pty c52819PtyA01 = A01(c135566Xe, strAug, interfaceC55983Rtk, map);
            try {
                C24750yX.A0G(strAug, 0);
                Map map2 = c135566Xe.A0B;
                C7BZ c7bz = (C7BZ) map2.get(strAug);
                if (c7bz == null) {
                    c7bz = new C7BZ();
                }
                A07(c7bz, interfaceC55983Rtk.AiS());
                map2.put(strAug, c7bz);
                Map map3 = c135566Xe.A0C;
                C184668mM c184668mM = (C184668mM) map3.get(strAug);
                String str2 = c135566Xe.A03;
                if (str2 != null) {
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str2);
                    str = characterInstance.last() > 0 ? c135566Xe.A03 : "Sessionless";
                }
                String strB3c = interfaceC55983Rtk.B3c();
                if (strB3c == null) {
                    strB3c = c135566Xe.A04;
                }
                List listA07 = C24750yX.A07(c1518478pA02);
                A09(interfaceC55983Rtk, c135566Xe, c1518478pA02);
                Op1 op1 = new Op1(c7bz, c52819PtyA01, null, c184668mM, str, strAug, strB3c, listA07);
                A04(interfaceC55983Rtk, c135566Xe);
                if (A09(interfaceC55983Rtk, c135566Xe, c1518478pA02)) {
                    int iIntValue = c135566Xe.A01.A00.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                throw C18N.A16();
                            }
                        } else if (c135566Xe.A05) {
                            c22630Aos.A00(op1, null, A03(c135566Xe, strAug));
                        }
                        c135566Xe.A0D.put(strAug, c1518478pA02);
                        if (c52819PtyA01 != null) {
                        }
                    } else {
                        c22630Aos.A00(op1, null, A03(c135566Xe, strAug));
                        c135566Xe.A0D.put(strAug, C1518478p.A00(strAug));
                        map.remove(strAug);
                        map2.remove(strAug);
                        c135566Xe.A08.remove(strAug);
                        map3.remove(strAug);
                    }
                } else {
                    c135566Xe.A0D.put(strAug, c1518478pA02);
                    if (c52819PtyA01 != null) {
                        map.put(strAug, c52819PtyA01);
                    }
                }
                c22630Aos.A00(op1, false, A03(c135566Xe, strAug));
            } catch (Throwable th) {
            }
        }
    }

    public static void A06(C184638mJ c184638mJ, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, long j) {
        if (num9 != null) {
            C184658mL c184658mL = c184638mJ.A01;
            List list = c184658mL.A07;
            int iIntValue = num9.intValue();
            A08(list, 1, iIntValue, j);
            A08(c184658mL.A02, 50, iIntValue, j);
            A08(c184658mL.A04, 100, iIntValue, j);
        }
        if (num3 != null) {
            C184658mL c184658mL2 = c184638mJ.A01;
            List list2 = c184658mL2.A03;
            int iIntValue2 = num3.intValue();
            A08(list2, 50, iIntValue2, j);
            A08(c184658mL2.A05, 100, iIntValue2, j);
        }
        if (num8 != null) {
            int iIntValue3 = num8.intValue();
            C184668mM c184668mM = c184638mJ.A02;
            Integer num11 = c184668mM.A02;
            c184668mM.A02 = Integer.valueOf(Math.max(num11 != null ? num11.intValue() : 0, iIntValue3));
        }
        if (num10 != null) {
            int iIntValue4 = num10.intValue();
            C184668mM c184668mM2 = c184638mJ.A02;
            Integer num12 = c184668mM2.A03;
            c184668mM2.A03 = Integer.valueOf(Math.max(num12 != null ? num12.intValue() : 0, iIntValue4));
        }
        if (num6 != null) {
            int iIntValue5 = num6.intValue();
            C184668mM c184668mM3 = c184638mJ.A02;
            Integer num13 = c184668mM3.A06;
            c184668mM3.A06 = Integer.valueOf(Math.max(num13 != null ? num13.intValue() : 0, iIntValue5));
        }
        if (num7 != null) {
            int iIntValue6 = num7.intValue();
            C184668mM c184668mM4 = c184638mJ.A02;
            Integer num14 = c184668mM4.A07;
            c184668mM4.A07 = Integer.valueOf(Math.max(num14 != null ? num14.intValue() : 0, iIntValue6));
        }
        if (num4 != null) {
            int iIntValue7 = num4.intValue();
            C184668mM c184668mM5 = c184638mJ.A02;
            Integer num15 = c184668mM5.A04;
            c184668mM5.A04 = Integer.valueOf(Math.max(num15 != null ? num15.intValue() : 0, iIntValue7));
        }
        if (num5 != null) {
            int iIntValue8 = num5.intValue();
            C184668mM c184668mM6 = c184638mJ.A02;
            Integer num16 = c184668mM6.A05;
            c184668mM6.A05 = Integer.valueOf(Math.max(num16 != null ? num16.intValue() : 0, iIntValue8));
        }
        if (num != null) {
            int iIntValue9 = num.intValue();
            C184668mM c184668mM7 = c184638mJ.A02;
            Integer num17 = c184668mM7.A00;
            c184668mM7.A00 = Integer.valueOf(Math.max(num17 != null ? num17.intValue() : 0, iIntValue9));
        }
        if (num2 != null) {
            int iIntValue10 = num2.intValue();
            C184668mM c184668mM8 = c184638mJ.A02;
            Integer num18 = c184668mM8.A01;
            c184668mM8.A01 = Integer.valueOf(Math.max(num18 != null ? num18.intValue() : 0, iIntValue10));
        }
    }

    public static final void A07(C7BZ c7bz, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC55946Rsz interfaceC55946Rsz = (InterfaceC55946Rsz) it.next();
            C24750yX.A0G(interfaceC55946Rsz, 0);
            c7bz.A00.put(interfaceC55946Rsz.DEY(), interfaceC55946Rsz);
        }
    }

    public static final void A08(List list, int i, int i2, long j) {
        C184678mN c184678mN = (C184678mN) AbstractC12100Xa.A0X(list);
        if (i2 >= i) {
            if (c184678mN == null || c184678mN.A00 != -1) {
                list.add(new C184678mN(j, -1L));
                return;
            }
            return;
        }
        if (c184678mN == null || c184678mN.A00 != -1) {
            return;
        }
        c184678mN.A00 = j;
    }

    public static final boolean A09(InterfaceC55983Rtk interfaceC55983Rtk, C135566Xe c135566Xe, C1518478p c1518478p) {
        List list = c1518478p.A01.A07;
        if (c135566Xe.A01.A03 && interfaceC55983Rtk.BFV() == CKK.A05) {
            return true;
        }
        if (list.isEmpty() || ((C184678mN) list.get(list.size() - 1)).A00 == -1) {
            return interfaceC55983Rtk.BFV() == CKK.A05 && !c1518478p.A00.A01();
        }
        return true;
    }
}
