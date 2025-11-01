package p000X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* renamed from: X.0vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23490vB<T> extends AbstractC19080nT<T> implements RandomAccess {
    public int A00;
    public int A01;
    public int A02;
    public Object[] A03;

    @Override // p000X.AbstractC18270lw, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
            C24750yX.A0C(objArr);
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.A02; i2 < size && i3 < this.A00; i3++) {
            objArr[i2] = this.A03[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.A03[i];
            i2++;
            i++;
        }
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A01;
    }

    public final void A09(int i) {
        if (i < 0) {
            throw AbstractC10760Rg.A03("n shouldn't be negative but it is ", i);
        }
        if (i > size()) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i, size(), "n shouldn't be greater than the buffer size: n = ", ", size = "));
        }
        if (i > 0) {
            int i2 = this.A02;
            int i3 = this.A00;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.A03;
            if (i2 > i4) {
                C14O.A0O(objArr, i2, i3);
                C14O.A0O(objArr, 0, i4);
            } else {
                C14O.A0O(objArr, i2, i4);
            }
            this.A02 = i4;
            this.A01 = size() - i;
        }
    }

    @Override // p000X.AbstractC19080nT, p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new AbstractC18420mD() { // from class: X.0v4
            public int A00;
            public int A01;

            {
                this.A00 = this.A02.size();
                this.A01 = this.A02.A02;
            }

            @Override // p000X.AbstractC18420mD
            public void A00() {
                int i = this.A00;
                if (i == 0) {
                    super.A00 = 2;
                    return;
                }
                C23490vB c23490vB = this.A02;
                Object[] objArr = c23490vB.A03;
                int i2 = this.A01;
                super.A01 = objArr[i2];
                super.A00 = 1;
                this.A01 = (i2 + 1) % c23490vB.A00;
                this.A00 = i - 1;
            }
        };
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        AbstractC18550mR.A00(i, size());
        return this.A03[(this.A02 + i) % this.A00];
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
