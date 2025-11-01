package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.09W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09W {
    public static final C09W A02 = new C09W(C18170lm.A00, C08540Fu.A00);
    public final Map A00;
    public final Set A01;

    public C09W(Set set, Map map) {
        C24750yX.A0G(set, 1);
        C24750yX.A0G(map, 3);
        this.A01 = set;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            linkedHashMap.put(entryA13.getKey(), entryA13.getValue());
        }
        this.A00 = linkedHashMap;
    }
}
