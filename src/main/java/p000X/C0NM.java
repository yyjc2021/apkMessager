package p000X;

import java.util.AbstractList;
import java.util.List;

/* renamed from: X.0NM, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0NM<E> extends AbstractList<E> implements List<E>, C0KQ {
    public abstract int A0N();

    public abstract Object A0O(int i);

    @Override // java.util.AbstractList, java.util.List
    public abstract void add(int i, Object obj);

    @Override // java.util.AbstractList, java.util.List
    public abstract Object set(int i, Object obj);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return A0O(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return A0N();
    }
}
