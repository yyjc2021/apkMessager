package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MDA extends MDB {
    public final transient int A00;
    public final transient C50207OGp A01;
    public final transient Object[] A02;

    public MDA(C50207OGp c50207OGp, Object[] objArr, int i) {
        this.A01 = c50207OGp;
        this.A02 = objArr;
        this.A00 = i;
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50298OKt
    public final int A08(Object[] objArr) {
        return A09().A08(objArr);
    }

    @Override // p000X.MDB
    public final MD9 A0A() {
        return new MD6(this);
    }

    @Override // p000X.AbstractC50298OKt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.A01.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A09().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00;
    }
}
