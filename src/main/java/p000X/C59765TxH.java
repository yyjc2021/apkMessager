package p000X;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: X.TxH */
/* loaded from: classes11.dex */
public final class C59765TxH implements List<InterfaceC60059U5t>, C0SI {
    public final List A00 = new SnapshotStateList();

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC60059U5t) {
            return this.A00.contains(obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.A00.containsAll(collection);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.U5t, java.lang.Object] */
    @Override // java.util.List
    public /* bridge */ /* synthetic */ InterfaceC60059U5t get(int i) {
        return this.A00.get(i);
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC60059U5t) {
            return this.A00.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.A00.iterator();
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC60059U5t) {
            return this.A00.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<InterfaceC60059U5t> listIterator(int i) {
        return this.A00.listIterator(i);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ InterfaceC60059U5t remove(int i) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw AnonymousClass002.A0B();
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<InterfaceC60059U5t> unaryOperator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ InterfaceC60059U5t set(int i, InterfaceC60059U5t interfaceC60059U5t) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.size();
    }

    @Override // java.util.List
    public void sort(Comparator<? super InterfaceC60059U5t> comparator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public List<InterfaceC60059U5t> subList(int i, int i2) {
        return this.A00.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, InterfaceC60059U5t interfaceC60059U5t) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends InterfaceC60059U5t> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public ListIterator<InterfaceC60059U5t> listIterator() {
        return this.A00.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
