package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Vy */
/* loaded from: classes.dex */
public final class C11840Vy implements Collection<C0U4>, C0SI {
    public long[] A00;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0030, code lost:
    
        if (r3 < 0) goto L44;
     */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        long[] jArr = this.A00;
        if (!collection.isEmpty()) {
            loop0: for (Object obj : collection) {
                if (obj instanceof C0U4) {
                    long j = ((C0U4) obj).A00;
                    C24750yX.A0G(jArr, 0);
                    int length = jArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break loop0;
                        }
                        if (j == jArr[i]) {
                            break;
                        }
                        i++;
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof C0U4)) {
            return false;
        }
        long j = ((C0U4) obj).A00;
        long[] jArr = this.A00;
        C24750yX.A0G(jArr, 0);
        int length = jArr.length;
        int i = 0;
        while (i < length) {
            if (j == jArr[i]) {
                return i >= 0;
            }
            i++;
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return (obj instanceof C11840Vy) && C24750yX.areEqual(this.A00, ((C11840Vy) obj).A00);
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
        long[] jArr = this.A00;
        C24750yX.A0G(jArr, 1);
        C11380Uc c11380Uc = new C11380Uc();
        c11380Uc.A01 = jArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11380Uc;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return this.A00.length;
    }

    public String toString() {
        return AbstractC10760Rg.A0a("ULongArray(storage=", Arrays.toString(this.A00), ')');
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C0U4 c0u4) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C0U4> collection) {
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
