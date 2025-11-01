package p000X;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34951f2 {
    public Integer A00;
    public final C34941f0 A01;
    public final String A02;
    public final Map A03;
    public final Set A04;
    public final Set A05;

    public C34951f2(C34941f0 c34941f0, String str, Map map, Set set) {
        Set setUnmodifiableSet = Collections.unmodifiableSet(set);
        this.A04 = setUnmodifiableSet;
        map = map == null ? Collections.emptyMap() : map;
        this.A03 = map;
        this.A02 = str;
        this.A01 = c34941f0 == null ? C34941f0.A00 : c34941f0;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("zaa");
        }
        this.A05 = Collections.unmodifiableSet(hashSet);
    }
}
