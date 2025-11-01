package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.TxM */
/* loaded from: classes11.dex */
public final class C59770TxM<T> implements List<T>, C0KQ {
    public int A00;
    public int A01;
    public int A02;
    public SnapshotStateList A03;

    private final void A00() {
        if (TUw.A00(this.A03) != this.A02) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        snapshotStateList.add(this.A00 + size(), obj);
        this.A01 = size() + 1;
        this.A02 = TUw.A00(snapshotStateList);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            A00();
            SnapshotStateList snapshotStateList = this.A03;
            int i = this.A00;
            snapshotStateList.A00(i, size() + i);
            this.A01 = 0;
            this.A02 = TUw.A00(snapshotStateList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        if (collection == null || !collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.List
    public Object get(int i) {
        A00();
        TUw.A03(i, size());
        return this.A03.get(this.A00 + i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        A00();
        int i = this.A00;
        Iterator<T> it = AbstractC066207a.A09(i, size() + i).iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            if (C24750yX.areEqual(obj, this.A03.get(iA00))) {
                return iA00 - i;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        A00();
        int i = this.A00;
        int size = i + size();
        do {
            size--;
            if (size < i) {
                return -1;
            }
        } while (!C24750yX.areEqual(obj, this.A03.get(size)));
        return size - i;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        A00();
        C0CN c0cn = new C0CN();
        c0cn.element = i - 1;
        return new C59773TxQ(this, c0cn);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i) {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        Object objRemove = snapshotStateList.remove(this.A00 + i);
        this.A01 = size() - 1;
        this.A02 = TUw.A00(snapshotStateList);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        boolean z;
        Iterator it = collection.iterator();
        while (true) {
            while (it.hasNext()) {
                z = remove(it.next()) || z;
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA1E;
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        int i2 = this.A00;
        int size = size() + i2;
        int size2 = snapshotStateList.size();
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(snapshotStateList);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            C59925Tzy c59925TzyACo = interfaceC60213UDv.ACo();
            c59925TzyACo.subList(i2, size).retainAll(collection);
            InterfaceC60213UDv interfaceC60213UDvA0Q = c59925TzyACo.A0Q();
            if (C24750yX.areEqual(interfaceC60213UDvA0Q, interfaceC60213UDv)) {
                break;
            }
            AbstractC57288SkM abstractC57288SkM = snapshotStateList.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA1E = AbstractC56226RyZ.A1E(interfaceC60213UDvA0Q, snapshotA00, snapshotStateList, abstractC57288SkM, i);
            }
            TWG.A0G(snapshotA00, snapshotStateList);
        } while (!zA1E);
        int size3 = size2 - snapshotStateList.size();
        if (size3 <= 0) {
            return false;
        }
        this.A02 = TUw.A00(snapshotStateList);
        this.A01 = size() - size3;
        return true;
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        TUw.A03(i, size());
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        Object obj2 = snapshotStateList.set(i + this.A00, obj);
        this.A02 = TUw.A00(snapshotStateList);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A01;
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > size()) {
            throw AnonymousClass001.A0L("fromIndex or toIndex are out of bounds");
        }
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        int i3 = this.A00;
        int i4 = i + i3;
        C59770TxM c59770TxM = new C59770TxM();
        c59770TxM.A03 = snapshotStateList;
        c59770TxM.A00 = i4;
        c59770TxM.A02 = TUw.A00(snapshotStateList);
        c59770TxM.A01 = (i2 + i3) - i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59770TxM;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        snapshotStateList.add(this.A00 + i, obj);
        this.A01 = size() + 1;
        this.A02 = TUw.A00(snapshotStateList);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        boolean zAddAll = snapshotStateList.addAll(i + this.A00, collection);
        if (zAddAll) {
            this.A01 = AbstractC56224RyX.A0D(collection, size());
            this.A02 = TUw.A00(snapshotStateList);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
