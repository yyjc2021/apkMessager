package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class QAI {
    public static void A00(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("check");
        }
    }
}
