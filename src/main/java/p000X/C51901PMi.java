package p000X;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: X.PMi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51901PMi extends AbstractC55215Rcf implements InterfaceC56187Rxl, InterfaceC55568Rkb, RandomAccess {
    public static final C51901PMi A02 = new C51901PMi(new int[0], 0, false);
    public int A00;
    public int[] A01;

    public C51901PMi(int[] iArr, int i, boolean z) {
        super(z);
        this.A01 = iArr;
        this.A00 = i;
    }

    public static C51901PMi A00() {
        return A02;
    }

    private final String A01(int i) {
        return AbstractC10760Rg.A0C(i, this.A00, "Index:", ", Size:");
    }

    private final void A02(int i) {
        if (i < 0 || i >= this.A00) {
            throw new IndexOutOfBoundsException(A01(i));
        }
    }

    public final int A04(int i) {
        A02(i);
        return this.A01[i];
    }

    public final void A05(int i) {
        A03();
        int i2 = this.A00;
        int[] iArr = this.A01;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.A01 = iArr2;
            iArr = iArr2;
        }
        int i3 = this.A00;
        this.A00 = i3 + 1;
        iArr[i3] = i;
    }

    @Override // p000X.InterfaceC56207RyB
    public final /* bridge */ /* synthetic */ InterfaceC56207RyB DO2(int i) {
        if (i >= this.A00) {
            return new C51901PMi(Arrays.copyOf(this.A01, i), this.A00, true);
        }
        throw AbstractC50863Ofy.A0f();
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        A05(AnonymousClass001.A01(obj));
        return true;
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        A03();
        Charset charset = Qlj.A02;
        if (collection == null) {
            throw null;
        }
        if (!(collection instanceof C51901PMi)) {
            return super.addAll(collection);
        }
        C51901PMi c51901PMi = (C51901PMi) collection;
        int i = c51901PMi.A00;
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
        System.arraycopy(c51901PMi.A01, 0, iArrCopyOf, this.A00, c51901PMi.A00);
        this.A00 = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C51901PMi)) {
            return super.equals(obj);
        }
        C51901PMi c51901PMi = (C51901PMi) obj;
        int i = this.A00;
        if (i == c51901PMi.A00) {
            int[] iArr = c51901PMi.A01;
            for (int i2 = 0; i2 < i; i2++) {
                if (this.A01[i2] == iArr[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        A02(i);
        return Integer.valueOf(this.A01[i]);
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.A00; i2++) {
            i = (i * 31) + this.A01[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iA01 = AnonymousClass001.A01(obj);
            int i = this.A00;
            for (int i2 = 0; i2 < i; i2++) {
                if (this.A01[i2] == iA01) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        A03();
        A02(i);
        int[] iArr = this.A01;
        int i2 = iArr[i];
        AbstractC50866Og1.A0v(this.A00, i, iArr);
        this.A00--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        A03();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.A01;
        System.arraycopy(iArr, i2, iArr, i, this.A00 - i2);
        this.A00 -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iA01 = AnonymousClass001.A01(obj);
        A03();
        A02(i);
        int[] iArr = this.A01;
        int i2 = iArr[i];
        iArr[i] = iA01;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }

    public C51901PMi() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iA01 = AnonymousClass001.A01(obj);
        A03();
        if (i >= 0 && i <= (i2 = this.A00)) {
            int i3 = i + 1;
            int[] iArr = this.A01;
            if (i2 < iArr.length) {
                System.arraycopy(iArr, i, iArr, i3, i2 - i);
            } else {
                int[] iArr2 = new int[((i2 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                System.arraycopy(this.A01, i, iArr2, i3, this.A00 - i);
                this.A01 = iArr2;
            }
            this.A01[i] = iA01;
            this.A00++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(A01(i));
    }
}
