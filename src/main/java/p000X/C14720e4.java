package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0e4 */
/* loaded from: classes.dex */
public final class C14720e4 implements Collection<C20770qV>, C0SI {
    public byte[] A00;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x002e, code lost:
    
        if (r1 < 0) goto L44;
     */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        byte[] bArr = this.A00;
        if (!collection.isEmpty()) {
            loop0: for (Object obj : collection) {
                if (obj instanceof C20770qV) {
                    byte b = ((C20770qV) obj).A00;
                    C24750yX.A0G(bArr, 0);
                    int length = bArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break loop0;
                        }
                        if (b == bArr[i]) {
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
        if (!(obj instanceof C20770qV)) {
            return false;
        }
        byte b = ((C20770qV) obj).A00;
        byte[] bArr = this.A00;
        C24750yX.A0G(bArr, 0);
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            if (b == bArr[i]) {
                return i >= 0;
            }
            i++;
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return (obj instanceof C14720e4) && C24750yX.areEqual(this.A00, ((C14720e4) obj).A00);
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
        byte[] bArr = this.A00;
        C24750yX.A0G(bArr, 1);
        C16440iJ c16440iJ = new C16440iJ();
        c16440iJ.A01 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c16440iJ;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return this.A00.length;
    }

    public String toString() {
        return AbstractC10760Rg.A0a("UByteArray(storage=", Arrays.toString(this.A00), ')');
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C20770qV c20770qV) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C20770qV> collection) {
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
