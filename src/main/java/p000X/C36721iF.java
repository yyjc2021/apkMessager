package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36721iF<F, T> extends AbstractCollection<T> {
    public final Function A00;
    public final Collection A01;

    public C36721iF(Function fromCollection, Collection function) {
        if (function == null) {
            Preconditions.checkNotNull(function);
            throw C0RU.createAndThrow();
        }
        this.A01 = function;
        this.A00 = fromCollection;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A01.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.A01.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Iterator it = this.A01.iterator();
        Function function = this.A00;
        if (function != null) {
            return new C62842ss(function, it, 0);
        }
        Preconditions.checkNotNull(function);
        throw C0RU.createAndThrow();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.A01.size();
    }
}
