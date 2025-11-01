package p000X;

import android.util.Log;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.4pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102104pj {
    public final Map A00 = new LinkedHashMap();

    public final void A00(C79D c79d) {
        C24750yX.A0G(c79d, 0);
        int i = c79d.A01;
        int i2 = c79d.A00;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        Object treeMap = map.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            map.put(numValueOf, treeMap);
        }
        AbstractMap abstractMap = (AbstractMap) treeMap;
        Integer numValueOf2 = Integer.valueOf(i2);
        if (abstractMap.containsKey(numValueOf2)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Overriding migration ");
            sbA0k.append(abstractMap.get(numValueOf2));
            Log.w("ROOM", AnonymousClass001.A0Z(c79d, " with ", sbA0k));
        }
        abstractMap.put(numValueOf2, c79d);
    }
}
