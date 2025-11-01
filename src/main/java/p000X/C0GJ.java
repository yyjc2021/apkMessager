package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0GJ */
/* loaded from: classes.dex */
public final class C0GJ<E> extends AbstractC22560ta<E> implements Set<E>, Serializable, C0SM {
    public static final C0GJ A00 = new C0GJ(C0GK.A00);
    public final C0GK backing;

    public C0GJ(C0GK c0gk) {
        C24750yX.A0G(c0gk, 1);
        this.backing = c0gk;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @NeverInline
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C0GK c0gk = this.backing;
        if (c0gk.isReadOnly) {
            c0gk.A07();
        }
        return super.addAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.backing.A07();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.backing.A07();
        return super.retainAll(collection);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.backing.isReadOnly) {
            throw new NotSerializableException("The set cannot be serialized while it is being built.");
        }
        C21240rK c21240rK = new C21240rK();
        c21240rK.collection = this;
        c21240rK.tag = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21240rK;
    }

    @Override // p000X.AbstractC22560ta
    public int A01() {
        return this.backing.size();
    }

    @Override // p000X.AbstractC22560ta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    @NeverInline
    public boolean add(Object obj) {
        return this.backing.A05(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.backing.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.backing.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.backing.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new C0GL(this.backing);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        C0GK c0gk = this.backing;
        c0gk.A07();
        int iA00 = C0GK.A00(obj, c0gk);
        if (iA00 < 0) {
            return false;
        }
        C0GK.A03(c0gk, iA00);
        return true;
    }

    @NeverInline
    public C0GJ() {
        this(new C0GK());
    }
}
