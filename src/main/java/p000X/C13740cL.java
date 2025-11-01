package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0cL */
/* loaded from: classes.dex */
public final class C13740cL implements Collection<C12650aY>, C0SI {
    public short[] A00;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x002e, code lost:
    
        if (r1 < 0) goto L44;
     */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        short[] sArr = this.A00;
        if (!collection.isEmpty()) {
            loop0: for (Object obj : collection) {
                if (obj instanceof C12650aY) {
                    short s = ((C12650aY) obj).A00;
                    C24750yX.A0G(sArr, 0);
                    int length = sArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break loop0;
                        }
                        if (s == sArr[i]) {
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
        if (!(obj instanceof C12650aY)) {
            return false;
        }
        short s = ((C12650aY) obj).A00;
        short[] sArr = this.A00;
        C24750yX.A0G(sArr, 0);
        int length = sArr.length;
        int i = 0;
        while (i < length) {
            if (s == sArr[i]) {
                return i >= 0;
            }
            i++;
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return (obj instanceof C13740cL) && C24750yX.areEqual(this.A00, ((C13740cL) obj).A00);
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
        short[] sArr = this.A00;
        C24750yX.A0G(sArr, 1);
        C13310bd c13310bd = new C13310bd();
        c13310bd.A01 = sArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c13310bd;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return this.A00.length;
    }

    public String toString() {
        return AbstractC10760Rg.A0a("UShortArray(storage=", Arrays.toString(this.A00), ')');
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C12650aY c12650aY) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C12650aY> collection) {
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
