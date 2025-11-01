package p000X;

import com.facebook.messaging.model.threads.ThreadGameData;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GHZ {
    public final C0M4 A00 = C271818c.A00(98422);

    public static String A00(Map map) {
        if (map == null || map.isEmpty()) {
            return "{}";
        }
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Object next = itA0v.next();
            ThreadGameData threadGameData = (ThreadGameData) map.get(next);
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c2l6A0v._nodeFactory);
            c2l6A0v._children.put(next, c2l6A0w);
            c2l6A0w.A0r("high_score_user", threadGameData.A01);
            c2l6A0w.A0n("high_score", threadGameData.A00);
        }
        return c2l6A0v.toString();
    }
}
