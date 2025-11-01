package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.56j */
/* loaded from: classes4.dex */
public final class C1082556j {
    public C061504w A00;
    public InterfaceC163367kL A02;
    public L9J A03;
    public C1082656k A04 = new C1082656k();
    public C1082756l A01 = new C1082756l();

    public C1082556j() {
        List<AbstractC1518778s> list = AbstractC1082856m.A03;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        for (AbstractC1518778s abstractC1518778s : list) {
            arrayList.add(new C03R(abstractC1518778s.A01, abstractC1518778s.A02));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object obj = ((C03R) next).first;
            Object arrayList2 = linkedHashMap.get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(obj, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((C03R) it2.next()).second);
            }
            arrayList3.add(new C03R(key, AbstractC12100Xa.A0x(arrayList4)));
        }
        this.A00 = new C061504w(C05A.A08(arrayList3));
        this.A02 = new C1083056p();
        this.A03 = new C1083256r();
    }
}
