package p000X;

import java.util.AbstractSet;
import java.util.Set;

/* renamed from: X.0ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC22560ta<E> extends AbstractSet<E> implements Set<E>, C0SM {
    public abstract int A01();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean add(Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return A01();
    }
}
