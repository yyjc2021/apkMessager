package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.57l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084657l implements Iterable {
    public Map A00;

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.A00;
        return map == null ? Collections.emptyList().iterator() : map.values().iterator();
    }
}
