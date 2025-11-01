package p000X;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes10.dex */
public final class PTL extends AbstractC51190OmI<Integer> implements InterfaceC56193Rxr, RandomAccess, InterfaceC55590Rkx {
    public static final PTL A02;
    public int A00;
    public int[] A01;

    static {
        PTL ptl = new PTL(false);
        ptl.A01 = new int[0];
        ptl.A00 = 0;
        A02 = ptl;
    }

    public PTL() {
        super(true);
        this.A01 = new int[10];
        this.A00 = 0;
    }

    public static void A00(PTL ptl, int i) {
        if (i < 0 || i >= ptl.A00) {
            throw AbstractC50864Ofz.A0r("Index:", ", Size:", i, ptl.A00);
        }
    }

    public void A02(int element) {
        A01();
        int i = this.A00;
        int[] iArr = this.A01;
        if (i == iArr.length) {
            int[] iArr2 = new int[((i * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.A01 = iArr2;
            iArr = iArr2;
        }
        int i2 = this.A00;
        this.A00 = i2 + 1;
        iArr[i2] = element;
    }

    @Override // p000X.InterfaceC56206RyA
    public /* bridge */ /* synthetic */ InterfaceC56206RyA Bkp(int capacity) {
        if (capacity < this.A00) {
            throw AbstractC50863Ofy.A0f();
        }
        int[] iArrCopyOf = Arrays.copyOf(this.A01, capacity);
        int i = this.A00;
        PTL ptl = new PTL(true);
        ptl.A01 = iArrCopyOf;
        ptl.A00 = i;
        return ptl;
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        A02(AnonymousClass001.A01(element));
        return true;
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        A01();
        Charset charset = AbstractC53355QDl.A04;
        if (collection == null) {
            throw new NullPointerException();
        }
        if (!(collection instanceof PTL)) {
            return super.addAll(collection);
        }
        PTL ptl = (PTL) collection;
        int i = ptl.A00;
        if (i == 0) {
            return false;
        }
        int i2 = this.A00;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArrCopyOf = this.A01;
        if (i3 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            this.A01 = iArrCopyOf;
        }
        System.arraycopy(ptl.A01, 0, iArrCopyOf, this.A00, ptl.A00);
        this.A00 = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PTL)) {
            return super.equals(o);
        }
        PTL ptl = (PTL) o;
        int i = this.A00;
        if (i == ptl.A00) {
            int[] iArr = ptl.A01;
            for (int i2 = 0; i2 < i; i2++) {
                if (this.A01[i2] == iArr[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int index) {
        A00(this, index);
        return Integer.valueOf(this.A01[index]);
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.A00; i2++) {
            i = (i * 31) + this.A01[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (element instanceof Integer) {
            int iA01 = AnonymousClass001.A01(element);
            int size = size();
            for (int i = 0; i < size; i++) {
                if (this.A01[i] == iA01) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int index) {
        A01();
        A00(this, index);
        int[] iArr = this.A01;
        int i = iArr[index];
        AbstractC50866Og1.A0v(this.A00, index, iArr);
        this.A00--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i);
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        A01();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.A01;
        System.arraycopy(iArr, toIndex, iArr, fromIndex, this.A00 - toIndex);
        this.A00 -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int index, Object element) {
        int iA01 = AnonymousClass001.A01(element);
        A01();
        A00(this, index);
        int[] iArr = this.A01;
        int i = iArr[index];
        iArr[index] = iA01;
        return Integer.valueOf(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int index, Object element) {
        int i;
        int iA01 = AnonymousClass001.A01(element);
        A01();
        if (index >= 0 && index <= (i = this.A00)) {
            int[] iArr = this.A01;
            if (i < iArr.length) {
                System.arraycopy(iArr, index, iArr, index + 1, i - index);
            } else {
                int[] iArr2 = new int[((i * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, index);
                System.arraycopy(this.A01, index, iArr2, index + 1, this.A00 - index);
                this.A01 = iArr2;
            }
            this.A01[index] = iA01;
            this.A00++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw AbstractC50864Ofz.A0r("Index:", ", Size:", index, this.A00);
    }
}
