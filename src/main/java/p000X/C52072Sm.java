package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2Sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52072Sm implements InterfaceC874245b {
    public final void A00() {
        Collection collectionValues;
        synchronized (C2Jy.A01) {
            Iterator it = C2Jy.A02.values().iterator();
            while (it.hasNext()) {
                Map map = (Map) ((C50422Jz) it.next()).A00.remove(this);
                if (map != null && (collectionValues = map.values()) != null) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                }
            }
        }
    }
}
