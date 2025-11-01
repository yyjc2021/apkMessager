package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC21040qy<K, V> implements Map<K, V>, C0SI {
    public abstract int A00();

    public abstract Collection A01();

    public abstract Set A02();

    public abstract Set A03();

    @Override // java.util.Map
    public abstract boolean containsKey(Object obj);

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (size() == map.size()) {
                    Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
                    if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
                        Iterator<Map.Entry<K, V>> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            if (entryA13 != null) {
                                Object key = entryA13.getKey();
                                Object value = entryA13.getValue();
                                Object obj2 = get(key);
                                if (!C24750yX.areEqual(value, obj2) || (obj2 == null && !containsKey(key))) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set setEntrySet = entrySet();
        if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(AnonymousClass001.A13(it).getValue(), obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return A02();
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return A03();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return A00();
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", "{", "}", entrySet(), new C24940yw(this, 2), -1);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return A01();
    }
}
