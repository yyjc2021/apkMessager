package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.05P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05P {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Map A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public C05P(C05M c05m) {
        ?? arrayList;
        LinkedHashMap linkedHashMap;
        C24750yX.A0G(c05m, 1);
        ArrayList arrayList2 = c05m.A02;
        List list = arrayList2 == null ? C17700kr.A00 : arrayList2;
        ArrayList arrayList3 = c05m.A03;
        if (arrayList3 != null) {
            arrayList = new ArrayList(AnonymousClass177.A1Q(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                C24750yX.A0G(str, 1);
                arrayList.add(new C05Q(Long.class, str, 9));
            }
        } else {
            arrayList = C17700kr.A00;
        }
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayList, list);
        Iterator it2 = arrayListA0e.iterator();
        int i = 5;
        while (it2.hasNext()) {
            C0KS c0ks = (C0KS) it2.next();
            c0ks.A00 = i;
            i += c0ks.A01;
        }
        this.A01 = c05m.A00;
        this.A02 = c05m.A01;
        if (arrayListA0e.isEmpty()) {
            linkedHashMap = null;
        } else {
            int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0e, 10));
            linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
            Iterator it3 = arrayListA0e.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                linkedHashMap.put(((C0KS) next).A03, next);
            }
        }
        this.A04 = linkedHashMap;
        if ((linkedHashMap != null ? linkedHashMap.size() : 0) != (arrayList2 != null ? arrayList2.size() : 0) + (arrayList3 != null ? arrayList3.size() : 0)) {
            throw AnonymousClass001.A0L("Annotations and points with the same name are not allowed");
        }
        Map map = this.A04;
        int i2 = 5;
        if (map != null) {
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                i2 += ((C0KS) ((Map.Entry) it4.next()).getValue()).A01;
            }
        }
        this.A00 = i2;
        this.A03 = c05m.hashCode();
    }
}
