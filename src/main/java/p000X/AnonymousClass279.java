package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableEntry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.279 */
/* loaded from: classes2.dex */
public abstract class AnonymousClass279<K, V> extends C4EO<K, V> {
    public final Predicate A00;
    public final Map A01;

    public AnonymousClass279(Predicate unfiltered, Map predicate) {
        this.A01 = predicate;
        this.A00 = unfiltered;
    }

    @Override // p000X.C4EO
    public Collection A01() {
        Map map = this.A01;
        Predicate predicate = this.A00;
        C37m c37m = new C37m(this);
        c37m.A01 = map;
        c37m.A00 = predicate;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Map map = this.A01;
        if (map.containsKey(key)) {
            return this.A00.apply(new ImmutableEntry(key, map.get(key)));
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Object obj = this.A01.get(key);
        if (obj == null || !this.A00.apply(new ImmutableEntry(key, obj))) {
            return null;
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Preconditions.checkArgument(this.A00.apply(new ImmutableEntry(key, value)));
        return this.A01.put(key, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Preconditions.checkArgument(this.A00.apply(new ImmutableEntry(entryA13.getKey(), entryA13.getValue())));
        }
        this.A01.putAll(map);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        if (containsKey(key)) {
            return this.A01.remove(key);
        }
        return null;
    }
}
