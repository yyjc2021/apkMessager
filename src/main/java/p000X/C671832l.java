package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.32l */
/* loaded from: classes2.dex */
public final class C671832l<T> extends C27611Ah<T> {
    public C71643Qz A00;

    @Override // p000X.C27611Ah
    public int[] A01() {
        int size = size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        return iArr;
    }

    @Override // p000X.C27611Ah, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.A00.A00.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        return this.A00.A00.addAll(collection);
    }

    @Override // p000X.C27611Ah, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.A00.A00.contains(obj);
    }

    @Override // p000X.C27611Ah, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.A00.A00.iterator();
    }

    @Override // p000X.C27611Ah, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.A00.size();
    }
}
