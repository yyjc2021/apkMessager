package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import redex.C$StoreFenceHelper;

/* renamed from: X.RWq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55007RWq implements Collection<Object>, C0SI {
    public C51394OsQ A00;

    public C55007RWq() {
        C51394OsQ c51394OsQ = QBE.A00;
        C51394OsQ c51394OsQ2 = new C51394OsQ();
        long[] jArr = AbstractC42111su.A00;
        C51394OsQ.A03(c51394OsQ2, 6);
        this.A00 = c51394OsQ2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends Object> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.A00.A06();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.A05(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.A00.A05(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.A00.A01 == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        C51394OsQ c51394OsQ = this.A00;
        C51395OsR c51395OsR = new C51395OsR();
        ((AbstractC55024RXl) c51395OsR).A00 = c51394OsQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51395OsR.A00 = c51394OsQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51395OsR.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.A00.A09(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.A00.A09(collection);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super Object> predicate) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.A00.A0A(collection);
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.A01;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
