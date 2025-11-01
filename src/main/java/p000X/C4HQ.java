package p000X;

import com.google.common.base.Preconditions;
import java.util.AbstractSet;
import java.util.Collection;

/* renamed from: X.4HQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4HQ<E> extends AbstractSet<E> {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection c) {
        return C27C.A09(c, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection c) {
        Preconditions.checkNotNull(c);
        return super.retainAll(c);
    }
}
