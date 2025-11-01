package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.37m, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37m<K, V> extends C122995qh<K, V> {
    public Predicate A00;
    public Map A01;

    @Override // p000X.C122995qh, java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        Iterator itA12 = AnonymousClass001.A12(this.A01);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (this.A00.apply(entryA13) && Objects.equal(entryA13.getValue(), o)) {
                itA12.remove();
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C122995qh, java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator itA12 = AnonymousClass001.A12(this.A01);
        boolean z = false;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (this.A00.apply(entryA13) && collection.contains(entryA13.getValue())) {
                itA12.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // p000X.C122995qh, java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        Iterator itA12 = AnonymousClass001.A12(this.A01);
        boolean z = false;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (this.A00.apply(entryA13) && !collection.contains(entryA13.getValue())) {
                itA12.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] array) {
        Iterator<V> it = iterator();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC29311Iu.A04(arrayListA0t, it);
        return arrayListA0t.toArray(array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        Iterator<V> it = iterator();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC29311Iu.A04(arrayListA0t, it);
        return arrayListA0t.toArray();
    }
}
