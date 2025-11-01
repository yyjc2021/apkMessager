package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.40p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C864340p implements Iterable {
    public final List A00 = new LinkedList();
    public final Map A01 = new HashMap();

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return Collections.unmodifiableList(this.A00).iterator();
    }

    public String toString() {
        return this.A00.toString();
    }
}
