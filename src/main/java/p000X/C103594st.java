package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4st */
/* loaded from: classes4.dex */
public final class C103594st<K, V> extends AbstractC51025Oij<K> {
    public final C4G6 A00;

    public C103594st(C4G6 multimap) {
        this.A00 = multimap;
    }

    @Override // p000X.AbstractC51025Oij
    public int A02() {
        return this.A00.AA8().size();
    }

    @Override // p000X.AbstractC51025Oij
    public Iterator A03() {
        throw new AssertionError(AbstractC50862Ofx.A00(10));
    }

    @Override // p000X.AbstractC51025Oij
    public Iterator A04() {
        return new POi(this, AnonymousClass001.A12(this.A00.AA8()));
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        Collection collection = (Collection) AnonymousClass272.A03(element, this.A00.AA8());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // p000X.AbstractC51025Oij, p000X.InterfaceC83833ut
    public Set AQI() {
        return this.A00.keySet();
    }

    @Override // p000X.AbstractC51025Oij, p000X.InterfaceC83833ut
    public int Cnu(Object element, int occurrences) {
        L76.A00(occurrences, "occurrences");
        if (occurrences == 0) {
            return AIk(element);
        }
        Collection collection = (Collection) AnonymousClass272.A03(element, this.A00.AA8());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (occurrences >= size) {
            collection.clear();
            return size;
        }
        Iterator it = collection.iterator();
        for (int i = 0; i < occurrences; i++) {
            it.next();
            it.remove();
        }
        return size;
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A00.clear();
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public boolean contains(Object element) {
        return this.A00.containsKey(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, p000X.InterfaceC83833ut
    public Iterator iterator() {
        return new C27J(this.A00.AS3().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        return this.A00.size();
    }
}
