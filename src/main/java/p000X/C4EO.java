package p000X;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.4EO, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4EO<K, V> extends AbstractMap<K, V> {
    public transient Collection A00;
    public transient Set A01;
    public transient Set A02;

    public Collection A01() {
        return new C122995qh(this);
    }

    public Set A02() {
        return new C4HT(this);
    }

    public abstract Set A03();

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A01;
        if (set != null) {
            return set;
        }
        Set setA03 = A03();
        this.A01 = setA03;
        return setA03;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.A02;
        if (set != null) {
            return set;
        }
        Set setA02 = A02();
        this.A02 = setA02;
        return setA02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.A00;
        if (collection != null) {
            return collection;
        }
        Collection collectionA01 = A01();
        this.A00 = collectionA01;
        return collectionA01;
    }
}
