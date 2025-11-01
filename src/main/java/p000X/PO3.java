package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class PO3<K, V> extends C4IG implements Map<K, V> {
    public Map A02() {
        return this instanceof C51924PNv ? ((C51924PNv) this).A00 : ((C51923PNu) this).A00;
    }

    @Override // java.util.Map
    public void clear() {
        A02().clear();
    }

    public boolean containsKey(Object key) {
        return A02().containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return ((this instanceof C51924PNv) || (this instanceof C51923PNu)) ? AnonymousClass272.A04(value, this) : A02().containsValue(value);
    }

    public Set entrySet() {
        return A02().entrySet();
    }

    public boolean equals(Object object) {
        return object == this || A02().equals(object);
    }

    public Object get(Object key) {
        return A02().get(key);
    }

    public int hashCode() {
        return A02().hashCode();
    }

    public boolean isEmpty() {
        return A02().isEmpty();
    }

    public Set keySet() {
        return A02().keySet();
    }

    @Override // java.util.Map
    public Object put(Object key, Object value) {
        return A02().put(key, value);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        A02().putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object key) {
        return A02().remove(key);
    }

    public int size() {
        return A02().size();
    }

    @Override // java.util.Map
    public Collection values() {
        return A02().values();
    }
}
