package p000X;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2Ed */
/* loaded from: classes2.dex */
public final class C49022Ed implements C46a {
    public final C0Js A00;
    public final Map A01 = new HashMap();
    public volatile C49072Ej A02;

    public C49022Ed(C0Js c0Js) {
        this.A00 = c0Js;
    }

    @Override // p000X.C46a
    public int Afn() {
        return -1;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        Map map = this.A01;
        synchronized (map) {
            C49072Ej c49072Ej = this.A02;
            Collection collection = (Collection) map.get(Integer.valueOf(i));
            if (collection != null && c49072Ej != null) {
                Map map2 = c49072Ej.A00;
                synchronized (map2) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        map2.remove((Long) it.next());
                    }
                }
            }
        }
    }
}
