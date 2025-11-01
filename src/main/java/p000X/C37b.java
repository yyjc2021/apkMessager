package p000X;

import com.google.common.collect.MapMakerInternalMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.37b, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C37b<K, V> extends PO3<K, V> implements ConcurrentMap<K, V> {
    @Override // p000X.PO3
    public /* bridge */ /* synthetic */ Map A02() {
        if (this instanceof MapMakerInternalMap.AbstractSerializationProxy) {
            return ((MapMakerInternalMap.AbstractSerializationProxy) this).A00;
        }
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object key, Object value) {
        return ((MapMakerInternalMap.AbstractSerializationProxy) this).A00.putIfAbsent(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object key, Object value) {
        return ((MapMakerInternalMap.AbstractSerializationProxy) this).A00.remove(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object key, Object value) {
        return ((MapMakerInternalMap.AbstractSerializationProxy) this).A00.replace(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object key, Object oldValue, Object newValue) {
        return ((MapMakerInternalMap.AbstractSerializationProxy) this).A00.replace(key, oldValue, newValue);
    }
}
