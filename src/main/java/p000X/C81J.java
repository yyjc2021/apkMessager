package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.81J */
/* loaded from: classes5.dex */
public abstract class C81J {
    public static final List A00(List list, List list2) {
        Object next;
        if (!list.isEmpty() && !list2.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = AbstractC16250gj.A1J(list).iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                String str = ((AbstractC187088rA) ((InterfaceC164647mX) list.get(iA00))).A0A;
                if (str != null) {
                    linkedHashMap.put(str, Integer.valueOf(iA00));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                String str2 = ((AbstractC187088rA) ((InterfaceC164647mX) it2.next())).A0A;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (linkedHashMap.get(next) != null) {
                    break;
                }
            }
            Number number = (Number) linkedHashMap.get(next);
            if (number != null) {
                return AbstractC12100Xa.A0p(list, number.intValue());
            }
        }
        return AbstractC12100Xa.A0m(list);
    }
}
