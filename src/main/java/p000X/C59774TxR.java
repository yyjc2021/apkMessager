package p000X;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* renamed from: X.TxR */
/* loaded from: classes11.dex */
public final class C59774TxR implements ListIterator, C0SI {
    public int A00;
    public int A01;
    public int A02;
    public SnapshotStateList A03;

    private final void A00() {
        if (TUw.A00(this.A03) != this.A02) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        snapshotStateList.add(this.A00 + 1, obj);
        this.A01 = -1;
        this.A00++;
        this.A02 = TUw.A00(snapshotStateList);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A03.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A00 >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        A00();
        int i = this.A00 + 1;
        this.A01 = i;
        SnapshotStateList snapshotStateList = this.A03;
        TUw.A03(i, snapshotStateList.size());
        Object obj = snapshotStateList.get(i);
        this.A00 = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A00 + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        A00();
        int i = this.A00;
        SnapshotStateList snapshotStateList = this.A03;
        TUw.A03(i, snapshotStateList.size());
        int i2 = this.A00;
        this.A01 = i2;
        this.A00--;
        return snapshotStateList.get(i2);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.A00;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        A00();
        SnapshotStateList snapshotStateList = this.A03;
        snapshotStateList.remove(this.A01);
        this.A00--;
        this.A01 = -1;
        this.A02 = TUw.A00(snapshotStateList);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        A00();
        int i = this.A01;
        if (i < 0) {
            throw AnonymousClass001.A0P("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        }
        SnapshotStateList snapshotStateList = this.A03;
        snapshotStateList.set(i, obj);
        this.A02 = TUw.A00(snapshotStateList);
    }
}
