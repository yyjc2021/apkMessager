package p000X;

import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsq */
/* loaded from: classes8.dex */
public final class C41973Jsq {
    public int A00;
    public C36704Hbr A01;
    public JA7 A02;
    public J7S A03;
    public J7S A04;
    public J5P A05;

    /* JADX WARN: Code restructure failed: missing block: B:217:0x009b, code lost:
    
        if (r2 != null) goto L204;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HTZ A00(SparseArray sparseArray, C42121sv c42121sv, HTZ htz, JA7 ja7, Object obj, List list) {
        JSH jshA00;
        HTZ htz2;
        HTZ htzA00;
        C40830JUh c40830JUh = null;
        if (obj != null) {
            if (obj instanceof List) {
                List list2 = (List) obj;
                jshA00 = JGB.A00(C18N.A0p(list2), C18N.A0w(list2, 2), list, (Map) list2.get(1));
            } else if (obj instanceof JSH) {
                jshA00 = (JSH) obj;
            }
            if (jshA00 instanceof C39345InS) {
                int iIntValue = ((C39345InS) jshA00).A00.intValue();
                List listAeZ = htz.AeZ(143);
                if (iIntValue < 0 || iIntValue >= listAeZ.size()) {
                    JGA.A00(htz);
                    String str = jshA00.A00;
                    StringBuilder sb = new StringBuilder("[");
                    Iterator it = listAeZ.iterator();
                    while (it.hasNext()) {
                        sb.append(((HTZ) it.next()).A05);
                        sb.append(", ");
                    }
                    sb.append("]");
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("BloksCrash: children-binding index ");
                    sbA0k.append(iIntValue);
                    sbA0k.append(" scopeKey: ");
                    sbA0k.append(str);
                    AbstractC36438HSt.A1X(" out of bounds for array of size ", sbA0k, listAeZ);
                    sbA0k.append(" ");
                    throw new IndexOutOfBoundsException(AnonymousClass001.A0e(sb.toString(), sbA0k));
                }
                htz2 = (HTZ) listAeZ.get(iIntValue);
            } else if (jshA00 instanceof C39344InR) {
                String str2 = ((C39344InR) jshA00).A00;
                HYN hyn = ja7.A00;
                C40748JQs c40748JQs = (C40748JQs) hyn.A05.get(str2);
                if (c40748JQs != null) {
                    c40830JUh = c40748JQs.A00.A00.A00;
                    if (c40830JUh != null) {
                        htz2 = c40830JUh.A00;
                    }
                    JGA.A00(htz);
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0x("Unable to find template ID ", str2, " in tree resources for scope key ", jshA00.A00));
                }
                htz2 = (HTZ) hyn.A06.get(str2);
            }
            int iA00 = ja7.A01.A00(htz, htz2, jshA00.A00);
            LinkedList linkedList = new LinkedList(jshA00.A01);
            AnonymousClass001.A1J(linkedList, iA00);
            String strA00 = AbstractC36694Hbh.A00(C0RG.A01, linkedList);
            Map map = jshA00.A02;
            if (!map.isEmpty()) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    c42121sv.A0D(AbstractC36694Hbh.A01(AnonymousClass001.A0j(entryA13), strA00), entryA13.getValue());
                }
            }
            if (sparseArray == null || (htzA00 = (HTZ) sparseArray.get(iA00)) == null || htzA00.A08 != htz2) {
                AbstractC40851qU.A01("TemplateBindingHelper.inflateTemplate");
                htzA00 = AbstractC36696Hbj.A00(null, new C42741KJo(jshA00, htz, ja7, linkedList), htz2);
                AbstractC40851qU.A00();
                if (c40830JUh != null) {
                    C24750yX.A0G(htzA00, 1);
                    if (c40830JUh.A06 != null) {
                        C36624HaZ c36624HaZA00 = ja7.A00(htzA00, null, null);
                        List<C36526HXd> list3 = c40830JUh.A06;
                        List list4 = htzA00.A0A;
                        if (list4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String strA002 = AbstractC36694Hbh.A00(C0RG.A00, list4);
                        C24750yX.A0C(strA002);
                        for (C36526HXd c36526HXd : list3) {
                            String strA01 = AbstractC36694Hbh.A01(c36526HXd.A01, strA002);
                            C24750yX.A0C(strA01);
                            Map map2 = ja7 instanceof C39382Io3 ? ((C39382Io3) ja7).A05 : ((C39381Io2) ja7).A00;
                            if (!map2.containsKey(strA01)) {
                                Object objA00 = AbstractC36690Hbd.A00(c36624HaZA00, c36526HXd.A03);
                                map2.put(strA01, objA00);
                                J7I j7i = ja7.A03;
                                C36815Hdj c36815Hdj = new C36815Hdj(strA01, objA00);
                                synchronized (j7i) {
                                    if (j7i.A01 != 2) {
                                        if (j7i.A01 == 0) {
                                            if (j7i.A02 == null) {
                                                j7i.A02 = AnonymousClass001.A0t();
                                            }
                                            List list5 = j7i.A02;
                                            if (list5 != null) {
                                                list5.add(c36815Hdj);
                                            }
                                        } else {
                                            HYP hyp = j7i.A00;
                                            if (C2IO.A03()) {
                                                HYP.A03(hyp, c36815Hdj);
                                            } else {
                                                HYP.A0P.post(new KXC(hyp, c36815Hdj, j7i));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return htzA00;
        }
        return null;
    }

    public static C41973Jsq A01(JA7 ja7, J7S j7s, J7S j7s2, J5P j5p, int i) {
        C36704Hbr c36704Hbr = C36704Hbr.A00;
        C24750yX.A0G(c36704Hbr, 6);
        C41973Jsq c41973Jsq = new C41973Jsq();
        c41973Jsq.A00 = i;
        c41973Jsq.A04 = j7s;
        c41973Jsq.A03 = j7s2;
        c41973Jsq.A02 = ja7;
        c41973Jsq.A05 = j5p;
        c41973Jsq.A01 = c36704Hbr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41973Jsq;
    }

    public static final String A02(long j) {
        int i = (int) (j >>> 60);
        if (i == 0) {
            return "Test";
        }
        if (i == 1) {
            return "AttributeBinding";
        }
        if (i == 2) {
            return "MergeList";
        }
        if (i == 3) {
            return "Resolve";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unknown signal type: ");
        sbA0k.append(i);
        sbA0k.append(" for signal with id: ");
        sbA0k.append(j);
        throw C18O.A0R(sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x009e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(Object obj, long j, Object obj2, Object obj3) {
        JT4 jt4;
        char c;
        AbstractC22360AkL.A1O(obj2, obj3);
        int i = (int) (j >>> 60);
        try {
            if (i != 1) {
                if (i == 2) {
                    if (obj2 != obj3) {
                        return AbstractC36679HbS.A00(((J2Z) obj2).A00, ((J2Z) obj3).A00);
                    }
                    return true;
                }
                if (i != 3) {
                    return obj2.equals(obj3);
                }
                C40176J3q c40176J3q = (C40176J3q) obj2;
                C40176J3q c40176J3q2 = (C40176J3q) obj3;
                return c40176J3q.A00 == c40176J3q2.A00 && c40176J3q.A01 == c40176J3q2.A01;
            }
            if (obj2 != obj3) {
                if (!(obj instanceof JT4) || (jt4 = (JT4) obj) == null) {
                    throw AnonymousClass001.A0O();
                }
                int i2 = jt4.A00;
                HTZ htz = jt4.A01;
                HY8 hy8A00 = AbstractC36539HXs.A00();
                int i3 = htz.A05;
                int[] iArrBGb = hy8A00.BGb(i3);
                int length = iArrBGb.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        int[] iArrB6T = AbstractC36539HXs.A00().B6T(i3);
                        int length2 = iArrB6T.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length2) {
                                c = 0;
                                break;
                            }
                            if (iArrB6T[i5] == i2) {
                                c = 2;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        if (iArrBGb[i4] == i2) {
                            c = 1;
                            break;
                        }
                        i4++;
                    }
                }
                J2Z j2z = (J2Z) obj2;
                J2Z j2z2 = (J2Z) obj3;
                if (c != 1) {
                    Object obj4 = j2z.A00;
                    if (c != 2) {
                        return C24750yX.areEqual(obj4, j2z2.A00);
                    }
                    if (!(obj4 instanceof List)) {
                        obj4 = null;
                    }
                    Object obj5 = j2z2.A00;
                    return AbstractC36679HbS.A00(obj4, obj5 instanceof List ? obj5 : null);
                }
                if (j2z.A00 == j2z2.A00) {
                    return true;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final C41973Jsq A04(J7S j7s) {
        if (j7s == null || j7s == this.A04) {
            return this;
        }
        JA7 c39382Io3 = this.A02;
        if (!(c39382Io3 instanceof C39381Io2)) {
            if (!(c39382Io3 instanceof C39382Io3)) {
                throw C18N.A16();
            }
            c39382Io3 = new C39382Io3(c39382Io3.A02, j7s, this.A03);
        }
        return A01(c39382Io3, j7s, this.A03, this.A05, this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1066:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x020f A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:835:0x0207, B:839:0x0216, B:841:0x021a, B:837:0x020f), top: B:1019:0x0207, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:896:0x036c A[PHI: r23
      0x036c: PHI (r23v2 int) = (r23v1 int), (r23v3 int) binds: [B:887:0x033e, B:895:0x036a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:949:0x045b A[Catch: all -> 0x046c, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x046c, blocks: (B:818:0x01bb, B:824:0x01c7, B:956:0x046b, B:825:0x01cf, B:827:0x01d5, B:829:0x01da, B:832:0x01f9, B:833:0x0204, B:842:0x021d, B:843:0x021e, B:870:0x02ad, B:955:0x046a, B:847:0x0240, B:953:0x0465, B:848:0x0248, B:849:0x024e, B:851:0x0252, B:853:0x0256, B:855:0x025a, B:857:0x025f, B:859:0x0268, B:861:0x0274, B:864:0x0285, B:865:0x0289, B:867:0x029c, B:868:0x029d, B:866:0x0296, B:869:0x02a0, B:871:0x02b1, B:872:0x02b7, B:949:0x045b, B:835:0x0207, B:839:0x0216, B:841:0x021a, B:837:0x020f, B:830:0x01e4, B:844:0x0238, B:845:0x023e), top: B:1022:0x01bb, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:953:0x0465 A[Catch: all -> 0x046c, TRY_ENTER, TryCatch #7 {all -> 0x046c, blocks: (B:818:0x01bb, B:824:0x01c7, B:956:0x046b, B:825:0x01cf, B:827:0x01d5, B:829:0x01da, B:832:0x01f9, B:833:0x0204, B:842:0x021d, B:843:0x021e, B:870:0x02ad, B:955:0x046a, B:847:0x0240, B:953:0x0465, B:848:0x0248, B:849:0x024e, B:851:0x0252, B:853:0x0256, B:855:0x025a, B:857:0x025f, B:859:0x0268, B:861:0x0274, B:864:0x0285, B:865:0x0289, B:867:0x029c, B:868:0x029d, B:866:0x0296, B:869:0x02a0, B:871:0x02b1, B:872:0x02b7, B:949:0x045b, B:835:0x0207, B:839:0x0216, B:841:0x021a, B:837:0x020f, B:830:0x01e4, B:844:0x0238, B:845:0x023e), top: B:1022:0x01bb, inners: #5, #9 }] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.AbstractCollection, java.util.AbstractList, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [X.HTZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C40197J4l A05(long j) throws Throwable {
        boolean z;
        C40197J4l c40197J4l;
        boolean z2;
        C40196J4k c40196J4k;
        Object obj;
        ArrayList arrayListA0t;
        Object objApply;
        int i;
        JT4 jt4;
        Object c39380Io1;
        Object c39380Io12;
        boolean zBc3;
        String[] strArr;
        Object obj2;
        SparseArray sparseArrayA0f;
        C42121sv c42121sv;
        ?? A00;
        C39380Io1 c39380Io13;
        C39380Io1 c39380Io14;
        List list;
        C39380Io1 c39380Io15;
        C40196J4k c40196J4k2;
        List list2;
        JT4 jt42;
        Object objA1I = AbstractC36435HSq.A1I(AbstractC41189Jdd.A00());
        if (objA1I == null) {
            objA1I = null;
        }
        Object obj3 = AbstractC41189Jdd.A00()[2];
        if (obj3 == null) {
            obj3 = null;
        }
        Number number = (Number) obj3;
        if (number != null && number.longValue() == j) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P(AbstractC10760Rg.A0k("Forbidden: Signal of type [", A02(j), "] cannot depend on itself"));
            if (((int) (j >>> 60)) != 1 || !(objA1I instanceof JT4) || (jt42 = (JT4) objA1I) == null) {
                throw illegalStateExceptionA0P;
            }
            C39380Io1 c39380Io16 = new C39380Io1(null, null, jt42.A03, null);
            C40197J4l c40197J4l2 = new C40197J4l();
            c40197J4l2.A01 = c39380Io16;
            c40197J4l2.A00 = objA1I;
            c40197J4l2.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40197J4l2;
        }
        J7S j7s = this.A03;
        C40197J4l c40197J4lA00 = j7s.A00(j);
        AbstractC41189Jdd.A00()[2] = Long.valueOf(j);
        if (c40197J4lA00 != null) {
            z = true;
            c40197J4l = null;
        } else {
            z = false;
            J7S j7s2 = this.A04;
            if (j7s2 != null) {
                c40197J4lA00 = j7s2.A00(j);
                if (c40197J4lA00 != null) {
                    Object obj4 = c40197J4lA00.A01;
                    C24750yX.A0G(obj4, 3);
                    int i2 = (int) (j >>> 60);
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        boolean zA00 = false;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                C39379Io0 c39379Io0 = (C39379Io0) obj4;
                                if (!(objA1I instanceof List) || objA1I == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                zA00 = AbstractC36679HbS.A00(objA1I, c39379Io0.A01);
                            } else {
                                if (!(objA1I instanceof C40196J4k) || (c40196J4k = (C40196J4k) objA1I) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                HTZ htz = ((C40176J3q) obj4).A01;
                                HTZ htz2 = c40196J4k.A00;
                                if (htz == htz2) {
                                    J5P j5p = this.A05;
                                    int i3 = htz2.A04;
                                    synchronized (j5p.A02) {
                                        try {
                                            obj = j5p.A00.get(i3);
                                            List<C42647KFq> list3 = j5p.A03;
                                            arrayListA0t = null;
                                            if (list3 != null) {
                                                for (C42647KFq c42647KFq : list3) {
                                                    if (c42647KFq.A00 == i3) {
                                                        if (arrayListA0t == null) {
                                                            arrayListA0t = AnonymousClass001.A0t();
                                                        }
                                                        arrayListA0t.add(c42647KFq);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if (arrayListA0t == null || arrayListA0t.isEmpty()) {
                                        objApply = obj;
                                    } else {
                                        int size = arrayListA0t.size();
                                        objApply = obj;
                                        for (int i4 = 0; i4 < size; i4++) {
                                            objApply = ((C42647KFq) arrayListA0t.get(i4)).A01.apply(objApply);
                                        }
                                    }
                                    c40196J4k.A01 = objApply;
                                    c40196J4k.A02 = arrayListA0t;
                                    zA00 = AbstractC36679HbS.A00(objApply, obj);
                                }
                            }
                            if (zA00) {
                                Object obj5 = AbstractC41189Jdd.A00()[1];
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                AbstractC36435HSq.A1X(null, 1);
                                long[] jArr = c40197J4lA00.A02;
                                if (jArr != null) {
                                    for (long j2 : jArr) {
                                        if (A06(j2)) {
                                            z2 = false;
                                            break;
                                        }
                                    }
                                    z2 = true;
                                    AbstractC36435HSq.A1X(obj5, 1);
                                    if (!z2) {
                                        if (i2 == 1) {
                                            this.A02.A01((C39380Io1) obj4);
                                        }
                                        c40197J4l = c40197J4lA00;
                                    }
                                } else {
                                    z2 = true;
                                    AbstractC36435HSq.A1X(obj5, 1);
                                    if (!z2) {
                                    }
                                }
                            }
                        } else {
                            String[] strArr2 = ((C39380Io1) obj4).A02;
                            if (strArr2 == null || !this.A02.A02(strArr2)) {
                            }
                        }
                    }
                }
            } else {
                c40197J4lA00 = null;
            }
            c40197J4l = c40197J4lA00;
            c40197J4lA00 = null;
        }
        C36538HXr c36538HXr = HYU.A01;
        Number number2 = (Number) c36538HXr.A01();
        if (c40197J4lA00 == null) {
            C40917JXu c40917JXu = new C40917JXu(c40197J4l != null ? c40197J4l.A02 : null);
            Object obj6 = AbstractC41189Jdd.A00()[1];
            AbstractC36435HSq.A1X(c40917JXu, 1);
            try {
                try {
                    try {
                        c36538HXr.A02(0);
                        Object obj7 = c40197J4l != null ? c40197J4l.A01 : null;
                        i = (int) (j >>> 60);
                        try {
                            AbstractC36438HSt.A1V(AbstractC10760Rg.A0Z("compute", A02(j)));
                        } catch (Throwable th2) {
                            AbstractC36438HSt.A11();
                            throw th2;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw AbstractC10760Rg.A03("No signal for type ", i);
                                }
                                if (!(objA1I instanceof C40196J4k) || (c40196J4k2 = (C40196J4k) objA1I) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                HTZ htz3 = c40196J4k2.A00;
                                int i5 = htz3.A05;
                                try {
                                    AbstractC36438HSt.A1V(AbstractC10760Rg.A0V("resolveModel: ", i5));
                                    C22681Aph c22681Aph = HY0.A00().A03;
                                    J5P j5p2 = this.A05;
                                    Pair pairA1C = c22681Aph.A1C(j5p2.A01, htz3, c40196J4k2.A01);
                                    if (pairA1C == null) {
                                        throw C18O.A0V("Expected a valid resolve result for model with style id: ", i5);
                                    }
                                    AbstractC36438HSt.A11();
                                    int i6 = htz3.A04;
                                    Object obj8 = pairA1C.second;
                                    List list4 = c40196J4k2.A02;
                                    synchronized (j5p2.A02) {
                                        if (obj8 == null) {
                                            try {
                                                if (j5p2.A00.indexOfKey(i6) >= 0) {
                                                    j5p2.A00.put(i6, obj8);
                                                }
                                                if (list4 != null && (list2 = j5p2.A03) != null) {
                                                    list2.removeAll(list4);
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                    c40196J4k2.A01 = null;
                                    c40196J4k2.A02 = null;
                                    Object obj9 = pairA1C.first;
                                    C24750yX.A0B(obj9);
                                    InterfaceC89304El interfaceC89304El = (InterfaceC89304El) obj9;
                                    C24750yX.A0G(interfaceC89304El, 1);
                                    C40176J3q c40176J3q = new C40176J3q();
                                    c40176J3q.A00 = interfaceC89304El;
                                    c40176J3q.A01 = htz3;
                                    c39380Io15 = c40176J3q;
                                } catch (Throwable th4) {
                                    th = th4;
                                    zBc3 = AbstractC40851qU.A01.Bc3();
                                    if (zBc3) {
                                    }
                                }
                                AbstractC36438HSt.A11();
                                throw th2;
                            }
                            if (!(objA1I instanceof List) || (((objA1I instanceof C0SI) && !(objA1I instanceof C0KQ)) || (list = (List) objA1I) == null)) {
                                throw AnonymousClass001.A0O();
                            }
                            int size2 = list.size();
                            List listA0v = list;
                            int iA05 = 0;
                            for (int i7 = 0; i7 < size2; i7++) {
                                HTZ htz4 = (HTZ) list.get(i7);
                                if (htz4.A05 == 16851) {
                                    List listAeZ = htz4.AeZ(32);
                                    C24750yX.A0C(listAeZ);
                                    if (!listAeZ.isEmpty()) {
                                        if (listA0v == list) {
                                            listA0v = AnonymousClass001.A0v(listA0v);
                                        }
                                        int i8 = i7 + iA05;
                                        listA0v.remove(i8);
                                        listA0v.addAll(i8, listAeZ);
                                        iA05 += AnonymousClass001.A05(listAeZ);
                                    }
                                } else {
                                    listA0v.set(i7 + iA05, htz4);
                                }
                            }
                            C39379Io0 c39379Io02 = new C39379Io0();
                            ((J2Z) c39379Io02).A00 = listA0v;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39379Io02.A00 = listA0v;
                            c39379Io02.A01 = list;
                            c39380Io15 = c39379Io02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39380Io14 = c39380Io15;
                            AbstractC36438HSt.A11();
                            c39380Io1 = c39380Io14;
                        } else {
                            C24750yX.A0K(objA1I, "null cannot be cast to non-null type com.instagram.common.bloks.signals.AttributeBindingArgs");
                            JT4 jt43 = (JT4) objA1I;
                            zBc3 = AbstractC40851qU.A01.Bc3();
                            int i9 = jt43.A00;
                            HTZ htz5 = jt43.A01;
                            InterfaceC44543KyP interfaceC44543KyP = jt43.A02;
                            Object objA01 = jt43.A03;
                            if (zBc3) {
                                try {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("evaluateAttribute: ");
                                    sbA0k.append(AbstractC36692Hbf.A02(htz5));
                                    sbA0k.append(':');
                                    AbstractC40851qU.A01(AbstractC93734aB.A1A(sbA0k, i9));
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (zBc3) {
                                        throw th;
                                    }
                                    AbstractC40851qU.A00();
                                    throw th;
                                }
                            }
                            List list5 = htz5.A0A;
                            List list6 = list5;
                            if (list5 == null) {
                                list6 = C17700kr.A00;
                            }
                            C42748KJv c42748KJv = new C42748KJv();
                            JA7 ja7 = this.A02;
                            try {
                                objA01 = AbstractC36680HbT.A01(ja7.A00(htz5, c42748KJv, interfaceC44543KyP), C44871L9k.A01, interfaceC44543KyP, C0RG.A00);
                            } catch (C43276Kc6 unused) {
                            }
                            if (C42748KJv.A00().A01 == 0) {
                                strArr = 0;
                            } else {
                                C2JQ c2jqA00 = C42748KJv.A00();
                                strArr = new String[c2jqA00.A01];
                                Object[] objArr = c2jqA00.A03;
                                long[] jArr2 = c2jqA00.A02;
                                int length = jArr2.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    int i11 = 0;
                                    while (true) {
                                        long j3 = jArr2[i10];
                                        if ((j3 & ((j3 ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i12 = 8 - (((i10 - length) ^ (-1)) >>> 31);
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                if ((j3 & 255) < 128) {
                                                    strArr[i11] = objArr[(i10 << 3) + i13];
                                                    i11++;
                                                }
                                                j3 >>= 8;
                                            }
                                            if (i12 != 8) {
                                                break;
                                            }
                                            if (i10 == length) {
                                                break;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                            }
                            C42748KJv.A00().A06();
                            SparseArray sparseArray = (!(obj7 instanceof C39380Io1) || (c39380Io13 = (C39380Io1) obj7) == null) ? null : c39380Io13.A00;
                            HY8 hy8A00 = AbstractC36539HXs.A00();
                            int i14 = htz5.A05;
                            int[] iArrB6T = hy8A00.B6T(i14);
                            int length2 = iArrB6T.length;
                            boolean z3 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length2) {
                                    break;
                                }
                                if (iArrB6T[i15] == i9) {
                                    z3 = true;
                                    break;
                                }
                                i15++;
                            }
                            C42121sv c42121sv2 = null;
                            if (z3) {
                                c42121sv = new C42121sv(6);
                                sparseArrayA0f = AbstractC36435HSq.A0f();
                                List list7 = objA01 instanceof List ? (List) objA01 : null;
                                A00 = AnonymousClass001.A0t();
                                if (list7 != null) {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        HTZ htzA00 = A00(sparseArray, c42121sv, htz5, ja7, it.next(), list6);
                                        if (htzA00 != null) {
                                            if (htzA00.A05 == 16851) {
                                                List listA0J = htzA00.A0J();
                                                if (!listA0J.isEmpty()) {
                                                    A00.addAll(listA0J);
                                                }
                                            } else {
                                                A00.add(htzA00);
                                            }
                                        }
                                    }
                                }
                                int size3 = A00.size();
                                for (int i16 = 0; i16 < size3; i16++) {
                                    sparseArrayA0f.put(((HTZ) A00.get(i16)).A04, A00.get(i16));
                                }
                            } else {
                                int[] iArrBGb = AbstractC36539HXs.A00().BGb(i14);
                                for (int i17 : iArrBGb) {
                                    if (i17 == i9) {
                                        c42121sv = new C42121sv(6);
                                        A00 = A00(sparseArray, c42121sv, htz5, ja7, objA01, list6);
                                        if (A00 != 0) {
                                            sparseArrayA0f = AbstractC36435HSq.A0f();
                                            sparseArrayA0f.put(A00.A04, A00);
                                        } else {
                                            sparseArrayA0f = null;
                                        }
                                    }
                                }
                                obj2 = objA01;
                                sparseArrayA0f = null;
                                C39380Io1 c39380Io17 = new C39380Io1(sparseArrayA0f, c42121sv2, obj2, strArr);
                                ja7.A01(c39380Io17);
                                c39380Io14 = c39380Io17;
                                if (zBc3) {
                                    AbstractC40851qU.A00();
                                    c39380Io14 = c39380Io17;
                                }
                                AbstractC36438HSt.A11();
                                c39380Io1 = c39380Io14;
                            }
                            obj2 = A00;
                            if (c42121sv.A01 != 0) {
                                c42121sv2 = c42121sv;
                                obj2 = A00;
                            }
                            C39380Io1 c39380Io172 = new C39380Io1(sparseArrayA0f, c42121sv2, obj2, strArr);
                            ja7.A01(c39380Io172);
                            c39380Io14 = c39380Io172;
                            if (zBc3) {
                            }
                            AbstractC36438HSt.A11();
                            c39380Io1 = c39380Io14;
                        }
                    } catch (Exception e) {
                        i = (int) (j >>> 60);
                        if (i != 1 || !(objA1I instanceof JT4) || (jt4 = (JT4) objA1I) == null) {
                            throw e;
                        }
                        c39380Io1 = new C39380Io1(null, null, jt4.A03, null);
                    }
                    if (c40197J4l != null) {
                        Object obj10 = c40197J4l.A01;
                        boolean zA03 = A03(objA1I, j, c39380Io1, obj10);
                        c39380Io12 = c39380Io1;
                        if (zA03) {
                            if (i == 1) {
                                C24750yX.A0G(obj10, 1);
                                C39380Io1 c39380Io18 = (C39380Io1) c39380Io1;
                                c39380Io12 = new C39380Io1(c39380Io18.A00, c39380Io18.A01, ((J2Z) obj10).A00, c39380Io18.A02);
                            } else if (i != 2) {
                                c39380Io12 = c39380Io1;
                                if (i != 3) {
                                    throw AbstractC10760Rg.A03("No signal for type ", i);
                                }
                            } else {
                                C24750yX.A0G(obj10, 1);
                                List list8 = ((C39379Io0) obj10).A00;
                                List list9 = ((C39379Io0) c39380Io1).A01;
                                C24750yX.A0G(list9, 2);
                                C39379Io0 c39379Io03 = new C39379Io0();
                                ((J2Z) c39379Io03).A00 = list8;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c39379Io03.A00 = list8;
                                c39379Io03.A01 = list9;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c39380Io12 = c39379Io03;
                            }
                        }
                    }
                    long[] jArrA01 = c40917JXu.A01();
                    c40197J4lA00 = new C40197J4l();
                    c40197J4lA00.A01 = c39380Io12;
                    c40197J4lA00.A00 = objA1I;
                    c40197J4lA00.A02 = jArrA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } finally {
                    c36538HXr.A02(number2);
                }
            } finally {
                AbstractC36435HSq.A1X(obj6, 1);
            }
        }
        if (!z) {
            synchronized (j7s.A01) {
                j7s.A00.put(j, c40197J4lA00);
            }
        }
        if (number2 == null || number2.intValue() != 1) {
            Object obj11 = AbstractC41189Jdd.A00()[1];
            if (obj11 == null) {
                obj11 = null;
            }
            C40917JXu c40917JXu2 = (C40917JXu) obj11;
            if (c40917JXu2 != null) {
                c40917JXu2.A00(j);
            }
        }
        AbstractC36435HSq.A1X(number, 2);
        return c40197J4lA00;
    }

    public final boolean A06(long j) {
        C40197J4l c40197J4lA00;
        J7S j7s = this.A04;
        if (j7s == null || ((int) (j >>> 60)) == 4 || (c40197J4lA00 = j7s.A00(j)) == null) {
            return true;
        }
        C40197J4l c40197J4lA002 = this.A03.A00(j);
        if (c40197J4lA002 == null) {
            Object obj = c40197J4lA00.A00;
            Object obj2 = AbstractC41189Jdd.A00()[0];
            AbstractC36435HSq.A1X(obj, 0);
            try {
                c40197J4lA002 = A05(j);
            } finally {
                AbstractC36435HSq.A1X(obj2, 0);
            }
        }
        Long lValueOf = Long.valueOf(j);
        Object obj3 = AbstractC41189Jdd.A00()[2];
        AbstractC36435HSq.A1X(lValueOf, 2);
        try {
            return !A03(c40197J4lA00.A00, j, c40197J4lA002.A01, c40197J4lA00.A01);
        } finally {
            AbstractC36435HSq.A1X(obj3, 2);
        }
    }
}
