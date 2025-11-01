package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.OGm */
/* loaded from: classes9.dex */
public abstract class AbstractC50204OGm implements Map, Serializable {
    public static final Map.Entry[] A01 = new Map.Entry[0];
    public transient AbstractC46505MBw A00;

    @Override // java.util.Map
    /* renamed from: A04 */
    public final AbstractC46505MBw entrySet() {
        AbstractC46505MBw mBu = this.A00;
        if (mBu == null) {
            MBr mBr = (MBr) this;
            mBu = mBr.isEmpty() ? MBt.A05 : new MBu(mBr);
            this.A00 = mBu;
        }
        return mBu;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return ((MBr) this).A00.contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0012  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object get(Object obj) {
        int iBinarySearch;
        MBr mBr = (MBr) this;
        MBv mBv = mBr.A01;
        if (obj != null) {
            try {
                iBinarySearch = Collections.binarySearch(mBv.A01, obj, mBv.A02);
            } catch (ClassCastException unused) {
            }
            if (iBinarySearch < 0) {
                iBinarySearch = -1;
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return mBr.A00.get(iBinarySearch);
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return ((MBr) this).A01;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw AnonymousClass001.A0p();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw AbstractC10760Rg.A03("size cannot be negative but was: ", size);
        }
        StringBuilder sbA0l = AbstractC44815L6u.A0l(size);
        Iterator it = entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (!z) {
                AnonymousClass001.A1G(sbA0l);
            }
            AbstractC44815L6u.A1O(sbA0l, entryA13);
            z = false;
        }
        return AnonymousClass001.A0f(sbA0l);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return ((MBr) this).A00;
    }
}
