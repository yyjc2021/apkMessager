package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SRJ extends AbstractC58556TRv {
    public Map A00 = new HashMap(4);

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strValueOf = String.valueOf(entryA13.getKey());
            mapA0w.put(C18P.A0n(C18M.A00(401), strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 9)), entryA13.getValue());
        }
        return AbstractC58556TRv.A00(mapA0w, 0);
    }
}
