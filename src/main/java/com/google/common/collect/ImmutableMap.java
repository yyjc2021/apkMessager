package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass272;
import p000X.C0RU;
import p000X.C142876mC;
import p000X.C18O;
import p000X.C1C4;
import p000X.C27C;
import p000X.C4GG;
import p000X.L76;

/* loaded from: classes2.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    public static final Map.Entry[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    public static final long serialVersionUID = 912559;
    public transient ImmutableSet entrySet;
    public transient ImmutableSet keySet;
    public transient ImmutableCollection values;

    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public final Object keys;
        public final Object values;

        public SerializedForm(ImmutableMap map) {
            Object[] objArr = new Object[map.size()];
            Object[] objArr2 = new Object[map.size()];
            C4GG it = map.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                objArr[i] = entryA13.getKey();
                objArr2[i] = entryA13.getValue();
                i++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public Builder A00(int size) {
            return new Builder(size);
        }

        public final Object readResolve() {
            Builder builderA00;
            Object obj = this.keys;
            if (obj instanceof ImmutableSet) {
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                ImmutableCollection immutableCollection2 = (ImmutableCollection) this.values;
                builderA00 = A00(immutableCollection.size());
                C4GG it = immutableCollection.iterator();
                C4GG it2 = immutableCollection2.iterator();
                while (it.hasNext()) {
                    builderA00.put(it.next(), it2.next());
                }
            } else {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) this.values;
                builderA00 = A00(objArr.length);
                for (int i = 0; i < objArr.length; i++) {
                    builderA00.put(objArr[i], objArr2[i]);
                }
            }
            return builderA00.buildOrThrow();
        }
    }

    public static Builder builder() {
        return C18O.A0O();
    }

    public static Builder builderWithExpectedSize(int expectedSize) {
        if (expectedSize >= 0) {
            return new Builder(expectedSize);
        }
        L76.A00(expectedSize, "expectedSize");
        throw C0RU.createAndThrow();
    }

    public static ImmutableMap copyOf(Map map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        Builder builder = new Builder(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        builder.putAll(setEntrySet);
        return builder.build();
    }

    /* renamed from: of */
    public static ImmutableMap m425of(Object k1, Object v1, Object k2, Object v2) {
        if (k1 == null || v1 == null) {
            L76.A01(k1, v1);
        }
        if (k2 == null || v2 == null) {
            L76.A01(k2, v2);
        }
        return RegularImmutableMap.A00(null, new Object[]{k1, v1, k2, v2}, 2);
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return values().contains(value);
    }

    public abstract ImmutableSet createEntrySet();

    public abstract ImmutableSet createKeySet();

    public abstract ImmutableCollection createValues();

    @Override // java.util.Map
    public ImmutableSet entrySet() {
        ImmutableSet immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public boolean equals(Object object) {
        return AnonymousClass272.A05(object, this);
    }

    @Override // java.util.Map
    public abstract Object get(Object key);

    @Override // java.util.Map
    public final Object getOrDefault(Object key, Object defaultValue) {
        Object obj = get(key);
        return obj != null ? obj : defaultValue;
    }

    @Override // java.util.Map
    public int hashCode() {
        return C27C.A00(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isPartialView();

    @Override // java.util.Map
    public ImmutableSet keySet() {
        ImmutableSet immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object k, Object v) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object o) {
        throw AnonymousClass001.A0p();
    }

    public String toString() {
        int size = size();
        if (size < 0) {
            L76.A00(size, "size");
            throw C0RU.createAndThrow();
        }
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public ImmutableCollection values() {
        ImmutableCollection immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public abstract Object writeReplace();

    public class Builder {
        public Object[] alternatingKeysAndValues;
        public C142876mC duplicateKey;
        public boolean entriesUsed;
        public int size;

        public Builder(int initialCapacity) {
            this.alternatingKeysAndValues = new Object[initialCapacity * 2];
            this.size = 0;
            this.entriesUsed = false;
        }

        public ImmutableMap build() {
            return buildOrThrow();
        }

        public ImmutableMap buildOrThrow() {
            C142876mC c142876mC = this.duplicateKey;
            if (c142876mC == null) {
                int i = this.size;
                Object[] objArr = this.alternatingKeysAndValues;
                this.entriesUsed = true;
                RegularImmutableMap regularImmutableMapA00 = RegularImmutableMap.A00(this, objArr, i);
                c142876mC = this.duplicateKey;
                if (c142876mC == null) {
                    return regularImmutableMapA00;
                }
            }
            throw c142876mC.A00();
        }

        public Builder put(Map.Entry entry) {
            put(entry.getKey(), entry.getValue());
            return this;
        }

        public Builder putAll(Iterable entries) {
            int size;
            Object[] objArr;
            int length;
            if ((entries instanceof Collection) && (size = (this.size + ((Collection) entries).size()) * 2) > (length = (objArr = this.alternatingKeysAndValues).length)) {
                this.alternatingKeysAndValues = Arrays.copyOf(objArr, C1C4.A00(length, size));
                this.entriesUsed = false;
            }
            Iterator it = entries.iterator();
            while (it.hasNext()) {
                put((Map.Entry) it.next());
            }
            return this;
        }

        public Builder() {
            this(4);
        }

        public Builder put(Object key, Object value) {
            int i = (this.size + 1) * 2;
            Object[] objArr = this.alternatingKeysAndValues;
            int length = objArr.length;
            if (i > length) {
                this.alternatingKeysAndValues = Arrays.copyOf(objArr, C1C4.A00(length, i));
                this.entriesUsed = false;
            }
            if (key == null || value == null) {
                L76.A01(key, value);
            }
            Object[] objArr2 = this.alternatingKeysAndValues;
            int i2 = this.size;
            int i3 = i2 * 2;
            objArr2[i3] = key;
            objArr2[i3 + 1] = value;
            this.size = i2 + 1;
            return this;
        }

        public Builder putAll(Map map) {
            putAll(map.entrySet());
            return this;
        }
    }

    /* renamed from: of */
    public static ImmutableMap m424of(Object k1, Object v1) {
        if (k1 == null || v1 == null) {
            L76.A01(k1, v1);
        }
        return RegularImmutableMap.A00(null, new Object[]{k1, v1}, 1);
    }

    /* renamed from: of */
    public static ImmutableMap m428of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4, Object k5, Object v5) {
        if (v1 != null) {
            if (v2 != null) {
                if (v5 != null) {
                    return RegularImmutableMap.A00(null, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5}, 5);
                }
                L76.A01(k5, v5);
            } else {
                L76.A01(k2, v2);
            }
        } else {
            L76.A01(k1, v1);
        }
        throw C0RU.createAndThrow();
    }

    /* renamed from: of */
    public static ImmutableMap m427of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3, Object k4, Object v4) {
        if (v1 != null) {
            if (v2 != null) {
                if (v3 != null) {
                    if (v4 != null) {
                        return RegularImmutableMap.A00(null, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4}, 4);
                    }
                    L76.A01(k4, v4);
                } else {
                    L76.A01(k3, v3);
                }
            } else {
                L76.A01(k2, v2);
            }
        } else {
            L76.A01(k1, v1);
        }
        throw C0RU.createAndThrow();
    }

    /* renamed from: of */
    public static ImmutableMap m426of(Object k1, Object v1, Object k2, Object v2, Object k3, Object v3) {
        if (k1 == null || v1 == null) {
            L76.A01(k1, v1);
        }
        if (k2 == null || v2 == null) {
            L76.A01(k2, v2);
        }
        if (k3 == null || v3 == null) {
            L76.A01(k3, v3);
        }
        return RegularImmutableMap.A00(null, new Object[]{k1, v1, k2, v2, k3, v3}, 3);
    }

    /* renamed from: of */
    public static ImmutableMap m423of() {
        return RegularImmutableMap.A03;
    }
}
