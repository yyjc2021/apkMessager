package p000X;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.common.collect.MapWithOrderedValues<K, V>] */
/* renamed from: X.Rco, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55224Rco<K, V> extends AbstractMap<K, V> {
    public final List A00;
    public final List A01;
    public final Map A02;
    public final Comparator A03;
    public final Map A04;

    public C55224Rco(Comparator comparator) {
        this.A03 = comparator;
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A00 = arrayListA0t;
        this.A04 = Collections.unmodifiableMap(mapA0w);
        this.A01 = Collections.unmodifiableList(arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00(Object obj) {
        Object obj2;
        List list = this.A00;
        Comparator comparator = this.A03;
        int iBinarySearch = Collections.binarySearch(list, obj, comparator);
        int i = iBinarySearch;
        if (iBinarySearch < 0) {
            i = 0;
            while (i < list.size()) {
                if (list.get(i) != obj) {
                    i++;
                }
            }
            return -1;
        }
        while (i < list.size()) {
            Object obj3 = list.get(i);
            if (comparator.compare(obj, obj3) != 0) {
                break;
            }
            if (obj == obj3) {
                break;
            }
            i++;
        }
        do {
            iBinarySearch--;
            if (iBinarySearch >= 0) {
                obj2 = list.get(iBinarySearch);
                if (comparator.compare(obj, obj2) == 0) {
                }
            }
            i = 0;
            while (i < list.size()) {
            }
            return -1;
        } while (obj != obj2);
        return iBinarySearch;
        return i;
    }

    private void A01(Object obj) {
        List list = this.A00;
        Comparator comparator = this.A03;
        int iBinarySearch = Collections.binarySearch(list, obj, comparator);
        if (iBinarySearch >= 0) {
            do {
                iBinarySearch++;
                if (iBinarySearch >= list.size()) {
                    break;
                }
            } while (comparator.compare(list.get(iBinarySearch - 1), list.get(iBinarySearch)) == 0);
        } else {
            iBinarySearch = -(iBinarySearch + 1);
        }
        list.add(iBinarySearch, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Map map = this.A02;
        for (Object obj : map.keySet().toArray()) {
            Object objRemove = map.remove(obj);
            if (objRemove != null) {
                int iA00 = A00(objRemove);
                if (iA00 < 0) {
                    throw AnonymousClass001.A0T("The collection is in an invalid state");
                }
                this.A00.remove(iA00);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.A02.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return this.A04.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.A02.get(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Map map;
        V v = get(obj);
        if (v == null) {
            A01(obj2);
        } else {
            if (this.A03.compare(v, obj2) != 0) {
                map = this.A02;
                int iA00 = A00(map.remove(obj));
                if (iA00 < 0) {
                    throw AnonymousClass001.A0T("The collection is in an invalid state");
                }
                this.A00.remove(iA00);
                A01(obj2);
                map.put(obj, obj2);
                return v;
            }
            int iA002 = A00(v);
            if (iA002 < 0) {
                throw AnonymousClass001.A0T("The collection is in an invalid state");
            }
            this.A00.set(iA002, obj2);
        }
        map = this.A02;
        map.put(obj, obj2);
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Object objRemove = this.A02.remove(obj);
        if (objRemove == null) {
            return null;
        }
        int iA00 = A00(objRemove);
        if (iA00 < 0) {
            throw AnonymousClass001.A0T("The collection is in an invalid state");
        }
        this.A00.remove(iA00);
        return objRemove;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A02.size();
    }
}
