package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class SS5 extends SS7 {
    public transient SS4 A00;
    public transient C59778TxV A01;

    @Override // p000X.AbstractC59894TzS, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.A01.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.A00.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A01.size();
    }
}
