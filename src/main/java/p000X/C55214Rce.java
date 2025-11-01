package p000X;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.Rce, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55214Rce extends AbstractList implements Ry7, RandomAccess {
    public static final C55214Rce A03;
    public static final Object[] A04;
    public int A00;
    public boolean A01;
    public Object[] A02;

    static {
        Object[] objArr = new Object[0];
        A04 = objArr;
        C55214Rce c55214Rce = new C55214Rce();
        c55214Rce.A01 = false;
        c55214Rce.A02 = objArr;
        c55214Rce.A00 = 0;
        A03 = c55214Rce;
    }

    public C55214Rce() {
        Object[] objArr = A04;
        this.A01 = true;
        this.A02 = objArr;
        this.A00 = 0;
    }

    private final void A00(int i) {
        if (i < 0 || i >= this.A00) {
            throw AbstractC50864Ofz.A0r("Index:", ", Size:", i, this.A00);
        }
    }

    private final void A01() {
        if (!this.A01) {
            throw AnonymousClass001.A0p();
        }
    }

    @Override // p000X.Ry7
    public final /* bridge */ /* synthetic */ C55214Rce DO1(int i) {
        if (i < this.A00) {
            throw AbstractC50863Ofy.A0f();
        }
        Object[] objArrCopyOf = i == 0 ? A04 : Arrays.copyOf(this.A02, i);
        int i2 = this.A00;
        C55214Rce c55214Rce = new C55214Rce();
        c55214Rce.A01 = true;
        c55214Rce.A02 = objArrCopyOf;
        c55214Rce.A00 = i2;
        return c55214Rce;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        A01();
        int i = this.A00;
        Object[] objArrCopyOf = this.A02;
        int length = objArrCopyOf.length;
        if (i == length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(((length * 3) / 2) + 1, 10));
            this.A02 = objArrCopyOf;
        }
        int i2 = this.A00;
        this.A00 = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        A01();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        A01();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!(obj instanceof RandomAccess)) {
                return super.equals(obj);
            }
            List list = (List) obj;
            int size = size();
            if (size != list.size()) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (!AbstractC44814L6t.A1X(get(i), list, i)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        A00(i);
        return this.A02[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iA07 = 1;
        for (int i = 0; i < size; i++) {
            iA07 = C18N.A07(get(i), iA07 * 31);
        }
        return iA07;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        A01();
        A00(i);
        Object[] objArr = this.A02;
        Object obj = objArr[i];
        AbstractC50866Og1.A0v(this.A00, i, objArr);
        this.A00--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        A01();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        A01();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        A01();
        A00(i);
        Object[] objArr = this.A02;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        A01();
        if (i >= 0 && i <= (i2 = this.A00)) {
            int i3 = i + 1;
            Object[] objArr = this.A02;
            int length = objArr.length;
            if (i2 < length) {
                System.arraycopy(objArr, i, objArr, i3, i2 - i);
            } else {
                Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.A02, i, objArr2, i3, this.A00 - i);
                this.A02 = objArr2;
            }
            this.A02[i] = obj;
            this.A00++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw AbstractC50864Ofz.A0r("Index:", ", Size:", i, this.A00);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        A01();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        A01();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }
}
