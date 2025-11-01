package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.OGn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50205OGn implements Map, Serializable {
    public static final C50205OGn A05;
    public transient int A00;
    public transient AbstractC50296OKr A01;
    public transient MCu A02;
    public transient Object[] A03;
    public transient MCu A04;

    static {
        C50205OGn c50205OGn = new C50205OGn();
        c50205OGn.A03 = new Object[0];
        c50205OGn.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c50205OGn;
    }

    public C50205OGn() {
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
        AbstractC50296OKr abstractC50296OKr = this.A01;
        AbstractC50296OKr abstractC50296OKr2 = abstractC50296OKr;
        if (abstractC50296OKr == null) {
            Object[] objArr = this.A03;
            int i = this.A00;
            C46514MCv c46514MCv = new C46514MCv();
            c46514MCv.A02 = objArr;
            c46514MCv.A00 = 1;
            c46514MCv.A01 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c46514MCv;
            abstractC50296OKr2 = c46514MCv;
        }
        return abstractC50296OKr2.contains(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        MCu mCu = this.A02;
        if (mCu != null) {
            return mCu;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        MD1 md1 = new MD1();
        md1.A01 = this;
        md1.A02 = objArr;
        md1.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = md1;
        return md1;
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
        if (obj != null && i == 1 && AbstractC44810L6p.A0f(objArr, 0).equals(obj)) {
            return AbstractC44810L6p.A0f(objArr, 1);
        }
        return null;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        MCu mCu = this.A02;
        MCu mCu2 = mCu;
        if (mCu == null) {
            Object[] objArr = this.A03;
            int i = this.A00;
            MD1 md1 = new MD1();
            md1.A01 = this;
            md1.A02 = objArr;
            md1.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = md1;
            mCu2 = md1;
        }
        Iterator it = mCu2.iterator();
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
        MCu mCu = this.A04;
        if (mCu != null) {
            return mCu;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        C46514MCv c46514MCv = new C46514MCv();
        c46514MCv.A02 = objArr;
        c46514MCv.A00 = 0;
        c46514MCv.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MD0 md0 = new MD0();
        md0.A01 = this;
        md0.A00 = c46514MCv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = md0;
        return md0;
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
        StringBuilder sbA0l = AbstractC44815L6u.A0l(size());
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
    public final /* bridge */ /* synthetic */ Collection values() {
        AbstractC50296OKr abstractC50296OKr = this.A01;
        if (abstractC50296OKr != null) {
            return abstractC50296OKr;
        }
        Object[] objArr = this.A03;
        int i = this.A00;
        C46514MCv c46514MCv = new C46514MCv();
        c46514MCv.A02 = objArr;
        c46514MCv.A00 = 1;
        c46514MCv.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c46514MCv;
        return c46514MCv;
    }
}
