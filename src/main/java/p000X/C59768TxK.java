package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.TxK */
/* loaded from: classes11.dex */
public final class C59768TxK<T> implements List<T>, C0KQ {
    public C59779TxW A00;

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.A00.A0E(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        C59779TxW c59779TxW = this.A00;
        return c59779TxW.A0D(c59779TxW.A00, collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.A00.A08();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.A0F(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        C59779TxW c59779TxW = this.A00;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c59779TxW.A0F(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public Object get(int i) {
        AbstractC58459THc.A00(this, i);
        return this.A00.A01[i];
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        C59779TxW c59779TxW = this.A00;
        Object[] objArr = c59779TxW.A01;
        int i = c59779TxW.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (AbstractC56224RyX.A1U(obj, objArr, i2)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.A00.A00 == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new TxP(this, 0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        C59779TxW c59779TxW = this.A00;
        Object[] objArr = c59779TxW.A01;
        for (int i = c59779TxW.A00 - 1; i >= 0; i--) {
            if (AbstractC56224RyX.A1U(obj, objArr, i)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return new TxP(this, i);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i) {
        AbstractC58459THc.A00(this, i);
        return this.A00.A06(i);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        C59779TxW c59779TxW = this.A00;
        if (collection.isEmpty()) {
            return false;
        }
        int i = c59779TxW.A00;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c59779TxW.A0G(it.next());
        }
        return i != c59779TxW.A00;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        C59779TxW c59779TxW = this.A00;
        int i = c59779TxW.A00;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(c59779TxW.A01[i2])) {
                c59779TxW.A06(i2);
            }
        }
        return i != c59779TxW.A00;
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        AbstractC58459THc.A00(this, i);
        Object[] objArr = this.A00.A01;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.A00;
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        AbstractC58459THc.A01(this, i, i2);
        C59769TxL c59769TxL = new C59769TxL();
        c59769TxL.A02 = this;
        c59769TxL.A01 = i;
        c59769TxL.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59769TxL;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        this.A00.A0A(i, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        return this.A00.A0D(i, collection);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new TxP(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.A00.A0G(obj);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
