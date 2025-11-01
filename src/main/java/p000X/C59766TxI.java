package p000X;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: X.TxI */
/* loaded from: classes11.dex */
public final class C59766TxI implements List<AbstractC58722TbZ>, C0SI {
    public final int A00;
    public final int A01;
    public final /* synthetic */ C59767TxJ A02;

    public C59766TxI(C59767TxJ c59767TxJ, int i, int i2) {
        this.A02 = c59767TxJ;
        this.A01 = i;
        this.A00 = i2;
    }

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
        return (obj instanceof AbstractC58722TbZ) && indexOf(obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.TbZ, java.lang.Object] */
    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ get(int i) {
        ?? A01 = this.A02.A02.A01(i + this.A01);
        C24750yX.A0K(A01, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return A01;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        int i;
        int i2;
        if (!(obj instanceof AbstractC58722TbZ) || (i = this.A01) > (i2 = this.A00)) {
            return -1;
        }
        while (!C24750yX.areEqual(this.A02.A02.A01(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i++;
        }
        return i - i;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        C59767TxJ c59767TxJ = this.A02;
        int i = this.A01;
        return new C59775TxS(c59767TxJ, i, i, this.A00);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        int i;
        int i2;
        if (!(obj instanceof AbstractC58722TbZ) || (i2 = this.A01) > (i = this.A00)) {
            return -1;
        }
        while (!C24750yX.areEqual(this.A02.A02.A01(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - i2;
    }

    @Override // java.util.List
    public ListIterator<AbstractC58722TbZ> listIterator(int i) {
        C59767TxJ c59767TxJ = this.A02;
        int i2 = this.A01;
        return new C59775TxS(c59767TxJ, i + i2, i2, this.A00);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ remove(int i) {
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
    public void replaceAll(UnaryOperator<AbstractC58722TbZ> unaryOperator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC58722TbZ set(int i, AbstractC58722TbZ abstractC58722TbZ) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00 - this.A01;
    }

    @Override // java.util.List
    public void sort(Comparator<? super AbstractC58722TbZ> comparator) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public List<AbstractC58722TbZ> subList(int i, int i2) {
        C59767TxJ c59767TxJ = this.A02;
        int i3 = this.A01;
        return new C59766TxI(c59767TxJ, i + i3, i3 + i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, AbstractC58722TbZ abstractC58722TbZ) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends AbstractC58722TbZ> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public ListIterator<AbstractC58722TbZ> listIterator() {
        C59767TxJ c59767TxJ = this.A02;
        int i = this.A01;
        return new C59775TxS(c59767TxJ, i, i, this.A00);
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
