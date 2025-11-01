package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Xc */
/* loaded from: classes4.dex */
public final class C6Xc {
    public InterfaceC162307iW A00;
    public final EnumC135576Xf A01;
    public final InterfaceC17960lN A02;
    public final C135566Xe A03;
    public final E7E A04;
    public final List A05;
    public final C1PT A06;
    public final C48522Bt A07;

    public C6Xc(C1PT c1pt, InterfaceC17960lN interfaceC17960lN, C135556Xb c135556Xb, InterfaceC162307iW interfaceC162307iW, E7E e7e, C48522Bt c48522Bt) {
        boolean zAcD;
        C24750yX.A0G(e7e, 1);
        C24750yX.A0G(interfaceC17960lN, 2);
        C24750yX.A0G(interfaceC162307iW, 3);
        C24750yX.A0G(c48522Bt, 4);
        this.A04 = e7e;
        this.A02 = interfaceC17960lN;
        this.A00 = interfaceC162307iW;
        this.A07 = c48522Bt;
        this.A06 = c1pt;
        if (c48522Bt.A0F) {
            zAcD = c48522Bt.A0E;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c48522Bt.A0M).AcD(C1DO.A09, 36314846138016618L);
            c48522Bt.A0E = zAcD;
            c48522Bt.A0F = true;
        }
        c135556Xb.A03 = zAcD;
        this.A03 = new C135566Xe(c135556Xb, this.A00, c48522Bt);
        this.A01 = EnumC135576Xf.FB_GENERIC;
        this.A05 = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Op1 op1, C6Xc c6Xc, String str, boolean z) {
        boolean zA1V;
        boolean zA1V2;
        String strBGU;
        if (z) {
            op1.toString();
        }
        C03G c03g = new C03G();
        if (z) {
            C48522Bt c48522Bt = c6Xc.A07;
            if (c48522Bt.A08) {
                zA1V = c48522Bt.A07;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c48522Bt.A0M, 36314846141752202L);
                c48522Bt.A07 = zA1V;
                c48522Bt.A08 = true;
            }
            if (zA1V) {
                C1518478p c1518478p = (C1518478p) AbstractC12100Xa.A0a(op1.A07, 0);
                C184678mN c184678mN = (C184678mN) (c1518478p != null ? AbstractC12100Xa.A0a(c1518478p.A01.A07, 0) : null);
                C52819Pty c52819Pty = op1.A01;
                String strA17 = null;
                if (c52819Pty != null && !c52819Pty.A01()) {
                    HashMap mapA00 = c52819Pty.A00();
                    String strA172 = AbstractC93734aB.A17("pigeon_reserved_keyword_module", mapA00);
                    strA17 = strA172 == null ? AbstractC93734aB.A17("module", mapA00) : AbstractC18130li.A0J(strA172, '\"');
                }
                C1PT c1pt = c6Xc.A06;
                if (c1pt != null && c184678mN != null) {
                    c03g.element = c1pt.A00(strA17, c184678mN.A01, c184678mN.A00);
                    if (c48522Bt.A0B) {
                        zA1V2 = c48522Bt.A0A;
                    } else {
                        zA1V2 = C18N.A1V(C1DO.A09, c48522Bt.A0M, 36314846142014347L);
                        c48522Bt.A0A = zA1V2;
                        c48522Bt.A0B = true;
                    }
                    if (zA1V2) {
                        ((P11) c03g.element).A03 = true;
                    }
                }
            } else if (str != null) {
                boolean z2 = c48522Bt.A0D;
                if (z2) {
                    strBGU = c48522Bt.A02;
                } else {
                    strBGU = ((MobileConfigUnsafeContext) c48522Bt.A0M).BGU(C1DO.A09, 36877796095230785L);
                    c48522Bt.A02 = strBGU;
                    z2 = true;
                    c48522Bt.A0D = true;
                }
                if (strBGU != null) {
                    if (!z2) {
                        strBGU = ((MobileConfigUnsafeContext) c48522Bt.A0M).BGU(C1DO.A09, 36877796095230785L);
                        c48522Bt.A02 = strBGU;
                        c48522Bt.A0D = true;
                    }
                    if (AbstractC18130li.A0V(strBGU, str, false)) {
                    }
                }
            }
        }
        c6Xc.A00.Chl(new RunnableC22734Aqg(op1, c6Xc, str, c03g, z));
    }

    public final synchronized void A01() {
        C135566Xe c135566Xe = this.A03;
        synchronized (c135566Xe) {
            C135556Xb c135556Xb = c135566Xe.A01;
            if (c135556Xb.A02 && c135556Xb.A00 == C0RG.A01) {
                String str = c135566Xe.A03;
                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                characterInstance.setText(str);
                if (characterInstance.last() <= 0) {
                    c135566Xe.A03 = C18O.A0e();
                    c135566Xe.A05 = false;
                }
            }
        }
    }

    public final synchronized void A02() {
        C135566Xe c135566Xe = this.A03;
        C22450Alq c22450Alq = new C22450Alq(this, 16);
        synchronized (c135566Xe) {
            C135556Xb c135556Xb = c135566Xe.A01;
            if (c135556Xb.A02 && c135556Xb.A00 == C0RG.A01) {
                if (c135566Xe.A05) {
                    String str = c135566Xe.A03;
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str);
                    if (characterInstance.last() > 0) {
                    }
                }
                c135566Xe.A05 = true;
                c22450Alq.invoke();
                c135566Xe.A05 = false;
                c135566Xe.A03 = "";
                c135566Xe.A0A.clear();
                c135566Xe.A0D.clear();
                c135566Xe.A0B.clear();
                c135566Xe.A08.clear();
                c135566Xe.A0C.clear();
            }
        }
    }

    public final void A03(InterfaceC141116it interfaceC141116it) {
        C135566Xe c135566Xe = this.A03;
        synchronized (c135566Xe) {
            c135566Xe.A00 = interfaceC141116it;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(C28042DJn c28042DJn) {
        Map map;
        C7BZ c7bz;
        String str;
        C135566Xe c135566Xe = this.A03;
        boolean z = c135566Xe.A01.A02;
        C1518478p c1518478pA02 = C135566Xe.A02(c28042DJn, c135566Xe);
        String str2 = c28042DJn.A01;
        Map map2 = c135566Xe.A0A;
        C52819Pty c52819PtyA01 = C135566Xe.A01(c135566Xe, str2, c28042DJn, map2);
        synchronized (c135566Xe) {
            C24750yX.A0G(str2, 0);
            map = c135566Xe.A0B;
            c7bz = (C7BZ) map.get(str2);
        }
        if (c7bz == null) {
            c7bz = new C7BZ();
        }
        C135566Xe.A07(c7bz, c28042DJn.AiS());
        synchronized (c135566Xe) {
            map.put(str2, c7bz);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map3 = c135566Xe.A0C;
        C184668mM c184668mM = (C184668mM) map3.get(c28042DJn.Aug());
        String str3 = c135566Xe.A03;
        if (str3 != null) {
            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
            characterInstance.setText(str3);
            str = characterInstance.last() > 0 ? c135566Xe.A03 : "Sessionless";
        }
        String str4 = c28042DJn.A02;
        if (str4 == null) {
            str4 = c135566Xe.A04;
        }
        List listA07 = C24750yX.A07(c1518478pA02);
        C135566Xe.A09(c28042DJn, c135566Xe, c1518478pA02);
        Op1 op1 = new Op1(c7bz, c52819PtyA01, null, c184668mM, str, str2, str4, listA07);
        C135566Xe.A04(c28042DJn, c135566Xe);
        if (C135566Xe.A09(c28042DJn, c135566Xe, c1518478pA02)) {
            int iIntValue = c135566Xe.A01.A00.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                } else if (c135566Xe.A05) {
                    A00(op1, this, C135566Xe.A03(c135566Xe, str2), z);
                }
                c135566Xe.A0D.put(str2, c1518478pA02);
                if (c52819PtyA01 != null) {
                }
            } else {
                A00(op1, this, C135566Xe.A03(c135566Xe, str2), z);
                c135566Xe.A0D.put(str2, C1518478p.A00(str2));
                map2.remove(str2);
                map.remove(str2);
                c135566Xe.A08.remove(str2);
                map3.remove(str2);
            }
        } else {
            c135566Xe.A0D.put(str2, c1518478pA02);
            if (c52819PtyA01 != null) {
                map2.put(str2, c52819PtyA01);
            }
        }
        A00(op1, this, C135566Xe.A03(c135566Xe, str2), false);
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            it.next();
            this.A00.Chl(new RunnableC28693DfG(op1, c28042DJn));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00e6 A[Catch: all -> 0x0104, LOOP:0: B:103:0x00e0->B:105:0x00e6, LOOP_END, TryCatch #0 {, blocks: (B:70:0x000b, B:73:0x0028, B:74:0x002d, B:76:0x0037, B:78:0x0049, B:80:0x0056, B:81:0x0058, B:83:0x005c, B:84:0x005e, B:86:0x0083, B:94:0x0098, B:98:0x00c4, B:102:0x00d3, B:103:0x00e0, B:105:0x00e6, B:112:0x00ff, B:113:0x0103, B:99:0x00c8, B:101:0x00cc, B:106:0x00f4, B:95:0x009e, B:96:0x00bd), top: B:120:0x000b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A05(C28042DJn c28042DJn) {
        String str;
        Iterator it;
        C135566Xe c135566Xe = this.A03;
        boolean z = c135566Xe.A01.A02;
        synchronized (c135566Xe) {
            C1518478p c1518478pA02 = C135566Xe.A02(c28042DJn, c135566Xe);
            String str2 = c28042DJn.A01;
            Map map = c135566Xe.A0A;
            C52819Pty c52819PtyA01 = C135566Xe.A01(c135566Xe, str2, c28042DJn, map);
            try {
                C24750yX.A0G(str2, 0);
                Map map2 = c135566Xe.A0B;
                C7BZ c7bz = (C7BZ) map2.get(str2);
                if (c7bz == null) {
                    c7bz = new C7BZ();
                }
                C135566Xe.A07(c7bz, c28042DJn.AiS());
                map2.put(str2, c7bz);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Map map3 = c135566Xe.A0C;
                C184668mM c184668mM = (C184668mM) map3.get(c28042DJn.Aug());
                String str3 = c135566Xe.A03;
                if (str3 != null) {
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str3);
                    str = characterInstance.last() > 0 ? c135566Xe.A03 : "Sessionless";
                }
                String str4 = c28042DJn.A02;
                if (str4 == null) {
                    str4 = c135566Xe.A04;
                }
                List listA07 = C24750yX.A07(c1518478pA02);
                C135566Xe.A09(c28042DJn, c135566Xe, c1518478pA02);
                Op1 op1 = new Op1(c7bz, c52819PtyA01, null, c184668mM, str, str2, str4, listA07);
                C135566Xe.A04(c28042DJn, c135566Xe);
                if (C135566Xe.A09(c28042DJn, c135566Xe, c1518478pA02)) {
                    int iIntValue = c135566Xe.A01.A00.intValue();
                    if (iIntValue == 0) {
                        A00(op1, this, C135566Xe.A03(c135566Xe, str2), z);
                        c135566Xe.A0D.put(str2, C1518478p.A00(str2));
                        map.remove(str2);
                        map2.remove(str2);
                        c135566Xe.A08.remove(str2);
                        map3.remove(str2);
                    } else if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        c135566Xe.A0D.put(str2, c1518478pA02);
                    } else if (c135566Xe.A05) {
                        A00(op1, this, C135566Xe.A03(c135566Xe, str2), z);
                    } else {
                        c135566Xe.A0D.put(str2, c1518478pA02);
                    }
                    A00(op1, this, C135566Xe.A03(c135566Xe, str2), false);
                    it = this.A05.iterator();
                    while (it.hasNext()) {
                        it.next();
                        this.A00.Chl(new RunnableC28693DfG(op1, c28042DJn));
                    }
                } else {
                    c135566Xe.A0D.put(str2, c1518478pA02);
                }
                if (c52819PtyA01 != null) {
                    map.put(str2, c52819PtyA01);
                }
                A00(op1, this, C135566Xe.A03(c135566Xe, str2), false);
                it = this.A05.iterator();
                while (it.hasNext()) {
                }
            } catch (Throwable th) {
            }
        }
    }

    public final synchronized void A06(String str) {
        this.A03.A04 = str;
    }
}
