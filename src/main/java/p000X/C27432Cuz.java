package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Cuz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27432Cuz {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public final void A00(CLI cli) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(this.A00);
        if (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            entryA13.getKey();
            entryA13.getValue();
            throw AnonymousClass001.A0R("getHasInteractionEnded");
        }
        if (arrayListA0t.size() == 1) {
            arrayListA0t.get(0);
            return;
        }
        if (cli != null) {
            this.A00.get(cli);
        }
        Iterator it = arrayListA0t.iterator();
        if (it.hasNext()) {
            it.next();
            if (it.hasNext()) {
                throw AnonymousClass001.A0R("getInitTime");
            }
        }
    }
}
