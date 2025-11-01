package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Sc */
/* loaded from: classes.dex */
public final class C10920Sc implements Collection<C0SZ>, C0SI {
    public int[] A00;

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        int[] iArr = this.A00;
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (!(obj instanceof C0SZ) || !AbstractC061004r.A0J(iArr, ((C0SZ) obj).A00)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof C0SZ)) {
            return false;
        }
        return AbstractC061004r.A0J(this.A00, ((C0SZ) obj).A00);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return (obj instanceof C10920Sc) && C24750yX.areEqual(this.A00, ((C10920Sc) obj).A00);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.A00.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        int[] iArr = this.A00;
        C24750yX.A0G(iArr, 1);
        C10910Sb c10910Sb = new C10910Sb();
        c10910Sb.A01 = iArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10910Sb;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return this.A00.length;
    }

    public String toString() {
        return AbstractC10760Rg.A0a("UIntArray(storage=", Arrays.toString(this.A00), ')');
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C0SZ c0sz) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C0SZ> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C24750yX.A0X(this, objArr);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
