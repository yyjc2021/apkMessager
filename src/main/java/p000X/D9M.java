package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class D9M {
    public static final BSQ A00(BFN bfn) {
        String strA0t = bfn.A0t(-1972524216);
        if (strA0t == null) {
            strA0t = "";
        }
        return new BSQ(strA0t, AbstractC22356AkH.A0r(bfn, -1691116533), "", AbstractC22356AkH.A0r(bfn, -1426285210), AbstractC22356AkH.A0r(bfn, -1431802398), 2);
    }

    public static final LinkedHashMap A01(C23591BEe c23591BEe) {
        List listA0x = c23591BEe != null ? AbstractC165607oQ.A0x(c23591BEe, C23589BEc.class, 1975729792, 1883435385) : C17700kr.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0x) {
            HT4 ht4 = (HT4) obj;
            if (ht4.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2015820196) != null && ht4.A0t(-1260855231) != null) {
                arrayListA0t.add(obj);
            }
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0t = ht4A0V.A0t(-1260855231);
            if (strA0t == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Enum enumA0h = ht4A0V.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2015820196);
            if (enumA0h == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linkedHashMapA0s.put(strA0t, enumA0h);
        }
        return linkedHashMapA0s;
    }

    public static final List A02(C23591BEe c23591BEe, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List listA0x = c23591BEe != null ? AbstractC165607oQ.A0x(c23591BEe, C23590BEd.class, 1403067169, 654076438) : C17700kr.A00;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : listA0x) {
            HT4 ht4 = (HT4) obj;
            if (ht4.A0t(-190336994) != null && ht4.A0h(CME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1167392863) != null) {
                arrayListA0t2.add(obj);
            }
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strValueOf = String.valueOf(ht4A0V.A0t(-190336994));
            String strA0t = ht4A0V.A0t(1173902159);
            CME cme = (CME) ht4A0V.A0h(CME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1167392863);
            if (cme == null) {
                throw AnonymousClass001.A0O();
            }
            arrayListA0t.add(new C23949BSm(cme, strValueOf, strA0t, z ? true : ht4A0V.getBooleanValue(-109284052)));
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }

    public static final List A03(BFP bfp) {
        if (bfp == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0c = bfp.A0c(-1691168226, BFO.class, -144601689);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            HT4 ht4 = (HT4) next;
            C24750yX.A0F(ht4);
            if (ht4.A0t(-1397078677) != null && ht4.A0t(-1972524216) != null && ht4.A0t(-1691116533) != null) {
                arrayListA0y.add(next);
            }
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it2 = arrayListA0y.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            String strA0t = ((HT4) next2).A0t(-1397078677);
            if (strA0t == null) {
                throw C18N.A0j();
            }
            ((List) AbstractC22361AkM.A0n(strA0t, linkedHashMapA10)).add(next2);
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(linkedHashMapA10.size());
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            List list = (List) entryA13.getValue();
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                C24750yX.A0F(ht4A0V);
                String strA0t2 = ht4A0V.A0t(-1972524216);
                if (strA0t2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String strA0t3 = ht4A0V.A0t(-1691116533);
                if (strA0t3 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String strA0t4 = ht4A0V.A0t(280353267);
                if (strA0t4 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String strA0t5 = ht4A0V.A0t(-1426285210);
                if (strA0t5 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String strA0t6 = ht4A0V.A0t(-1431802398);
                if (strA0t6 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                arrayListA1R.add(new BSQ(strA0t2, strA0t3, strA0t4, strA0t5, strA0t6, 2));
            }
            arrayListA0u.add(new BTR(strA0j, (List) arrayListA1R, 3));
        }
        return arrayListA0u;
    }
}
