package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.27N */
/* loaded from: classes2.dex */
public final class C27N<E> extends AbstractC876646g<E> {
    public final /* synthetic */ Set A00;
    public final /* synthetic */ Set A01;

    public C27N(final Set val$set1, final Set val$set2) {
        this.A00 = val$set1;
        this.A01 = val$set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object element) {
        return this.A00.contains(element) && !this.A01.contains(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.A01.containsAll(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return new C62862su(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Iterator<E> it = this.A00.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!this.A01.contains(it.next())) {
                i++;
            }
        }
        return i;
    }
}
