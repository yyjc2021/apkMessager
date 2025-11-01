package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.TxV */
/* loaded from: classes11.dex */
public final class C59778TxV implements Map, Serializable {
    public static final C59778TxV A05;
    public transient int A00;
    public transient AbstractC59894TzS A01;
    public transient SS7 A02;
    public transient Object[] A03;
    public transient SS7 A04;

    static {
        C59778TxV c59778TxV = new C59778TxV();
        c59778TxV.A03 = new Object[0];
        c59778TxV.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c59778TxV;
    }

    public C59778TxV() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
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
        AbstractC59894TzS abstractC59894TzS = this.A01;
        AbstractC59894TzS abstractC59894TzS2 = abstractC59894TzS;
        if (abstractC59894TzS == null) {
            Object[] objArr = this.A03;
            int i = this.A00;
            SS0 ss0 = new SS0();
            ss0.A02 = objArr;
            ss0.A00 = 1;
            ss0.A01 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = ss0;
            abstractC59894TzS2 = ss0;
        }
        return abstractC59894TzS2.contains(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        SS7 ss7 = this.A02;
        if (ss7 != null) {
            return ss7;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        SS6 ss6 = new SS6();
        ss6.A01 = this;
        ss6.A02 = objArr;
        ss6.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ss6;
        return ss6;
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

    @Override // java.util.Map
    public final Object get(Object obj) {
        Object[] objArr = this.A03;
        int i = this.A00;
        if (obj == null || i != 1) {
            return null;
        }
        Object obj2 = objArr[0];
        obj2.getClass();
        if (!obj2.equals(obj)) {
            return null;
        }
        Object obj3 = objArr[1];
        obj3.getClass();
        return obj3;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        SS7 ss7 = this.A02;
        SS7 ss72 = ss7;
        if (ss7 == null) {
            Object[] objArr = this.A03;
            int i = this.A00;
            SS6 ss6 = new SS6();
            ss6.A01 = this;
            ss6.A02 = objArr;
            ss6.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = ss6;
            ss72 = ss6;
        }
        Iterator it = ss72.iterator();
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
    public final /* bridge */ /* synthetic */ Set keySet() {
        SS7 ss7 = this.A04;
        if (ss7 != null) {
            return ss7;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        SS0 ss0 = new SS0();
        ss0.A02 = objArr;
        ss0.A00 = 0;
        ss0.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SS5 ss5 = new SS5();
        ss5.A01 = this;
        ss5.A00 = ss0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = ss5;
        return ss5;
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

    @Override // java.util.Map
    public final int size() {
        return this.A00;
    }

    public final String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l((int) Math.min(size() * 8, 1073741824L));
        sbA0l.append('{');
        Iterator it = entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (!z) {
                AnonymousClass001.A1G(sbA0l);
            }
            sbA0l.append(entryA13.getKey());
            sbA0l.append('=');
            sbA0l.append(entryA13.getValue());
            z = false;
        }
        return AnonymousClass001.A0f(sbA0l);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        AbstractC59894TzS abstractC59894TzS = this.A01;
        if (abstractC59894TzS != null) {
            return abstractC59894TzS;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        SS0 ss0 = new SS0();
        ss0.A02 = objArr;
        ss0.A00 = 1;
        ss0.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = ss0;
        return ss0;
    }
}
