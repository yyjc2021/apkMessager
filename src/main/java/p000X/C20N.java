package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.20N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20N implements C4I3 {
    public Map A00;

    public static final void A00(InterfaceC877046k interfaceC877046k, int i) {
        C2JQ c2jqA00;
        C61792r9 c61792r9 = new C61792r9(interfaceC877046k, 1);
        if (AnonymousClass050.defaultInstance.A0N) {
            c2jqA00 = C81873r0.A03.A00(new C50366OOc(interfaceC877046k, 48), c61792r9, i);
        } else {
            interfaceC877046k.AAO();
            c2jqA00 = C2JP.A00;
        }
        if (c2jqA00.A01 != 0) {
            AbstractC82113rT.A00(C1HA.A02, "StateReadTracking:runEffect", new C43993Koo(49, interfaceC877046k, c2jqA00), i);
        }
    }

    @Override // p000X.C4I3
    public void BuR() {
        AbstractC42311tU.A00();
        Map map = this.A00;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((InterfaceC877046k) it.next()).AO1();
            }
        }
        this.A00 = null;
    }

    @Override // p000X.C4I3
    public Runnable DI0(final C2IE c2ie, final List list) {
        return new Runnable() { // from class: X.2IF
            public static final String __redex_internal_original_name = "AttachDetachHandler$updateEffects$1";

            @Override // java.lang.Runnable
            public final void run() {
                LinkedHashMap linkedHashMap;
                C20N c20n = this.A00;
                int i = c2ie.A00;
                List list2 = list;
                AbstractC42311tU.A00();
                Map map = c20n.A00;
                if (map != null) {
                    if (list2 == null) {
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC877046k) it.next()).AO1();
                        }
                        linkedHashMap = null;
                    }
                    c20n.A00 = linkedHashMap;
                }
                if (list2 == null) {
                    return;
                }
                linkedHashMap = new LinkedHashMap();
                for (Object obj : list2) {
                    linkedHashMap.put(((InterfaceC877046k) obj).BLr(), obj);
                }
                Map map2 = c20n.A00;
                if (map2 == null || map2.isEmpty()) {
                    Iterator it2 = linkedHashMap.values().iterator();
                    while (it2.hasNext()) {
                        C20N.A00((InterfaceC877046k) it2.next(), i);
                    }
                } else {
                    Map map3 = c20n.A00;
                    if (map3 == null) {
                        return;
                    }
                    for (Map.Entry entry : map3.entrySet()) {
                        Object key = entry.getKey();
                        InterfaceC877046k interfaceC877046k = (InterfaceC877046k) entry.getValue();
                        if (!linkedHashMap.containsKey(key)) {
                            interfaceC877046k.AO1();
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        Object key2 = entry2.getKey();
                        InterfaceC877046k interfaceC877046k2 = (InterfaceC877046k) entry2.getValue();
                        InterfaceC877046k interfaceC877046k3 = (InterfaceC877046k) map3.get(key2);
                        if (interfaceC877046k3 != null) {
                            if (interfaceC877046k3.D93(interfaceC877046k2)) {
                                interfaceC877046k3.AO1();
                            } else if (!interfaceC877046k3.DK0()) {
                                entry2.setValue(interfaceC877046k3);
                            }
                        }
                        C20N.A00(interfaceC877046k2, i);
                    }
                }
                c20n.A00 = linkedHashMap;
            }
        };
    }
}
