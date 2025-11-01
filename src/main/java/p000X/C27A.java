package p000X;

import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.27A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C27A<K, V> extends AnonymousClass279<K, V> {
    public final Set A00;

    public C27A(Predicate unfiltered, Map entryPredicate) {
        super(unfiltered, entryPredicate);
        this.A00 = C27C.A07(((AnonymousClass279) this).A00, entryPredicate.entrySet());
    }

    @Override // p000X.C4EO
    public Set A02() {
        return new C4HT<K, V>() { // from class: X.27G
            {
                super(this.A00);
            }

            @Override // p000X.C4HT, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                C27A c27a = this.A00;
                if (!c27a.containsKey(o)) {
                    return false;
                }
                ((AnonymousClass279) c27a).A01.remove(o);
                return true;
            }

            @Override // p000X.C4HQ, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                C27A c27a = this.A00;
                Map map = ((AnonymousClass279) c27a).A01;
                Predicate predicate = ((AnonymousClass279) c27a).A00;
                Iterator itA12 = AnonymousClass001.A12(map);
                boolean z = false;
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (predicate.apply(entryA13) && collection.contains(entryA13.getKey())) {
                        itA12.remove();
                        z = true;
                    }
                }
                return z;
            }

            @Override // p000X.C4HQ, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                C27A c27a = this.A00;
                Map map = ((AnonymousClass279) c27a).A01;
                Predicate predicate = ((AnonymousClass279) c27a).A00;
                Iterator itA12 = AnonymousClass001.A12(map);
                boolean z = false;
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (predicate.apply(entryA13) && !collection.contains(entryA13.getKey())) {
                        itA12.remove();
                        z = true;
                    }
                }
                return z;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] array) {
                Iterator<K> it = iterator();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                AbstractC29311Iu.A04(arrayListA0t, it);
                return arrayListA0t.toArray(array);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                Iterator<K> it = iterator();
                ArrayList arrayList = new ArrayList();
                AbstractC29311Iu.A04(arrayList, it);
                return arrayList.toArray();
            }
        };
    }

    @Override // p000X.C4EO
    public Set A03() {
        return new C27H(this);
    }
}
