package p000X;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NEK {
    public static void A00(BTO bto, Integer num, Integer num2, String str, AbstractCollection abstractCollection) {
        abstractCollection.add(new C36550HYd(num, num2, str, bto.A02));
    }

    public ArrayList A01(BTR btr, BTR btr2) {
        Iterable iterableA07;
        AbstractMap abstractMap = (AbstractMap) btr.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(abstractMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C46080Lph c46080Lph = (C46080Lph) ((AbstractMap) btr2.A00).get(entryA13.getKey());
            C46080Lph c46080Lph2 = (C46080Lph) entryA13.getValue();
            if (c46080Lph != null) {
                boolean zAreEqual = C24750yX.areEqual(c46080Lph.A03, c46080Lph2.A03);
                boolean zAreEqual2 = C24750yX.areEqual(c46080Lph.A04, c46080Lph2.A04);
                if (zAreEqual) {
                    iterableA07 = C17700kr.A00;
                } else if (zAreEqual2) {
                    Map map = c46080Lph2.A06;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                        if (c46080Lph.A06.get(entryA132.getKey()) == null) {
                            BTO bto = (BTO) entryA132.getValue();
                            A00(bto, C0RG.A00, (Integer) bto.A00, bto.A01, arrayListA0t2);
                        }
                    }
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA0t2);
                    Map map2 = c46080Lph.A06;
                    Set setA02 = AbstractC061104s.A02(AbstractC12100Xa.A0x(map.keySet()), AbstractC12100Xa.A0x(map2.keySet()));
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    Iterator it = setA02.iterator();
                    while (it.hasNext()) {
                        BTO bto2 = (BTO) map2.get(it.next());
                        if (bto2 != null) {
                            A00(bto2, C0RG.A01, (Integer) bto2.A00, bto2.A01, arrayListA0t3);
                        }
                    }
                    arrayListA0g.addAll(arrayListA0t3);
                    iterableA07 = C24750yX.A07(new C46118Lqn(c46080Lph2.A00, c46080Lph2.A01, c46080Lph2.A02, c46080Lph2.A05, arrayListA0g));
                } else {
                    String str = c46080Lph2.A00;
                    String str2 = c46080Lph2.A01;
                    String str3 = c46080Lph2.A02;
                    String str4 = c46080Lph2.A05;
                    Map map3 = c46080Lph2.A06;
                    ArrayList arrayListA11 = ECH.A11(map3);
                    Iterator itA122 = AnonymousClass001.A12(map3);
                    while (itA122.hasNext()) {
                        Map.Entry entryA133 = AnonymousClass001.A13(itA122);
                        String str5 = ((BTO) entryA133.getValue()).A01;
                        A00((BTO) entryA133.getValue(), C0RG.A00, (Integer) ((BTO) entryA133.getValue()).A00, str5, arrayListA11);
                    }
                    C46118Lqn c46118Lqn = new C46118Lqn(str, str2, str3, str4, arrayListA11);
                    String str6 = c46080Lph.A00;
                    String str7 = c46080Lph.A01;
                    String str8 = c46080Lph.A02;
                    String str9 = c46080Lph.A05;
                    Map map4 = c46080Lph.A06;
                    ArrayList arrayListA112 = ECH.A11(map4);
                    Iterator itA123 = AnonymousClass001.A12(map4);
                    while (itA123.hasNext()) {
                        Map.Entry entryA134 = AnonymousClass001.A13(itA123);
                        String str10 = ((BTO) entryA134.getValue()).A01;
                        A00((BTO) entryA134.getValue(), C0RG.A01, (Integer) ((BTO) entryA134.getValue()).A00, str10, arrayListA112);
                    }
                    iterableA07 = AbstractC16250gj.A1H(c46118Lqn, new C46118Lqn(str6, str7, str8, str9, arrayListA112));
                }
            } else {
                String str11 = c46080Lph2.A00;
                String str12 = ((C46080Lph) entryA13.getValue()).A01;
                String str13 = ((C46080Lph) entryA13.getValue()).A02;
                String str14 = ((C46080Lph) entryA13.getValue()).A05;
                Collection<BTO> collectionValues = ((C46080Lph) entryA13.getValue()).A06.values();
                ArrayList arrayListA1S = AnonymousClass177.A1S(collectionValues);
                for (BTO bto3 : collectionValues) {
                    A00(bto3, C0RG.A00, (Integer) bto3.A00, bto3.A01, arrayListA1S);
                }
                iterableA07 = C24750yX.A07(new C46118Lqn(str11, str12, str13, str14, arrayListA1S));
            }
            AbstractC11850Vz.A05(iterableA07, arrayListA0t);
        }
        ArrayList arrayListA0g2 = AbstractC12100Xa.A0g(arrayListA0t);
        AbstractMap abstractMap2 = (AbstractMap) btr2.A00;
        Set setKeySet = abstractMap2.keySet();
        C24750yX.A0C(setKeySet);
        Set setA0x = AbstractC12100Xa.A0x(setKeySet);
        Set setKeySet2 = abstractMap.keySet();
        C24750yX.A0C(setKeySet2);
        Set setA022 = AbstractC061104s.A02(AbstractC12100Xa.A0x(setKeySet2), setA0x);
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        Iterator it2 = setA022.iterator();
        while (it2.hasNext()) {
            C46080Lph c46080Lph3 = (C46080Lph) abstractMap2.get(it2.next());
            if (c46080Lph3 != null) {
                String str15 = c46080Lph3.A00;
                String str16 = c46080Lph3.A01;
                String str17 = c46080Lph3.A02;
                String str18 = c46080Lph3.A05;
                Collection<BTO> collectionValues2 = c46080Lph3.A06.values();
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(collectionValues2);
                for (BTO bto4 : collectionValues2) {
                    A00(bto4, C0RG.A01, (Integer) bto4.A00, bto4.A01, arrayListA1S2);
                }
                arrayListA0t4.add(new C46118Lqn(str15, str16, str17, str18, arrayListA1S2));
            }
        }
        arrayListA0g2.addAll(arrayListA0t4);
        return arrayListA0g2;
    }
}
