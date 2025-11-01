package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.20K */
/* loaded from: classes2.dex */
public final class C20K {
    public final Map A02 = Collections.synchronizedMap(new HashMap());
    public final Map A01 = new HashMap();
    public Set A00 = new HashSet();

    public final synchronized void A00(C20I c20i) {
        Set set = this.A00;
        set.remove(c20i);
        if (set.isEmpty()) {
            this.A01.clear();
            this.A02.clear();
        }
    }
}
