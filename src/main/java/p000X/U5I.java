package p000X;

import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5I<E> extends AbstractC59918Tzr<E> implements InterfaceC60214UDw<E> {
    public final int A00;
    public final Object[] A01;
    public final Object[] A02;
    public final int A03;

    public U5I(Object[] objArr, Object[] objArr2, int i, int i2) {
        C18P.A1I(objArr, objArr2);
        this.A01 = objArr;
        this.A02 = objArr2;
        this.A03 = i;
        this.A00 = i2;
        if (size() <= 32) {
            throw AbstractC10760Rg.A03("Trie-based persistent vector should have at least 33 elements, got ", size());
        }
        size();
        size();
    }

    private final Object[] A00(Object obj, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrA1b = AbstractC56224RyX.A1b(objArr, 32);
        if (i == 0) {
            objArrA1b[i3] = obj;
            return objArrA1b;
        }
        objArrA1b[i3] = A00(obj, AbstractC56225RyY.A1a(objArrA1b, i3), i - 5, i2);
        return objArrA1b;
    }

    private final Object[] A01(Object[] objArr, Object[] objArr2, int i) {
        int size = ((size() - 1) >> i) & 31;
        Object[] objArrA1b = objArr != null ? AbstractC56224RyX.A1b(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrA1b[size] = objArr2;
            return objArrA1b;
        }
        objArrA1b[size] = A01((Object[]) objArrA1b[size], objArr2, i - 5);
        return objArrA1b;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60214UDw
    public InterfaceC60214UDw A4t(Object obj) {
        Object[] objArrA01;
        int size = size() - AbstractC56225RyY.A0M(this);
        if (size < 32) {
            return new U5I(this.A01, AbstractC56224RyX.A1a(obj, this.A02, 32, size), size() + 1, this.A00);
        }
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        Object[] objArr2 = this.A01;
        Object[] objArr3 = this.A02;
        int size2 = size() >> 5;
        int i = this.A00;
        if (size2 > (1 << i)) {
            Object[] objArr4 = new Object[32];
            objArr4[0] = objArr2;
            i += 5;
            objArrA01 = A01(objArr4, objArr3, i);
        } else {
            objArrA01 = A01(objArr2, objArr3, i);
        }
        return new U5I(objArrA01, objArr, size() + 1, i);
    }

    @Override // p000X.InterfaceC60214UDw
    public InterfaceC60214UDw Cvr(Object obj, int i) {
        TIU.A00(i, size());
        if (AbstractC56225RyY.A0M(this) <= i) {
            Object[] objArrA1b = AbstractC56224RyX.A1b(this.A02, 32);
            objArrA1b[i & 31] = obj;
            return new U5I(this.A01, objArrA1b, size(), this.A00);
        }
        Object[] objArr = this.A01;
        int i2 = this.A00;
        return new U5I(A00(obj, objArr, i2, i), this.A02, size(), i2);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        Object[] objArrA1a;
        TIU.A00(i, size());
        if (AbstractC56225RyY.A0M(this) <= i) {
            objArrA1a = this.A02;
        } else {
            objArrA1a = this.A01;
            for (int i2 = this.A00; i2 > 0; i2 -= 5) {
                objArrA1a = AbstractC56225RyY.A1a(objArrA1a, (i >> i2) & 31);
            }
        }
        return objArrA1a[i & 31];
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator(int i) {
        TIU.A01(i, size());
        Object[] objArr = this.A01;
        Object[] objArr2 = this.A02;
        int size = size();
        int i2 = (this.A00 / 5) + 1;
        C18P.A1I(objArr, objArr2);
        U5E u5e = new U5E();
        ((AbstractC59772TxO) u5e).A00 = i;
        ((AbstractC59772TxO) u5e).A01 = size;
        u5e.A01 = objArr2;
        int i3 = (size - 1) & (-32);
        if (i > i3) {
            i = i3;
        }
        u5e.A00 = new U5F(objArr, i, i3, i2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5e;
    }
}
