package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class HYO {
    public static final HYE A00(Map map) {
        C24750yX.A0G(map, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            linkedHashMap.put(entryA13.getKey(), new HY9(null, AnonymousClass001.A0i(entryA13), null, -1));
        }
        return new HYE(linkedHashMap);
    }
}
