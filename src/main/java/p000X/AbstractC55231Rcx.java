package p000X;

import com.google.common.collect.HashBiMap;
import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: X.Rcx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC55231Rcx<K, V, T> extends AbstractSet<T> {
    public final HashBiMap A00;

    public AbstractC55231Rcx(HashBiMap biMap) {
        this.A00 = biMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new RXL(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.A02;
    }
}
