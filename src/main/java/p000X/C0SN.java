package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0SN */
/* loaded from: classes.dex */
public final class C0SN<E> implements Collection<E>, Set<E>, C0SL, C0SM {
    public int A00;
    public int[] A01;
    public Object[] A02;

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        int size = this.A00 + collection.size();
        int i = this.A00;
        int[] iArr = this.A01;
        if (iArr.length < size) {
            Object[] objArr = this.A02;
            int[] iArr2 = new int[size];
            this.A01 = iArr2;
            this.A02 = new Object[size];
            if (i > 0) {
                C14O.A0N(iArr, iArr2, 0, 0, i);
                C14O.A0P(objArr, this.A02, 0, 0, this.A00);
            }
        }
        if (this.A00 != i) {
            throw new ConcurrentModificationException();
        }
        Iterator<E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            try {
                int i = this.A00;
                for (int i2 = 0; i2 < i; i2++) {
                    if (!set.contains(this.A02[i2])) {
                        return false;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator<E> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        boolean z = false;
        for (int i = this.A00 - 1; -1 < i; i--) {
            if (!AbstractC12100Xa.A15(collection, this.A02[i])) {
                A01(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        int i = this.A00;
        int length = objArr.length;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (length > i) {
            objArr[i] = null;
        }
        C14O.A0P(this.A02, objArr, 0, 0, this.A00);
        if (objArr != null) {
            return objArr;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final int A00(C0SN c0sn, Object obj, int i) {
        int i2 = c0sn.A00;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA00 = AbstractC10900Sa.A00(c0sn.A01, i2, i);
            if (iA00 < 0 || C24750yX.areEqual(obj, c0sn.A02[iA00])) {
                return iA00;
            }
            int i3 = iA00 + 1;
            while (i3 < i2 && c0sn.A01[i3] == i) {
                if (C24750yX.areEqual(obj, c0sn.A02[i3])) {
                    return i3;
                }
                i3++;
            }
            do {
                iA00--;
                if (iA00 < 0 || c0sn.A01[iA00] != i) {
                    return i3 ^ (-1);
                }
            } while (!C24750yX.areEqual(obj, c0sn.A02[iA00]));
            return iA00;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final void A01(int i) {
        int i2 = this.A00;
        Object[] objArr = this.A02;
        if (i2 <= 1) {
            clear();
            return;
        }
        int i3 = i2 - 1;
        int[] iArr = this.A01;
        int length = iArr.length;
        if (length <= 8 || i2 >= length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                int i5 = i3 + 1;
                System.arraycopy(iArr, i4, iArr, i, i5 - i4);
                Object[] objArr2 = this.A02;
                C14O.A0P(objArr2, objArr2, i, i4, i5);
            }
            this.A02[i3] = null;
        } else {
            int i6 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i6];
            this.A01 = iArr2;
            this.A02 = new Object[i6];
            if (i > 0) {
                C14O.A0N(iArr, iArr2, 0, 0, i);
                C14O.A0P(objArr, this.A02, 0, 0, i);
            }
            if (i < i3) {
                int i7 = i + 1;
                int i8 = i3 + 1;
                C14O.A0N(iArr, this.A01, i, i7, i8);
                C14O.A0P(objArr, this.A02, i, i7, i8);
            }
        }
        if (i2 != this.A00) {
            throw new ConcurrentModificationException();
        }
        this.A00 = i3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int iHashCode;
        int iA00;
        int i = this.A00;
        if (obj == null) {
            iA00 = A00(this, null, 0);
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
            iA00 = A00(this, obj, iHashCode);
        }
        if (iA00 >= 0) {
            return false;
        }
        int i2 = iA00 ^ (-1);
        int[] iArr = this.A01;
        if (i >= iArr.length) {
            int i3 = 8;
            if (i >= 8) {
                i3 = (i >> 1) + i;
            } else if (i < 4) {
                i3 = 4;
            }
            Object[] objArr = this.A02;
            int[] iArr2 = new int[i3];
            this.A01 = iArr2;
            this.A02 = new Object[i3];
            if (i != this.A00) {
                throw new ConcurrentModificationException();
            }
            if (i3 != 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                C14O.A0P(objArr, this.A02, 0, 0, objArr.length);
            }
        }
        if (i2 < i) {
            int[] iArr3 = this.A01;
            int i4 = i2 + 1;
            C14O.A0N(iArr3, iArr3, i4, i2, i);
            Object[] objArr2 = this.A02;
            C14O.A0P(objArr2, objArr2, i4, i2, i);
        }
        int i5 = this.A00;
        if (i == i5) {
            int[] iArr4 = this.A01;
            if (i2 < iArr4.length) {
                iArr4[i2] = iHashCode;
                this.A02[i2] = obj;
                this.A00 = i5 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (this.A00 != 0) {
            int[] iArr = AbstractC10900Sa.A00;
            C24750yX.A0G(iArr, 0);
            this.A01 = iArr;
            Object[] objArr = AbstractC10900Sa.A02;
            C24750yX.A0G(objArr, 0);
            this.A02 = objArr;
            this.A00 = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return (obj == null ? A00(this, null, 0) : A00(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.A01;
        int i = this.A00;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.A00 <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new AbstractC09690Md() { // from class: X.09I
            public C09I() {
                super.A00 = this.A00.A00;
            }

            @Override // p000X.AbstractC09690Md
            public Object A00(int i) {
                return this.A00.A02[i];
            }

            @Override // p000X.AbstractC09690Md
            public void A01(int i) {
                this.A00.A01(i);
            }
        };
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iA00 = obj == null ? A00(this, null, 0) : A00(this, obj, obj.hashCode());
        if (iA00 < 0) {
            return false;
        }
        A01(iA00);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return this.A00;
    }

    public C0SN(int i) {
        this.A01 = AbstractC10900Sa.A00;
        this.A02 = AbstractC10900Sa.A02;
        if (i > 0) {
            this.A01 = new int[i];
            this.A02 = new Object[i];
        }
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        int i = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l(i * 14);
        sbA0l.append('{');
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                AnonymousClass001.A1G(sbA0l);
            }
            Object obj = this.A02[i2];
            if (obj != this) {
                sbA0l.append(obj);
            } else {
                sbA0l.append("(this Set)");
            }
        }
        String strA0f = AnonymousClass001.A0f(sbA0l);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    @NeverInline
    public C0SN(Collection collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return C14O.A0S(this.A02, 0, this.A00);
    }

    public C0SN() {
        this(0);
    }
}
