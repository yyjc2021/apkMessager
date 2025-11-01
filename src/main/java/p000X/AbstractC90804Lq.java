package p000X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.4Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90804Lq implements Iterator {
    public final Iterator A00;

    public AbstractC90804Lq(Iterator backingIterator) {
        if (backingIterator != null) {
            this.A00 = backingIterator;
        } else {
            Preconditions.checkNotNull(backingIterator);
            throw C0RU.createAndThrow();
        }
    }

    public abstract Object A00(Object from);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return A00(this.A00.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.A00.remove();
    }
}
