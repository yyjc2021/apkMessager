package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44571xa {
    public Map A00 = new HashMap();
    public Map A01 = new HashMap();

    public static C44571xa A00(C44571xa c44571xa) {
        C44571xa c44571xa2 = new C44571xa();
        Map map = c44571xa.A00;
        if (!map.isEmpty()) {
            for (Object obj : map.keySet()) {
                c44571xa2.A00.put(obj, new ArrayList((Collection) map.get(obj)));
            }
            Map map2 = c44571xa.A01;
            for (Object obj2 : map2.keySet()) {
                c44571xa2.A01.put(obj2, new ArrayList((Collection) map2.get(obj2)));
            }
        }
        return c44571xa2;
    }

    @NeverInline
    public static void A01(Map map, Map map2, String str) {
        Collection<?> collection = (Collection) map2.get(str);
        List list = (List) map.remove(str);
        if (collection != null) {
            if (list == null) {
                return;
            } else {
                list.removeAll(collection);
            }
        } else if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        map.put(str, list);
    }
}
