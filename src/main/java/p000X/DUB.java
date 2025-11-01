package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class DUB implements InterfaceC36354HPf {
    public final /* synthetic */ C104694vM A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ Map A03;

    public DUB(C104694vM c104694vM, List list, List list2, Map map) {
        this.A00 = c104694vM;
        this.A03 = map;
        this.A01 = list;
        this.A02 = list2;
    }

    @Override // p000X.InterfaceC36354HPf
    public void C4j(Throwable th) {
        Map mapA0E;
        C104694vM c104694vM = this.A00;
        MI9 mi9 = MI9.A09;
        List list = this.A01;
        if (th != null) {
            mapA0E = C18N.A10();
            AbstractC48715NMr.A02(th, mapA0E);
        } else {
            mapA0E = C05A.A0E();
        }
        c104694vM.A06(mi9, list, mapA0E);
    }

    @Override // p000X.InterfaceC36354HPf
    public void CYJ(List list, List list2) throws JSONException {
        if (list2 == null || list2.isEmpty()) {
            C104694vM c104694vM = this.A00;
            C104524v2 c104524v2 = c104694vM.A02;
            Map map = this.A03;
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                AbstractC157527aB.A01(c104524v2, C0RG.A0C, (Map) it.next());
            }
            List list3 = this.A01;
            c104694vM.A03.A06(null, list3, list, map);
            c104694vM.A06(MI9.A0P, list3, null);
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            String str = ((C31735Era) obj).A04;
            if (str != null && str.length() != 0) {
                arrayListA0t.add(obj);
            }
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            linkedHashMapA0s.put(((C31735Era) next).A04, next);
        }
        C104694vM c104694vM2 = this.A00;
        Map map2 = this.A03;
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA0s);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C104524v2 c104524v22 = c104694vM2.A02;
            Map mapA0E = (Map) map2.get(entryA13.getKey());
            if (mapA0E == null) {
                mapA0E = C05A.A0E();
            }
            AbstractC157527aB.A00(c104524v22, C0RG.A0C, mapA0E);
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayListA0t2.add(it3.next());
        }
        List list4 = this.A01;
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : list4) {
            if (!linkedHashMapA0s.containsKey(((C7TU) obj2).A06())) {
                arrayListA0t3.add(obj2);
            }
        }
        Iterator it4 = arrayListA0t3.iterator();
        while (it4.hasNext()) {
            C7TU c7tu = (C7TU) it4.next();
            C104524v2 c104524v23 = c104694vM2.A02;
            Map mapA0E2 = (Map) map2.get(c7tu.A06());
            if (mapA0E2 == null) {
                mapA0E2 = C05A.A0E();
            }
            AbstractC157527aB.A01(c104524v23, C0RG.A0C, mapA0E2);
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA102 = AnonymousClass001.A10(linkedHashMapA0s);
        while (itA102.hasNext()) {
            AnonymousClass001.A13(itA102).getValue();
        }
        Set setKeySet = linkedHashMapA10.keySet();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (Object obj3 : list4) {
            if (setKeySet.contains(((C7TU) obj3).A06())) {
                arrayListA0t4.add(obj3);
            }
        }
        if (arrayListA0t3.size() == this.A02.size() || arrayListA0t4.size() == list2.size()) {
            c104694vM2.A03.A06(null, list4, list, map2);
            c104694vM2.A06(MI9.A0P, list4, null);
            return;
        }
        if (!arrayListA0t4.isEmpty()) {
            c104694vM2.A03.A06(null, arrayListA0t4, list, map2);
        }
        c104694vM2.A03.A06(null, arrayListA0t3, list, map2);
        MI9 mi9 = MI9.A0N;
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        linkedHashMapA102.put(MJX.A07.value, "Server verification returned failed purchases");
        LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA102);
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        for (Object obj4 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            try {
                jSONObject.put(String.valueOf(i), obj4);
            } catch (JSONException e) {
                C18960nH.A0H("DcpLogger", "Failed writing Purchase Error to JSON", e);
            }
            i = i2;
        }
        linkedHashMapA103.put("purchase_errors", jSONObject.toString());
        linkedHashMapA04.putAll(linkedHashMapA103);
        c104694vM2.A06(mi9, list4, linkedHashMapA04);
    }
}
