package p000X;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.06A */
/* loaded from: classes.dex */
public class C06A<K, V> extends C0SJ<K, V> implements Map<K, V> {
    public C0CA A00;
    public C10210Os A01;
    public C09570Lm A02;

    public C06A(C0SJ c0sj) {
        super(0);
        A09(c0sj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0CA c0ca = this.A00;
        if (c0ca != null) {
            return c0ca;
        }
        C0CA c0ca2 = new AbstractSet<Map.Entry<K, V>>() { // from class: X.0CA
            public C0CA() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new C0CB(this.A00);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A00 = c0ca2;
        return c0ca2;
    }

    @Override // java.util.Map
    public Set keySet() {
        C10210Os c10210Os = this.A01;
        if (c10210Os != null) {
            return c10210Os;
        }
        Set<K> set = new Set<K>() { // from class: X.0Os
            @Override // java.util.Set, java.util.Collection
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Set)) {
                    return false;
                }
                Set set2 = (Set) obj;
                try {
                    if (size() == set2.size()) {
                        return containsAll(set2);
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.A00.containsKey(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(Collection collection) {
                C06A c06a = this.A00;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!c06a.containsKey(it.next())) {
                        return false;
                    }
                }
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public int hashCode() {
                C06A c06a = this.A00;
                int iA00 = 0;
                for (int size = c06a.size() - 1; size >= 0; size--) {
                    iA00 += AnonymousClass001.A00(c06a.A04(size));
                }
                return iA00;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                final C06A c06a = this.A00;
                return new AbstractC09690Md() { // from class: X.0Ot
                    {
                        super.A00 = this.A00.size();
                    }

                    @Override // p000X.AbstractC09690Md
                    public Object A00(int i) {
                        return this.A00.A04(i);
                    }

                    @Override // p000X.AbstractC09690Md
                    public void A01(int i) {
                        this.A00.A05(i);
                    }
                };
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                C06A c06a = this.A00;
                int iA02 = c06a.A02(obj);
                if (iA02 < 0) {
                    return false;
                }
                c06a.A05(iA02);
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(Collection collection) {
                C06A c06a = this.A00;
                int size = c06a.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    c06a.remove(it.next());
                }
                return size != c06a.size();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(Collection collection) {
                return this.A00.A0A(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.A00.size();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(Object obj) {
                throw AnonymousClass001.A0p();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection collection) {
                throw AnonymousClass001.A0p();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray(Object[] objArr) {
                int size = size();
                if (objArr.length < size) {
                    objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
                }
                for (int i = 0; i < size; i++) {
                    objArr[i] = this.A00.A04(i);
                }
                if (objArr.length > size) {
                    objArr[size] = null;
                }
                return objArr;
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                C06A c06a = this.A00;
                int size = c06a.size();
                Object[] objArr = new Object[size];
                for (int i = 0; i < size; i++) {
                    objArr[i] = c06a.A04(i);
                }
                return objArr;
            }
        };
        this.A01 = set;
        return set;
    }

    @Override // java.util.Map
    public Collection values() {
        C09570Lm c09570Lm = this.A02;
        if (c09570Lm != null) {
            return c09570Lm;
        }
        C09570Lm c09570Lm2 = new Collection<V>() { // from class: X.0Lm
            public C09570Lm() {
            }

            @Override // java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.A00.A03(obj) >= 0;
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return new AbstractC09690Md() { // from class: X.0QX
                    public C0QX() {
                        super.A00 = this.A00.size();
                    }

                    @Override // p000X.AbstractC09690Md
                    public Object A00(int i) {
                        return this.A00.A06(i);
                    }

                    @Override // p000X.AbstractC09690Md
                    public void A01(int i) {
                        this.A00.A05(i);
                    }
                };
            }

            @Override // java.util.Collection
            public boolean remove(Object obj) {
                C06A c06a = this.A00;
                int iA03 = c06a.A03(obj);
                if (iA03 < 0) {
                    return false;
                }
                c06a.A05(iA03);
                return true;
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection collection) {
                C06A c06a = this.A00;
                int size = c06a.size();
                int i = 0;
                boolean z = false;
                while (i < size) {
                    if (collection.contains(c06a.A06(i))) {
                        c06a.A05(i);
                        i--;
                        size--;
                        z = true;
                    }
                    i++;
                }
                return z;
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection collection) {
                C06A c06a = this.A00;
                int size = c06a.size();
                int i = 0;
                boolean z = false;
                while (i < size) {
                    if (!collection.contains(c06a.A06(i))) {
                        c06a.A05(i);
                        i--;
                        size--;
                        z = true;
                    }
                    i++;
                }
                return z;
            }

            @Override // java.util.Collection
            public int size() {
                return this.A00.size();
            }

            @Override // java.util.Collection
            public boolean add(Object obj) {
                throw AnonymousClass001.A0p();
            }

            @Override // java.util.Collection
            public boolean addAll(Collection collection) {
                throw AnonymousClass001.A0p();
            }

            @Override // java.util.Collection
            public boolean containsAll(Collection collection) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            }

            @Override // java.util.Collection
            public Object[] toArray(Object[] objArr) {
                int size = size();
                if (objArr.length < size) {
                    objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
                }
                for (int i = 0; i < size; i++) {
                    objArr[i] = this.A00.A06(i);
                }
                if (objArr.length > size) {
                    objArr[size] = null;
                }
                return objArr;
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                C06A c06a = this.A00;
                int size = c06a.size();
                Object[] objArr = new Object[size];
                for (int i = 0; i < size; i++) {
                    objArr[i] = c06a.A06(i);
                }
                return objArr;
            }
        };
        this.A02 = c09570Lm2;
        return c09570Lm2;
    }

    public boolean A0A(Collection collection) {
        int size = size();
        for (int i = size - 1; i >= 0; i--) {
            if (!collection.contains(A04(i))) {
                A05(i);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        A08(size() + map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public C06A() {
        super(0);
    }
}
