package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import p000X.AbstractC29311Iu;
import p000X.AbstractC40221pF;
import p000X.AbstractC44809L6o;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18M;
import p000X.C18N;
import p000X.C4GG;
import p000X.C4NA;
import p000X.C82683sW;
import p000X.L76;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class ImmutableSortedMap<K, V> extends ImmutableMap<K, V> implements NavigableMap<K, V> {
    public static final ImmutableSortedMap A03;
    public static final Comparator A04;
    public static final long serialVersionUID = 0;
    public transient ImmutableSortedMap A00;
    public final transient ImmutableList A01;
    public final transient RegularImmutableSortedSet A02;

    public class SerializedForm extends ImmutableMap.SerializedForm {
        public static final long serialVersionUID = 0;
        public Comparator comparator;

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public /* bridge */ /* synthetic */ ImmutableMap.Builder A00(int size) {
            return new C82683sW(this.comparator);
        }
    }

    static {
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        A04 = naturalOrdering;
        A03 = new ImmutableSortedMap(ImmutableList.m410of(), null, ImmutableSortedSet.A0C(naturalOrdering));
    }

    public ImmutableSortedMap(ImmutableList keySet, ImmutableSortedMap valueList, RegularImmutableSortedSet descendingMap) {
        this.A02 = descendingMap;
        this.A01 = keySet;
        this.A00 = valueList;
    }

    private ImmutableSortedMap A00(int fromIndex, int toIndex) {
        if (fromIndex == 0 && toIndex == size()) {
            return this;
        }
        if (fromIndex == toIndex) {
            return A04(comparator());
        }
        return new ImmutableSortedMap(this.A01.subList(fromIndex, toIndex), null, this.A02.A0a(fromIndex, toIndex));
    }

    public static ImmutableSortedMap A01(Object comparator, Object k1, Comparator v1) {
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        ImmutableList immutableListM411of = ImmutableList.m411of(comparator);
        Preconditions.checkNotNull(v1);
        return new ImmutableSortedMap(ImmutableList.m411of(k1), null, new RegularImmutableSortedSet(immutableListM411of, v1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.NavigableMap
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap subMap(Object fromKey, Object fromInclusive, boolean toKey, boolean toInclusive) {
        Preconditions.checkNotNull(fromKey);
        Preconditions.checkNotNull(fromInclusive);
        Preconditions.checkArgument(comparator().compare(fromKey, fromInclusive) <= 0, AbstractC44809L6o.A00(407), fromKey, fromInclusive);
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(fromInclusive);
        return A00(0, regularImmutableSortedSet.A0Y(fromInclusive, toInclusive)).tailMap(fromKey, toKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.NavigableMap
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap tailMap(Object fromKey, boolean inclusive) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(fromKey);
        return A00(regularImmutableSortedSet.A0Z(fromKey, inclusive), size());
    }

    public static ImmutableSortedMap A04(Comparator comparator) {
        if (NaturalOrdering.A02.equals(comparator)) {
            return A03;
        }
        return new ImmutableSortedMap(ImmutableList.m410of(), null, ImmutableSortedSet.A0C(comparator));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableSortedMap A05(Comparator comparator, Map map) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
                if (zEquals) {
                    if (map instanceof ImmutableSortedMap) {
                    }
                }
            } else if (comparator == A04) {
                zEquals = true;
                if (map instanceof ImmutableSortedMap) {
                    ImmutableSortedMap immutableSortedMap = (ImmutableSortedMap) map;
                    if (!immutableSortedMap.isPartialView()) {
                        return immutableSortedMap;
                    }
                }
            }
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        Map.Entry[] entryArr = ImmutableMap.EMPTY_ENTRY_ARRAY;
        boolean z = setEntrySet instanceof Collection;
        Collection collection = setEntrySet;
        if (!z) {
            Iterator<Map.Entry<K, V>> it = setEntrySet.iterator();
            Collection collectionA0t = AnonymousClass001.A0t();
            AbstractC29311Iu.A04(collectionA0t, it);
            collection = collectionA0t;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collection.toArray(entryArr);
        int length = entryArr2.length;
        if (length == 0) {
            return A04(comparator);
        }
        int i = 0;
        if (length == 1) {
            Map.Entry entry = entryArr2[0];
            entry.getClass();
            return A01(entry.getKey(), entry.getValue(), comparator);
        }
        Object[] objArr = new Object[length];
        Object[] objArr2 = new Object[length];
        if (zEquals) {
            do {
                Map.Entry entry2 = entryArr2[i];
                entry2.getClass();
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                L76.A01(key, value);
                objArr[i] = key;
                objArr2[i] = value;
                i++;
            } while (i < length);
        } else {
            Arrays.sort(entryArr2, 0, length, new C4NA(comparator, 4));
            Map.Entry entry3 = entryArr2[0];
            entry3.getClass();
            Object key2 = entry3.getKey();
            objArr[0] = key2;
            Object value2 = entry3.getValue();
            objArr2[0] = value2;
            L76.A01(objArr[0], value2);
            int i2 = 1;
            do {
                Map.Entry entry4 = entryArr2[i2 - 1];
                entry4.getClass();
                Map.Entry entry5 = entryArr2[i2];
                entry5.getClass();
                Object key3 = entry5.getKey();
                Object value3 = entry5.getValue();
                L76.A01(key3, value3);
                objArr[i2] = key3;
                objArr2[i2] = value3;
                if (!AnonymousClass001.A1N(comparator.compare(key2, key3))) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Multiple entries with same ");
                    sbA0k.append("key");
                    sbA0k.append(": ");
                    sbA0k.append(entry4);
                    throw AnonymousClass002.A05(entry5, " and ", sbA0k);
                }
                i2++;
                key2 = key3;
            } while (i2 < length);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        return new ImmutableSortedMap(ImmutableList.asImmutableList(objArr2), null, new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArr), comparator));
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException(C18M.A00(66));
    }

    @Override // java.util.NavigableMap
    public Map.Entry ceilingEntry(Object key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object key) {
        Map.Entry entryCeilingEntry = ceilingEntry(key);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return this.A02.comparator();
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return isEmpty() ? RegularImmutableSet.A05 : new C1EntrySet();
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        throw new AssertionError(AbstractC50862Ofx.A00(10));
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableCollection createValues() {
        throw new AssertionError(AbstractC50862Ofx.A00(10));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet descendingKeySet() {
        return this.A02.descendingSet();
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        ImmutableSortedMap immutableSortedMap = this.A00;
        if (immutableSortedMap != null) {
            return immutableSortedMap;
        }
        if (isEmpty()) {
            return A04(AbstractC40221pF.A00(comparator()).A03());
        }
        return new ImmutableSortedMap(this.A01.reverse(), this, (RegularImmutableSortedSet) this.A02.descendingSet());
    }

    @Override // java.util.NavigableMap
    public Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) C18N.A0p(entrySet().asList());
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return this.A02.first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry floorEntry(Object key) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(key);
        return A00(0, regularImmutableSortedSet.A0Y(key, true)).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object key) {
        Map.Entry entryFloorEntry = floorEntry(key);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object key) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        int i = -1;
        if (key != null) {
            try {
                int iBinarySearch = Collections.binarySearch(regularImmutableSortedSet.A00, key, regularImmutableSortedSet.A01);
                if (iBinarySearch >= 0) {
                    i = iBinarySearch;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (i == -1) {
            return null;
        }
        return this.A01.get(i);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap headMap(Object toKey) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(toKey);
        return A00(0, regularImmutableSortedSet.A0Y(toKey, false));
    }

    @Override // java.util.NavigableMap
    public Map.Entry higherEntry(Object key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object key) {
        Map.Entry entryHigherEntry = higherEntry(key);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return this.A02.A0I() || this.A01.A0I();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ ImmutableSet keySet() {
        return this.A02;
    }

    @Override // java.util.NavigableMap
    public Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return this.A02.last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry lowerEntry(Object key) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(key);
        return A00(0, regularImmutableSortedSet.A0Y(key, false)).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object key) {
        Map.Entry entryLowerEntry = lowerEntry(key);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet navigableKeySet() {
        return this.A02;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public int size() {
        return this.A01.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap tailMap(Object fromKey) {
        return tailMap(fromKey, true);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableCollection values() {
        return this.A01;
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        SerializedForm serializedForm = new SerializedForm(this);
        serializedForm.comparator = comparator();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }

    /* renamed from: com.google.common.collect.ImmutableSortedMap$1EntrySet, reason: invalid class name */
    /* loaded from: classes4.dex */
    public class C1EntrySet extends ImmutableMapEntrySet<K, V> {
        public C1EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableSet
        public ImmutableList A0K() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.List
                /* renamed from: A00, reason: merged with bridge method [inline-methods] */
                public AbstractMap.SimpleImmutableEntry get(int index) {
                    ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.this;
                    ImmutableSortedMap immutableSortedMap2 = ImmutableSortedMap.A03;
                    return new AbstractMap.SimpleImmutableEntry(immutableSortedMap.A02.A00.get(index), ImmutableSortedMap.this.A01.get(index));
                }

                @Override // com.google.common.collect.ImmutableCollection
                public boolean A0I() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return ImmutableSortedMap.this.size();
                }

                @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
                public Object writeReplace() {
                    return super.writeReplace();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return asList().iterator();
        }

        @Override // com.google.common.collect.ImmutableMapEntrySet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public C4GG iterator() {
            return asList().iterator();
        }
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object toKey, boolean inclusive) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.A02;
        Preconditions.checkNotNull(toKey);
        return A00(0, regularImmutableSortedSet.A0Y(toKey, inclusive));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return this.A02;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap subMap(Object fromKey, Object toKey) {
        return subMap(fromKey, toKey, true, false);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return this.A01;
    }
}
