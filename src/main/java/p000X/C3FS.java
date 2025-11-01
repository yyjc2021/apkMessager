package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3FS, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3FS {
    public static final C061504w A00;

    static {
        Set set = C0Cj.A0u;
        Set setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0y(new String[]{"com.facebook.appmanager", "com.facebook.system", "com.facebook.services"}));
        HashMap mapA0w = AnonymousClass001.A0w();
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(setUnmodifiableSet);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            mapA0w.put(it.next(), setUnmodifiableSet2);
        }
        A00 = new C061504w(Collections.unmodifiableMap(mapA0w));
    }
}
