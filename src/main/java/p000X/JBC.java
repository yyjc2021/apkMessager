package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class JBC {
    public abstract C56322fN A00();

    public abstract String A01();

    public final LinkedHashMap A02(CallerContext callerContext, String str, List list) {
        A0A(list);
        AbstractC90454Kb.A01(A00(), "service_cache_access", str, list, AbstractC76803hP.A0K(callerContext.A0G()));
        Map mapA04 = A04();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA04);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (list.contains(entryA13.getKey())) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA10);
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) itA10.next();
            linkedHashMapA102.put(entry.getKey(), C05A.A0A(((NGR) entry.getValue()).A02));
        }
        return linkedHashMapA102;
    }

    public final LinkedHashMap A03(CallerContext callerContext, String str, List list) {
        A0A(list);
        AbstractC90454Kb.A01(A00(), "service_cache_access", str, list, AbstractC76803hP.A0K(callerContext.A0G()));
        Map mapA04 = A04();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA04);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (list.contains(entryA13.getKey())) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA10);
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) itA10.next();
            Object key = entry.getKey();
            List list2 = ((NGR) entry.getValue()).A03;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list2) {
                if (C24750yX.areEqual(((NGJ) obj).A00, A01())) {
                    arrayListA0t.add(obj);
                }
            }
            linkedHashMapA102.put(key, arrayListA0t);
        }
        return linkedHashMapA102;
    }

    public abstract Map A04();

    public abstract C4D0 A05();

    public abstract void A06(CallerContext callerContext, OXM oxm, String str, List list, Map map);

    public final void A07(CallerContext callerContext, String str, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            Map mapA04 = A04();
            if (value == null) {
                mapA04.remove(strA0j);
                AbstractC42681u7.A02(null, null, new C43311Kcy(this, strA0j, null, 14), A05(), 3);
            } else {
                mapA04.put(strA0j, value);
                AbstractC42681u7.A02(null, null, new C43313Kd0(value, this, strA0j, null, 2), A05(), 3);
            }
        }
        AbstractC90454Kb.A01(A00(), "service_cache_write", str, AbstractC12100Xa.A0m(map.keySet()), AbstractC76803hP.A0K(callerContext.A0G()));
    }

    public abstract void A08(NGR ngr, String str);

    public abstract void A09(String str);

    public final synchronized void A0A(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            NGR ngr = (NGR) A04().get(strA0h);
            if (ngr != null && System.currentTimeMillis() - ngr.A00 > 86400000) {
                A04().remove(strA0h);
                AbstractC42681u7.A02(null, null, new C43311Kcy(this, strA0h, null, 15), A05(), 3);
                arrayListA0t.add(strA0h);
            }
        }
        if (!arrayListA0t.isEmpty()) {
            AbstractC90454Kb.A01(A00(), "service_cache_eviction", AbstractC76793hO.A00(162), arrayListA0t, null);
        }
    }
}
