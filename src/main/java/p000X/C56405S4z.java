package p000X;

import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.S4z */
/* loaded from: classes11.dex */
public final class C56405S4z<E> extends AbstractC59916Tzp<E> implements InterfaceC60215UDx<E> {
    public static final C56405S4z A01 = new C56405S4z(C18N.A1Z());
    public final Object[] A00;

    public C56405S4z(Object[] objArr) {
        this.A00 = objArr;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.length;
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv A4s(Object obj) {
        if (size() < 32) {
            Object[] objArrA1b = AbstractC56224RyX.A1b(this.A00, size() + 1);
            objArrA1b[size()] = obj;
            return new C56405S4z(objArrA1b);
        }
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return new S50(this.A00, objArr, size() + 1, 0);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv A57(Object obj, int i) {
        AbstractC58460THd.A01(i, size());
        if (i == size()) {
            return A4s(obj);
        }
        if (size() < 32) {
            Object[] objArr = new Object[size() + 1];
            Object[] objArr2 = this.A00;
            C14O.A0P(objArr2, objArr, 0, 0, i);
            C14O.A0P(objArr2, objArr, i + 1, i, size());
            objArr[i] = obj;
            return new C56405S4z(objArr);
        }
        Object[] objArr3 = this.A00;
        Object[] objArrA1b = AbstractC56224RyX.A1b(objArr3, objArr3.length);
        System.arraycopy(objArr3, i, objArrA1b, i + 1, (size() - 1) - i);
        objArrA1b[i] = obj;
        Object obj2 = objArr3[31];
        Object[] objArr4 = new Object[32];
        objArr4[0] = obj2;
        return new S50(objArrA1b, objArr4, size() + 1, 0);
    }

    @Override // p000X.InterfaceC60213UDv
    public C59925Tzy ACo() {
        return new C59925Tzy(this, null, this.A00, 0);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv CoA(Function1 function1) {
        Object[] objArrA1b = this.A00;
        int size = size();
        int size2 = size();
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = objArrA1b[i];
            if (AbstractC165627oS.A1Z(obj, function1)) {
                if (!z) {
                    objArrA1b = AbstractC56224RyX.A1b(objArrA1b, objArrA1b.length);
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArrA1b[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? A01 : new C56405S4z(C14O.A0S(objArrA1b, 0, size));
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv CoJ(int i) {
        AbstractC58460THd.A00(i, size());
        if (size() == 1) {
            return A01;
        }
        Object[] objArr = this.A00;
        Object[] objArrA1b = AbstractC56224RyX.A1b(objArr, size() - 1);
        C14O.A0P(objArr, objArrA1b, i, i + 1, size());
        return new C56405S4z(objArrA1b);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv Cvq(Object obj, int i) {
        AbstractC58460THd.A00(i, size());
        Object[] objArr = this.A00;
        return new C56405S4z(AbstractC56224RyX.A1a(obj, objArr, objArr.length, i));
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        AbstractC58460THd.A00(i, size());
        return this.A00[i];
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public int indexOf(Object obj) {
        return AbstractC061004r.A00(this.A00, obj);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public int lastIndexOf(Object obj) {
        return AbstractC061004r.A01(this.A00, obj);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator(int i) {
        AbstractC58460THd.A01(i, size());
        Object[] objArr = this.A00;
        int size = size();
        C56400S4u c56400S4u = new C56400S4u();
        ((AbstractC59771TxN) c56400S4u).A00 = i;
        c56400S4u.A01 = size;
        c56400S4u.A00 = objArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56400S4u;
    }
}
