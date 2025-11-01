package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.TEj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58418TEj {
    public final List A00;
    public final Map A01;

    public AbstractC58418TEj(Iterable iterable, Map map) {
        Map mapUnmodifiableMap;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(it.next());
        }
        this.A00 = Collections.unmodifiableList(AnonymousClass001.A0v(arrayListA0t));
        if (map == null) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.putAll(map);
            mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
        }
        this.A01 = mapUnmodifiableMap;
    }

    public String toString() {
        Map map = this.A01;
        String strA0k = map.isEmpty() ? "" : AbstractC10760Rg.A0k("(metadata: ", map.toString(), ")");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Schema<");
        List list = this.A00;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC93764aE.A17(it.next().toString(), ", ", sbA0k);
            }
            sbA0k.deleteCharAt(sbA0k.length() - 1);
            sbA0k.append(">");
        }
        return AnonymousClass001.A0e(strA0k, sbA0k);
    }
}
