package p000X;

import android.os.Handler;
import android.util.Pair;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.HfD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36903HfD {
    public static final Handler A07 = AnonymousClass001.A09();
    public final C36604HaF A00;
    public final HYP A01;
    public final C36738HcQ A02;
    public final Object A03;
    public final Map A04;
    public final Map A05;
    public final Set A06;

    public C36903HfD(C36604HaF c36604HaF, HYP hyp, C36738HcQ c36738HcQ) {
        C24750yX.A0G(c36604HaF, 3);
        this.A01 = hyp;
        this.A02 = c36738HcQ;
        this.A00 = c36604HaF;
        this.A03 = AnonymousClass001.A0S();
        this.A04 = C18N.A10();
        this.A06 = AbstractC165607oQ.A1B();
        this.A05 = C18N.A10();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x02d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A00(C36903HfD c36903HfD, C36624HaZ c36624HaZ, AbstractC36886Hev abstractC36886Hev, C37000Hgp c37000Hgp, Integer num) throws Exception {
        ArrayList arrayListA0t;
        Collection collectionA1T;
        Map mapA0E;
        LinkedHashMap linkedHashMapA10;
        Integer num2 = num;
        if (!(abstractC36886Hev instanceof AbstractC36891Hf0)) {
            if (!(abstractC36886Hev instanceof C39368Inp)) {
                throw C18N.A16();
            }
            num2 = C0RG.A0C;
            String str = (String) AbstractC36987Hgb.A00(c36624HaZ, c37000Hgp.A00, "appId");
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            AbstractC36971HgL.A00(c36624HaZ.A03, "BloksComponentQueryManager", AbstractC10760Rg.A0k("Network request failed for component query with app id ", str, ". To find the server-side error trace, open Opes and filter to buenopaths containing that app id."), ((C39368Inp) abstractC36886Hev).A02);
        }
        Set set = c37000Hgp.A06;
        if (set == null) {
            set = C18170lm.A00;
        }
        for (Object obj : set) {
            if (!c36903HfD.A06.contains(obj)) {
                Map map = c36903HfD.A05;
                Object objA1B = map.get(obj);
                if (objA1B == null) {
                    objA1B = AbstractC165607oQ.A1B();
                    map.put(obj, objA1B);
                }
                String str2 = c37000Hgp.A04;
                ((Set) objA1B).add(str2);
                c36903HfD.A04.put(str2, new C40927JYh(abstractC36886Hev, c37000Hgp));
                return C17700kr.A00;
            }
        }
        Set set2 = c36903HfD.A06;
        String str3 = c37000Hgp.A04;
        set2.add(str3);
        Map map2 = c36903HfD.A04;
        map2.remove(str3);
        Map mapA00 = AbstractC36904HfE.A00(abstractC36886Hev, num2);
        if (abstractC36886Hev instanceof C36890Hez) {
            Map map3 = c37000Hgp.A05;
            Map mapA0A = map3 != null ? C05A.A0A(map3) : C05A.A0E();
            Map map4 = ((C36890Hez) abstractC36886Hev).A00.A00;
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12(mapA0A);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                String str4 = (String) entry.getKey();
                C36914HfO c36914HfO = (C36914HfO) entry.getValue();
                Object obj2 = map4.get(str4);
                if (obj2 == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AnonymousClass000.A00(180));
                    sbA0k.append(str4);
                    sbA0k.append(" parseResult for target ");
                    sbA0k.append(c36914HfO.A00);
                    sbA0k.append(':');
                    AbstractC36971HgL.A02("BloksComponentQueryManager", AnonymousClass001.A0b(c36914HfO.A02, sbA0k));
                } else {
                    mapA0w.put(c36914HfO, obj2);
                }
            }
            if (c37000Hgp.A08) {
                arrayListA0t = AnonymousClass001.A0t();
                AnonymousClass001.A1J(arrayListA0t, HYY.A00.incrementAndGet());
            } else {
                arrayListA0t = null;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(mapA0w.size());
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itA10.next();
                HYD hyd = (HYD) entry2.getValue();
                C36914HfO c36914HfO2 = (C36914HfO) entry2.getKey();
                int i = c36914HfO2.A00;
                HTZ htz = hyd.A02;
                if (htz == null) {
                    C24750yX.A0F(htz);
                }
                HTZ htzA00 = AbstractC36696Hbj.A00(null, new C36900HfA(htz, arrayListA0t), htz);
                HYC hyc = hyd.A01;
                List list = hyc.A05;
                Map map5 = hyc.A06;
                List list2 = hyc.A02;
                List<C37000Hgp> list3 = hyc.A01;
                C24750yX.A0B(list3);
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list3, 10));
                for (C37000Hgp c37000Hgp2 : list3) {
                    C24750yX.A0F(htzA00);
                    C24750yX.A0F(c37000Hgp2);
                    C24750yX.A0I(htzA00, c37000Hgp2);
                    Map map6 = c37000Hgp2.A05;
                    if (map6 != null) {
                        linkedHashMapA10 = AbstractC36438HSt.A10(map6);
                        Iterator itA122 = AnonymousClass001.A12(map6);
                        while (itA122.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) itA122.next();
                            Object key = entry3.getKey();
                            HTZ htzA01 = AbstractC36967HgH.A01(htzA00, new C36941Hfr(((C36914HfO) entry3.getValue()).A01), 2);
                            if (htzA01 == null) {
                                throw new Exception(AbstractC10760Rg.A0Z("Failed to find async component container for ", c37000Hgp2.A04));
                            }
                            String id = htzA01.getId();
                            C24750yX.A0F(id);
                            int i2 = htzA01.A04;
                            List list4 = htzA01.A0A;
                            linkedHashMapA10.put(key, new C36914HfO(id, list4 != null ? AbstractC12100Xa.A0m(list4) : C17700kr.A00, i2));
                        }
                    } else {
                        linkedHashMapA10 = null;
                    }
                    arrayList.add(new C37000Hgp(c37000Hgp2.A00, c37000Hgp2.A03, c37000Hgp2.A02, c37000Hgp2.A01, c37000Hgp2.A04, linkedHashMapA10, c37000Hgp2.A06, c37000Hgp2.A07, c37000Hgp2.A08));
                }
                HYC hyc2 = new HYC(hyc.A00, list, list2, arrayList, hyc.A03, hyc.A04, map5, hyc.A07);
                C36915HfP c36915HfP = new C36915HfP(i);
                List listSingletonList = Collections.singletonList(htzA00);
                C24750yX.A0C(listSingletonList);
                Pair pair = new Pair(new C36911HfL(c36915HfP), new C36913HfN(c36915HfP, listSingletonList));
                Object obj3 = pair.first;
                C24750yX.A0B(obj3);
                Object obj4 = pair.second;
                C24750yX.A0B(obj4);
                C36916HfQ c36916HfQ = new C36916HfQ(new HYD(null, hyc2, htzA00, null), (InterfaceC44379Kvh) obj3, (AbstractC36908HfI) obj4);
                InterfaceC44543KyP interfaceC44543KyP = c37000Hgp.A02;
                if (interfaceC44543KyP != null) {
                    Object objA00 = AbstractC36681HbU.A00(AbstractC36765Hcv.A01(c36624HaZ, c36914HfO2.A02), C44871L9k.A01, interfaceC44543KyP);
                    if (objA00 == null) {
                        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        throw C0RU.createAndThrow();
                    }
                    mapA0E = (Map) objA00;
                    if (mapA0E == null) {
                        mapA0E = C05A.A0E();
                    }
                }
                ArrayList arrayList2 = new ArrayList(mapA0E.size());
                for (Map.Entry entry4 : mapA0E.entrySet()) {
                    String strA01 = (String) entry4.getKey();
                    if (arrayListA0t != null && !arrayListA0t.isEmpty()) {
                        String strA00 = AbstractC36694Hbh.A00(C0RG.A00, arrayListA0t);
                        C24750yX.A0C(strA00);
                        strA01 = AbstractC36694Hbh.A01(strA01, strA00);
                        C24750yX.A0C(strA01);
                    }
                    arrayList2.add(new C36905HfF(new C36815Hdj(strA01, entry4.getValue()), null));
                }
                String strA0Z = AbstractC10760Rg.A0Z("query_info_", str3);
                List list5 = c36914HfO2.A02;
                if (!list5.isEmpty()) {
                    String strA002 = AbstractC36694Hbh.A00(C0RG.A00, list5);
                    C24750yX.A0C(strA002);
                    strA0Z = AbstractC36694Hbh.A01(strA0Z, strA002);
                    C24750yX.A0C(strA0Z);
                }
                arrayListA0u.add(AbstractC12100Xa.A0f(new C36905HfF(new C36815Hdj(strA0Z, mapA00), c36916HfQ), arrayList2));
            }
            collectionA1T = AnonymousClass177.A1T(arrayListA0u);
        } else {
            collectionA1T = C24750yX.A07(new C36905HfF(new C36815Hdj(AbstractC10760Rg.A0Z("query_info_", str3), mapA00), null));
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(collectionA1T);
        Map map7 = c36903HfD.A05;
        Iterable iterable = (Iterable) map7.get(str3);
        Iterator it = (iterable != null ? AbstractC12100Xa.A0x(iterable) : C18170lm.A00).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C40927JYh c40927JYh = (C40927JYh) map2.get(strA0h);
            if (c40927JYh == null) {
                AbstractC36971HgL.A02("BloksComponentQueryManager", AbstractC10760Rg.A0k("Expected to find pending response for ", strA0h, " but found none."));
            } else {
                arrayListA0g.addAll(A00(c36903HfD, c36624HaZ, c40927JYh.A00, c40927JYh.A01, num2));
                map7.remove(str3);
            }
        }
        return AbstractC12100Xa.A0m(arrayListA0g);
    }
}
