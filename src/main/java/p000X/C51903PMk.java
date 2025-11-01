package p000X;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: X.PMk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51903PMk extends AbstractC55215Rcf implements RandomAccess {
    public static final C51903PMk A02 = new C51903PMk(new Object[0], 0, false);
    public int A00;
    public Object[] A01;

    public C51903PMk(Object[] objArr, int i, boolean z) {
        super(z);
        this.A01 = objArr;
        this.A00 = i;
    }

    public static C51903PMk A00() {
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

    @Override // p000X.InterfaceC56207RyB
    public final /* bridge */ /* synthetic */ InterfaceC56207RyB DO2(int i) {
        if (i >= this.A00) {
            return new C51903PMk(Arrays.copyOf(this.A01, i), this.A00, true);
        }
        throw AbstractC50863Ofy.A0f();
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        A03();
        int i = this.A00;
        Object[] objArrCopyOf = this.A01;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.A01 = objArrCopyOf;
        }
        int i2 = this.A00;
        this.A00 = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        A02(i);
        return this.A01[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        A03();
        A02(i);
        Object[] objArr = this.A01;
        Object obj = objArr[i];
        AbstractC50866Og1.A0v(this.A00, i, objArr);
        this.A00--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        A03();
        A02(i);
        Object[] objArr = this.A01;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }

    public C51903PMk() {
        this(new Object[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        A03();
        if (i >= 0 && i <= (i2 = this.A00)) {
            int i3 = i + 1;
            Object[] objArr = this.A01;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i3, i2 - i);
            } else {
                Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.A01, i, objArr2, i3, this.A00 - i);
                this.A01 = objArr2;
            }
            this.A01[i] = obj;
            this.A00++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(A01(i));
    }
}
