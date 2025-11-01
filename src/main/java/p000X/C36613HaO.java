package p000X;

import android.util.SparseArray;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.HaO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36613HaO {
    public static final C36613HaO A00 = new C36613HaO();

    public static final C36651Hb0 A00(C118825ig c118825ig, HYN hyn, C36651Hb0 c36651Hb0, HTZ htz, C36704Hbr c36704Hbr) {
        C24750yX.A0I(c118825ig, htz);
        C24750yX.A0G(c36704Hbr, 4);
        LBM lbmA03 = HYL.A03(c118825ig);
        SparseArray sparseArray = c118825ig.A01;
        Map mapEmptyMap = (Map) sparseArray.get(R.id._name_removed__res_0x7f0b023e);
        if (mapEmptyMap == null) {
            mapEmptyMap = Collections.emptyMap();
        }
        C24750yX.A0C(mapEmptyMap);
        C36601HaC c36601HaC = (C36601HaC) c118825ig.A00(R.id._name_removed__res_0x7f0b024d);
        C24750yX.A0C(c36601HaC);
        C36614HaP c36614HaP = new C36614HaP(hyn, c36601HaC, c36651Hb0, c36704Hbr, lbmA03, (String) sparseArray.get(R.id._name_removed__res_0x7f0b0247), mapEmptyMap);
        C36644Hat c36644Hat = new C36644Hat(AnonymousClass001.A0x());
        HTZ htzA01 = A00.A01(c36614HaP, htz, c36651Hb0 != null ? c36651Hb0.A01 : null, c36644Hat, AnonymousClass001.A0w());
        Set set = c36644Hat.A00;
        HashMap map = new HashMap(set.size());
        for (Object obj : set) {
            C24750yX.A0G(obj, 0);
            Object obj2 = c36614HaP.A00.A09.get(obj);
            if (obj2 == null && !c36614HaP.A00.A09.containsKey(obj)) {
                obj2 = C36614HaP.A0F;
            }
            map.put(obj, obj2);
        }
        Map map2 = c36614HaP.A00.A09;
        C24750yX.A0B(map2);
        return new C36651Hb0(c36614HaP.A03, htz, htzA01, c36614HaP.A07, c36614HaP.A05, c36614HaP.A06, map2, c36614HaP.A08, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0157 A[Catch: Kc1 -> 0x044d, RuntimeException -> 0x044f, all -> 0x0459, TryCatch #6 {Kc1 -> 0x044d, RuntimeException -> 0x044f, blocks: (B:34:0x0084, B:36:0x00a5, B:38:0x00a9, B:39:0x00ad, B:41:0x00b3, B:68:0x011b, B:70:0x011f, B:72:0x0122, B:75:0x012a, B:77:0x0134, B:79:0x0139, B:80:0x013d, B:82:0x0157, B:84:0x0165, B:91:0x0190, B:103:0x01f2, B:104:0x020f, B:106:0x0220, B:108:0x0224, B:111:0x022f, B:112:0x0231, B:113:0x0239, B:115:0x023f, B:117:0x024b, B:118:0x024f, B:119:0x0254, B:121:0x025a, B:130:0x0296, B:132:0x029c, B:133:0x02a1, B:109:0x022a, B:122:0x026d, B:125:0x0281, B:123:0x027d, B:127:0x0285, B:129:0x028d, B:227:0x0449, B:228:0x044c, B:135:0x02ae, B:86:0x0170, B:94:0x019b, B:95:0x01af, B:97:0x01cb, B:99:0x01d1, B:100:0x01da, B:60:0x00f8, B:65:0x0107, B:44:0x00bc, B:46:0x00c6, B:47:0x00cc, B:49:0x00d6, B:50:0x00d9, B:52:0x00dd, B:66:0x0110, B:137:0x02b8, B:139:0x02c4, B:140:0x02c9, B:142:0x02d8, B:147:0x02e5, B:148:0x02e9, B:150:0x02f9, B:152:0x0303, B:154:0x0309, B:155:0x030d, B:157:0x0316, B:158:0x0319, B:159:0x031d, B:160:0x0320, B:163:0x0335, B:167:0x0343, B:168:0x0347, B:169:0x034f, B:171:0x0355, B:173:0x035d, B:174:0x0362, B:176:0x0366, B:178:0x037e, B:180:0x0388, B:182:0x038e, B:183:0x0392, B:185:0x039b, B:188:0x03a2, B:191:0x03a8, B:192:0x03ac, B:194:0x03b0, B:196:0x03cc, B:195:0x03c6, B:199:0x03d4, B:201:0x03da, B:203:0x03e0, B:204:0x03e2, B:207:0x03ec, B:208:0x03ee, B:214:0x03fe, B:216:0x0402, B:218:0x040d, B:219:0x0416, B:22:0x004d, B:25:0x0055, B:26:0x005c, B:28:0x0072, B:30:0x0078, B:32:0x007c, B:33:0x0081), top: B:256:0x004d, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [X.HaZ] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final HTZ A01(C36614HaP c36614HaP, HTZ htz, HTZ htz2, InterfaceC44483KxP interfaceC44483KxP, Map map) {
        J95 j95Abx;
        String str;
        List list;
        boolean z;
        int i;
        String str2;
        int iIntValue;
        InterfaceC44543KyP interfaceC44543KyPA00;
        Object objA02;
        Set set;
        HTZ htz3 = htz2;
        if ((htz.A00 & 1) == 0) {
            return htz;
        }
        if (htz2 != null && htz3.A08 == htz && (set = c36614HaP.A0B) != null) {
            C36615HaQ c36615HaQ = c36614HaP.A02;
            SparseArray sparseArray = c36615HaQ.A02;
            int i2 = htz3.A04;
            Set set2 = (Set) sparseArray.get(i2);
            if (set2 != null) {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (set.contains(it.next())) {
                    }
                }
                interfaceC44483KxP.A5H(set2);
                Map map2 = (Map) c36615HaQ.A00.get(i2);
                if (map2 != null) {
                    map.putAll(map2);
                    Iterator itA12 = AnonymousClass001.A12(map2);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        Object key = entryA13.getKey();
                        Object value = entryA13.getValue();
                        C24750yX.A0G(key, 0);
                        c36614HaP.A08.put(key, value);
                        if (!AbstractC36679HbS.A00(c36614HaP.A0A.get(key), value)) {
                            set.add(key);
                        }
                    }
                }
                return htz2;
            }
            AbstractC36971HgL.A02("BindEvaluator", "A previously bound node has a null variable dependency map");
        }
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        try {
            if (zBc3) {
                try {
                    String strA0D = htz.A0D();
                    if (strA0D != null) {
                        AbstractC40851qU.A01(AbstractC10760Rg.A0Z("Bloks Bind Subtree: ", strA0D));
                    }
                    String strA0Z = AbstractC10760Rg.A0Z("Bloks Bind Subtree: ", AbstractC36692Hbf.A02(htz));
                    C24750yX.A0G(strA0Z, 0);
                    C4Lt c4LtABL = AbstractC40851qU.A01.ABL(strA0Z);
                    InterfaceC44570Kyq interfaceC44570Kyq = htz.A01;
                    if (interfaceC44570Kyq != null && (j95Abx = interfaceC44570Kyq.Abx()) != null && (str = j95Abx.A01) != null) {
                        c4LtABL.A9T(str, "bloks_raw_stack_frame");
                    }
                    c4LtABL.flush();
                } catch (C43272Kc1 e) {
                    throw e;
                } catch (RuntimeException e2) {
                    JGA.A00(htz);
                    throw new C43272Kc1(e2);
                }
            }
            C36644Hat c36644Hat = new C36644Hat(AnonymousClass001.A0x());
            HashMap mapA0w = AnonymousClass001.A0w();
            HTZ htzA00 = htz;
            Object objA01 = HTZ.A01(htz, 135);
            if (objA01 != null) {
                if (objA01 instanceof List) {
                    list = (List) objA01;
                    z = true;
                } else {
                    InterfaceC44543KyP interfaceC44543KyPA002 = HY7.A00(htz, objA01, C24750yX.A07(135), 135);
                    if (interfaceC44543KyPA002 != null) {
                        C36624HaZ c36624HaZA00 = c36614HaP.A00(htz, c36644Hat, interfaceC44543KyPA002);
                        try {
                            Object objA012 = AbstractC36680HbT.A01(c36624HaZA00, C44871L9k.A01, interfaceC44543KyPA002, C0RG.A00);
                            list = objA012 != null ? (List) objA012 : C17700kr.A00;
                        } catch (C43276Kc6 e3) {
                            AbstractC36971HgL.A00(c36624HaZA00.A03, "BindEvaluator", "Exception evaluating onBind", e3);
                            list = C17700kr.A00;
                        }
                        z = false;
                    }
                }
                if (!list.isEmpty()) {
                    if (list.get(0) instanceof String) {
                        boolean z2 = z ? false : true;
                        if ((z2 || z) && list.size() % 2 == 1) {
                            AbstractC36971HgL.A02("BindEvaluator", AbstractC10760Rg.A0a("Encountered odd number of elements in interleaved binding array. Mode [", z ? "SPLIT_BIND" : "INTERLEAVED", ']'));
                        } else {
                            List list2 = htz.A0A;
                            if (list2 == null) {
                                list2 = C17700kr.A00;
                            }
                            int i3 = 0;
                            while (i3 < list.size()) {
                                if (z) {
                                    i = i3 + 1;
                                    Object obj = list.get(i3);
                                    if (obj instanceof String) {
                                        str2 = (String) obj;
                                        if (str2 != null) {
                                            iIntValue = AbstractC36527HXe.A00(str2);
                                        }
                                        z = true;
                                        interfaceC44543KyPA00 = HY7.A00(htzA00, list.get(i), AbstractC16250gj.A1H(135, Integer.valueOf(i)), iIntValue);
                                        if (interfaceC44543KyPA00 != null) {
                                            C36624HaZ c36624HaZA002 = c36614HaP.A00(htzA00, c36644Hat, interfaceC44543KyPA00);
                                            boolean zBc32 = AbstractC40851qU.A01.Bc3();
                                            if (zBc32) {
                                                AbstractC40851qU.A01(AbstractC10760Rg.A0V("evaluate:", iIntValue));
                                            }
                                            try {
                                                try {
                                                    c36624HaZA002 = AbstractC36680HbT.A01(c36624HaZA002, C44871L9k.A01, interfaceC44543KyPA00, C0RG.A00);
                                                    objA02 = c36624HaZA002;
                                                } catch (C43276Kc6 e4) {
                                                    AbstractC36971HgL.A00(c36624HaZA002.A03, "BindEvaluator", "Exception evaluating expression", e4);
                                                    objA02 = 0;
                                                }
                                                if (zBc32) {
                                                    AbstractC40851qU.A00();
                                                }
                                                if (objA02 != 0) {
                                                }
                                            } catch (Throwable th) {
                                                if (!zBc32) {
                                                    throw th;
                                                }
                                                AbstractC40851qU.A00();
                                                throw th;
                                            }
                                        }
                                        i3 = i + 1;
                                    } else {
                                        str2 = null;
                                    }
                                    C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
                                    iIntValue = ((Integer) obj).intValue();
                                    z = true;
                                    interfaceC44543KyPA00 = HY7.A00(htzA00, list.get(i), AbstractC16250gj.A1H(135, Integer.valueOf(i)), iIntValue);
                                    if (interfaceC44543KyPA00 != null) {
                                    }
                                    i3 = i + 1;
                                } else {
                                    z = false;
                                    if (z2) {
                                        i = i3 + 1;
                                        Object obj2 = list.get(i3);
                                        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                                        str2 = (String) obj2;
                                        iIntValue = AbstractC36527HXe.A00(str2);
                                        objA02 = list.get(i);
                                    } else {
                                        Object obj3 = list.get(i3);
                                        C24750yX.A0K(obj3, AbstractC44809L6o.A00(1));
                                        List list3 = (List) obj3;
                                        String strA00 = AbstractC36964HgE.A00(list3.get(0));
                                        String id = htzA00.getId();
                                        if (id == null || C24750yX.areEqual(strA00, id)) {
                                            Object obj4 = list3.get(1);
                                            C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.String");
                                            str2 = (String) obj4;
                                            iIntValue = AbstractC36527HXe.A00(str2);
                                            objA02 = list3.get(2);
                                            i = i3;
                                        } else {
                                            AbstractC36971HgL.A02("BindEvaluator", "Encountered binding targeted for a descendant ");
                                            i3++;
                                        }
                                    }
                                }
                                if (iIntValue < 32) {
                                    AbstractC36971HgL.A02("BindEvaluator", AbstractC93744aC.A0v("Encountered invalid minified key: %s, raw: %s for styleId: %s while unwrapping binding expression", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), str2, Integer.valueOf(htzA00.A05)}, 3)));
                                }
                                int[] iArrB6T = AbstractC36539HXs.A00().B6T(htzA00.A05);
                                C24750yX.A0C(iArrB6T);
                                int length = iArrB6T.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length) {
                                        int[] iArrBGb = AbstractC36539HXs.A00().BGb(htzA00.A05);
                                        C24750yX.A0C(iArrBGb);
                                        int length2 = iArrBGb.length;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= length2) {
                                                break;
                                            }
                                            if (iArrBGb[i5] == iIntValue) {
                                                objA02 = A02(c36614HaP, htzA00, objA02, list2, mapA0w);
                                                if (objA02 != 0) {
                                                    c36614HaP.A03.A01.put(objA02.A04, objA02);
                                                }
                                            } else {
                                                i5++;
                                            }
                                        }
                                    } else if (iArrB6T[i4] == iIntValue) {
                                        List list4 = (List) objA02;
                                        C24750yX.A0G(list2, 2);
                                        if (list4 == null) {
                                            list4 = C17700kr.A00;
                                        }
                                        ArrayList<HTZ> arrayListA0t = AnonymousClass001.A0t();
                                        Iterator it2 = list4.iterator();
                                        while (it2.hasNext()) {
                                            HTZ htzA02 = A02(c36614HaP, htzA00, it2.next(), list2, mapA0w);
                                            if (htzA02 != null) {
                                                arrayListA0t.add(htzA02);
                                            }
                                        }
                                        objA02 = arrayListA0t;
                                        for (HTZ htz4 : arrayListA0t) {
                                            C36615HaQ c36615HaQ2 = c36614HaP.A03;
                                            C24750yX.A0G(htz4, 0);
                                            c36615HaQ2.A01.put(htz4.A04, htz4);
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                                if (htzA00.A05 != 13688) {
                                    htzA00 = AbstractC36692Hbf.A00(htzA00, htz, objA02, iIntValue);
                                } else {
                                    c36614HaP.A05.add(new C36698Hbl(htzA00, objA02, iIntValue));
                                }
                                i3 = i + 1;
                            }
                        }
                    }
                }
            }
            boolean zA02 = AbstractC36540HXt.A02(htzA00);
            boolean zA1N = AnonymousClass001.A1N(htzA00.A00 & 2);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            int i6 = htzA00.A05;
            if (AbstractC33121bL.A0R(i6)) {
                AnonymousClass001.A1J(hashSetA0x, htzA00.A04);
            }
            int[] iArrBGb2 = AbstractC36539HXs.A00().BGb(i6);
            C24750yX.A0F(iArrBGb2);
            for (int i7 : iArrBGb2) {
                HTZ htzB0l = htzA00.B0l(i7);
                if (htzB0l != null) {
                    HTZ htzB0l2 = htz2 != null ? htz3.B0l(i7) : null;
                    HTZ htzA01 = A00.A01(c36614HaP, htzB0l, htzB0l2, c36644Hat, mapA0w);
                    zA02 |= AbstractC93744aC.A1X(htzA01, htzB0l2);
                    zA1N |= AnonymousClass001.A1N(htzA01.A00 & 2);
                    Set setEmptySet = htzA01.A03;
                    if (setEmptySet == null) {
                        setEmptySet = Collections.emptySet();
                    }
                    C24750yX.A0F(setEmptySet);
                    if (!setEmptySet.isEmpty()) {
                        hashSetA0x.addAll(setEmptySet);
                    }
                    htzA00 = AbstractC36692Hbf.A00(htzA00, htz, htzA01, i7);
                }
            }
            int[] iArrB6T2 = AbstractC36539HXs.A00().B6T(htzA00.A05);
            C24750yX.A0F(iArrB6T2);
            for (int i8 : iArrB6T2) {
                List listAeZ = htzA00.AeZ(i8);
                C24750yX.A0C(listAeZ);
                List listAeZ2 = htz2 != null ? htz3.AeZ(i8) : null;
                List listA0v = listAeZ;
                int i9 = 0;
                int iA05 = 0;
                for (Object obj5 : listAeZ) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    HTZ htz5 = (HTZ) obj5;
                    if (htz5 != null) {
                        HTZ htzA012 = AbstractC36692Hbf.A01(htz5, listAeZ2, i9);
                        HTZ htzA013 = A00.A01(c36614HaP, htz5, htzA012, c36644Hat, mapA0w);
                        zA02 |= AbstractC93744aC.A1X(htzA013, htzA012);
                        zA1N |= AnonymousClass001.A1N(htzA013.A00 & 2);
                        Set setEmptySet2 = htzA013.A03;
                        if (setEmptySet2 == null) {
                            setEmptySet2 = Collections.emptySet();
                        }
                        C24750yX.A0F(setEmptySet2);
                        if (!setEmptySet2.isEmpty()) {
                            hashSetA0x.addAll(setEmptySet2);
                        }
                        if (htzA013 != htz5 || htzA013.A05 == 16851) {
                            if (listA0v == listAeZ) {
                                listA0v = AnonymousClass001.A0v(listAeZ);
                            }
                            if (htzA013.A05 == 16851) {
                                List listA0J = htzA013.A0J();
                                int i11 = i9 + iA05;
                                listA0v.remove(i11);
                                C24750yX.A0F(listA0J);
                                listA0v.addAll(i11, listA0J);
                                iA05 += AbstractC22353AkE.A05(listA0J, 1);
                            } else {
                                listA0v.set(i9 + iA05, htzA013);
                            }
                        }
                    }
                    i9 = i10;
                }
                if (listA0v != listAeZ) {
                    htzA00 = AbstractC36692Hbf.A00(htzA00, htz, listA0v, i8);
                }
                if (htzA00 != htz) {
                    int i12 = htzA00.A00;
                    int i13 = i12 & (-3);
                    if (zA1N) {
                        i13 = i12 | 2;
                    }
                    htzA00.A00 = i13;
                    HashSet hashSet = hashSetA0x;
                    if (hashSetA0x.isEmpty()) {
                        hashSet = null;
                    }
                    htzA00.A03 = hashSet;
                }
            }
            if (zA02 || htz2 == null || htz3.A08 != htz) {
                htz3 = htzA00;
            }
            C36615HaQ c36615HaQ3 = c36614HaP.A03;
            C24750yX.A0G(htz3, 0);
            if (!mapA0w.isEmpty()) {
                c36615HaQ3.A00.put(htz3.A04, mapA0w);
            }
            Set set3 = c36644Hat.A00;
            Set setKeySet = mapA0w.keySet();
            C24750yX.A0C(setKeySet);
            set3.removeAll(setKeySet);
            c36615HaQ3.A02.put(htz3.A04, set3);
            interfaceC44483KxP.A5H(set3);
            map.putAll(mapA0w);
            return htz3;
        } finally {
            if (zBc3) {
                AbstractC40851qU.A00();
                if (htz.A0D() != null) {
                    AbstractC40851qU.A00();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HTZ A02(C36614HaP c36614HaP, HTZ htz, Object obj, List list, Map map) {
        JSH jshA00;
        HYD hydA01;
        HTZ htz2;
        C03R c03r;
        Object obj2;
        HTZ htz3;
        HYD hyd;
        HTZ htz4;
        C24750yX.A0G(list, 2);
        HTZ htzA00 = null;
        if (obj != null) {
            if (obj instanceof List) {
                List list2 = (List) obj;
                Object obj3 = list2.get(0);
                C06D.A02(obj3);
                C24750yX.A0C(obj3);
                Object obj4 = list2.get(1);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                Object obj5 = list2.get(2);
                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.String");
                jshA00 = JGB.A00(obj3, (String) obj5, list, (Map) obj4);
            } else if (obj instanceof JSH) {
                jshA00 = (JSH) obj;
            }
            if (jshA00 instanceof C39345InS) {
                int iIntValue = ((C39345InS) jshA00).A00.intValue();
                List listAeZ = htz.AeZ(143);
                C24750yX.A0C(listAeZ);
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
                    sbA0k.append(' ');
                    throw new IndexOutOfBoundsException(AnonymousClass001.A0b(sb, sbA0k));
                }
                obj2 = listAeZ.get(iIntValue);
            } else {
                if (jshA00 instanceof C39344InR) {
                    String str2 = ((C39344InR) jshA00).A00;
                    C24750yX.A0G(str2, 0);
                    C40748JQs c40748JQs = (C40748JQs) c36614HaP.A00.A05.get(str2);
                    if (c40748JQs != null) {
                        C40830JUh c40830JUh = c40748JQs.A00.A00.A00;
                        if (c40830JUh != null) {
                            htz2 = c40830JUh.A00;
                            hydA01 = HYD.A01(null, c40830JUh, null);
                        }
                    } else {
                        obj2 = c36614HaP.A00.A06.get(str2);
                        if (obj2 == null) {
                            return null;
                        }
                    }
                } else {
                    if (!(jshA00 instanceof C39346InT)) {
                        throw new C0zg();
                    }
                    hydA01 = ((C39346InT) jshA00).A00;
                    htz2 = hydA01.A02;
                }
                c03r = new C03R(htz2, hydA01);
                Object obj6 = c03r.first;
                C24750yX.A0C(obj6);
                htz3 = (HTZ) obj6;
                hyd = (HYD) c03r.second;
                C36601HaC c36601HaC = c36614HaP.A01;
                String str3 = jshA00.A00;
                int iA00 = c36601HaC.A00(htz, htz3, str3);
                LinkedList linkedList = new LinkedList(jshA00.A01);
                linkedList.add(Integer.valueOf(iA00));
                String strA00 = AbstractC36694Hbh.A00(C0RG.A01, linkedList);
                C24750yX.A0C(strA00);
                for (Map.Entry entry : jshA00.A02.entrySet()) {
                    String str4 = (String) entry.getKey();
                    Object value = entry.getValue();
                    String strA01 = AbstractC36694Hbh.A01(str4, strA00);
                    C24750yX.A0C(strA01);
                    c36614HaP.A08.put(strA01, value);
                    Set set = c36614HaP.A0B;
                    if (set != null && !AbstractC36679HbS.A00(c36614HaP.A0A.get(strA01), value)) {
                        set.add(strA01);
                    }
                    map.put(strA01, value);
                }
                htz4 = (HTZ) c36614HaP.A02.A01.get(iA00);
                if (htz4 == null && htz4.A08 == htz3) {
                    return htz4;
                }
                C24750yX.A0G(htz3, 1);
                htzA00 = AbstractC36696Hbj.A00(null, new C36697Hbk(c36601HaC, htz, str3, linkedList), htz3);
                C24750yX.A0C(htzA00);
                if (hyd != null) {
                    HYC hyc = hyd.A01;
                    C24750yX.A0B(hyc);
                    int i = hyd.A02.A04;
                    HYN hyn = c36614HaP.A00;
                    if (!hyn.A00.A04(i)) {
                        HYN hynA02 = hyn.A05(hyc.A06).A00(hyc.A00).A01(hyc.A03).A06(hyc.A07).A02(hyc.A04);
                        S1F s1f = hynA02.A00;
                        S1G s1g = new S1G(s1f.A01 + 1);
                        int[] iArr = s1f.A02;
                        long[] jArr = s1f.A03;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - (((i2 - length) ^ (-1)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr[(i2 << 3) + i4];
                                            s1g.A02[S1G.A01(s1g, i5)] = i5;
                                        }
                                        j >>= 8;
                                    }
                                    if (i3 != 8) {
                                        break;
                                    }
                                    if (i2 == length) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                        s1g.A05(i);
                        c36614HaP.A00 = new HYN(s1g, hynA02.A01, hynA02.A08, hynA02.A05, hynA02.A09, hynA02.A04, hynA02.A03, hynA02.A06, hynA02.A07, hynA02.A02);
                        c36614HaP.A06.add(hyc);
                    }
                    List list3 = htzA00.A0A;
                    C06D.A02(list3);
                    String strA002 = AbstractC36694Hbh.A00(C0RG.A00, list3);
                    C24750yX.A0C(strA002);
                    for (C36526HXd c36526HXd : hyc.A05) {
                        String strA012 = c36526HXd.A01;
                        C24750yX.A0C(strA012);
                        if (c36526HXd.A00.booleanValue()) {
                            strA012 = AbstractC36694Hbh.A01(strA012, strA002);
                        }
                        C24750yX.A0F(strA012);
                        C24750yX.A0G(strA012, 0);
                        if (!c36614HaP.A00.A09.containsKey(strA012)) {
                            String str5 = c36526HXd.A02;
                            C24750yX.A0C(str5);
                            InterfaceC44485KxR interfaceC44485KxR = (InterfaceC44485KxR) c36614HaP.A09.get(str5);
                            if (interfaceC44485KxR == null) {
                                throw AbstractC10760Rg.A06("Missing variable module with type: ", str5);
                            }
                            C36624HaZ c36624HaZA00 = c36614HaP.A00(htzA00, null, null);
                            Object obj7 = c36614HaP.A00.A02.get(str5);
                            Map map2 = c36526HXd.A03;
                            C24750yX.A0C(map2);
                            C36691Hbe c36691HbeD73 = interfaceC44485KxR.D73(c36624HaZA00, obj7, map2);
                            InterfaceC44484KxQ interfaceC44484KxQ = c36691HbeD73.A00;
                            Object obj8 = c36691HbeD73.A01;
                            Map map3 = c36614HaP.A00.A08;
                            C24750yX.A0B(map3);
                            if (!map3.containsKey(c36526HXd.A01)) {
                                c36614HaP.A00 = c36614HaP.A00.A03(C18O.A0x(c36526HXd.A01, c36526HXd));
                            }
                            HYN hynA07 = c36614HaP.A00.A07(C18O.A0x(strA012, interfaceC44484KxQ.At8()));
                            String str6 = c36526HXd.A02;
                            Map map4 = hynA07.A02;
                            if (obj8 != map4.get(str6)) {
                                HashMap map5 = new HashMap(map4);
                                map5.put(str6, obj8);
                                hynA07 = new HYN(hynA07.A00, hynA07.A01, hynA07.A08, hynA07.A05, hynA07.A09, hynA07.A04, hynA07.A03, hynA07.A06, hynA07.A07, map5);
                            }
                            c36614HaP.A00 = hynA07;
                            c36614HaP.A07.put(strA012, interfaceC44484KxQ);
                        }
                    }
                }
            }
            c03r = new C03R(obj2, null);
            Object obj62 = c03r.first;
            C24750yX.A0C(obj62);
            htz3 = (HTZ) obj62;
            hyd = (HYD) c03r.second;
            C36601HaC c36601HaC2 = c36614HaP.A01;
            String str32 = jshA00.A00;
            int iA002 = c36601HaC2.A00(htz, htz3, str32);
            LinkedList linkedList2 = new LinkedList(jshA00.A01);
            linkedList2.add(Integer.valueOf(iA002));
            String strA003 = AbstractC36694Hbh.A00(C0RG.A01, linkedList2);
            C24750yX.A0C(strA003);
            while (r16.hasNext()) {
            }
            htz4 = (HTZ) c36614HaP.A02.A01.get(iA002);
            if (htz4 == null) {
            }
            C24750yX.A0G(htz3, 1);
            htzA00 = AbstractC36696Hbj.A00(null, new C36697Hbk(c36601HaC2, htz, str32, linkedList2), htz3);
            C24750yX.A0C(htzA00);
            if (hyd != null) {
            }
        }
        return htzA00;
    }
}
