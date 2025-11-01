package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.JdJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41169JdJ {
    public static final Map A00 = Collections.synchronizedMap(C18N.A10());

    public static final void A00() {
        Map map = A00;
        C24750yX.A0D(map);
        synchronized (map) {
            Iterator itA12 = AnonymousClass001.A12(map);
            if (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                entryA13.getKey();
                entryA13.getValue();
                throw AnonymousClass001.A0R("onUpdate");
            }
        }
    }
}
