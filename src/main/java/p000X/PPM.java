package p000X;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes10.dex */
public final class PPM<E> extends AbstractC55217Rch<E> implements RandomAccess {
    public static final PPM A02;
    public int A00;
    public Object[] A01;

    static {
        PPM ppm = new PPM(false);
        ppm.A01 = new Object[0];
        ppm.A00 = 0;
        A02 = ppm;
    }

    public PPM() {
        super(true);
        this.A01 = new Object[10];
        this.A00 = 0;
    }

    private void A00(int index) {
        if (index < 0 || index >= this.A00) {
            throw AbstractC50864Ofz.A0r("Index:", ", Size:", index, this.A00);
        }
    }

    @Override // p000X.Ry8
    public /* bridge */ /* synthetic */ Ry8 Bkn(int capacity) {
        if (capacity < this.A00) {
            throw AbstractC50863Ofy.A0f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.A01, capacity);
        int i = this.A00;
        PPM ppm = new PPM(true);
        ppm.A01 = objArrCopyOf;
        ppm.A00 = i;
        return ppm;
    }

    @Override // p000X.AbstractC55217Rch, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        A01();
        int i = this.A00;
        Object[] objArrCopyOf = this.A01;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.A01 = objArrCopyOf;
        }
        int i2 = this.A00;
        this.A00 = i2 + 1;
        objArrCopyOf[i2] = element;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        A00(index);
        return this.A01[index];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int index) {
        A01();
        A00(index);
        Object[] objArr = this.A01;
        Object obj = objArr[index];
        AbstractC50866Og1.A0v(this.A00, index, objArr);
        this.A00--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        A01();
        A00(index);
        Object[] objArr = this.A01;
        Object obj = objArr[index];
        objArr[index] = element;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        int i;
        A01();
        if (index >= 0 && index <= (i = this.A00)) {
            Object[] objArr = this.A01;
            if (i < objArr.length) {
                System.arraycopy(objArr, index, objArr, index + 1, i - index);
            } else {
                Object[] objArr2 = new Object[((i * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, index);
                System.arraycopy(this.A01, index, objArr2, index + 1, this.A00 - index);
                this.A01 = objArr2;
            }
            this.A01[index] = element;
            this.A00++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw AbstractC50864Ofz.A0r("Index:", ", Size:", index, this.A00);
    }
}
