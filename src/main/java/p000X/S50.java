package p000X;

import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S50<E> extends AbstractC59916Tzp<E> implements InterfaceC60213UDv<E> {
    public final int A00;
    public final Object[] A01;
    public final Object[] A02;
    public final int A03;

    public S50(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.A01 = objArr;
        this.A02 = objArr2;
        this.A03 = i;
        this.A00 = i2;
        if (size() <= 32) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0V("Trie-based persistent vector should have at least 33 elements, got ", size()));
        }
        size();
        size();
    }

    private final InterfaceC60213UDv A00(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        if (size != 1) {
            Object[] objArr2 = this.A02;
            Object[] objArrA1b = AbstractC56224RyX.A1b(objArr2, 32);
            int i4 = size - 1;
            if (i3 < i4) {
                C14O.A0P(objArr2, objArrA1b, i3, i3 + 1, size);
            }
            objArrA1b[i4] = null;
            return new S50(objArr, objArrA1b, (i + size) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = AbstractC56224RyX.A1b(objArr, 32);
            }
            return new C56405S4z(objArr);
        }
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = null;
        Object[] objArrA04 = A04(c57095Sdm, objArr, i2, i - 1);
        C24750yX.A0F(objArrA04);
        Object obj = c57095Sdm.A00;
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrA04[1] == null) {
            Object obj2 = objArrA04[0];
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA04 = (Object[]) obj2;
            i2 -= 5;
        }
        return new S50(objArrA04, objArr3, i, i2);
    }

    private final S50 A01(Object obj, Object[] objArr, int i) {
        int size = size() - AbstractC56225RyY.A0M(this);
        Object[] objArr2 = this.A02;
        Object[] objArrA1b = AbstractC56224RyX.A1b(objArr2, 32);
        if (size < 32) {
            C14O.A0P(objArr2, objArrA1b, i + 1, i, size);
            objArrA1b[i] = obj;
            return new S50(objArr, objArrA1b, size() + 1, this.A00);
        }
        Object obj2 = objArr2[31];
        System.arraycopy(objArr2, i, objArrA1b, i + 1, (size - 1) - i);
        objArrA1b[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return A02(objArr, objArrA1b, objArr3);
    }

    private final S50 A02(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        Object[] objArrA07;
        int size = size() >> 5;
        int i = this.A00;
        if (size > (1 << i)) {
            Object[] objArr4 = new Object[32];
            objArr4[0] = objArr;
            i += 5;
            objArrA07 = A07(objArr4, objArr2, i);
        } else {
            objArrA07 = A07(objArr, objArr2, i);
        }
        return new S50(objArrA07, objArr3, size() + 1, i);
    }

    private final Object[] A03(C57095Sdm c57095Sdm, Object obj, Object[] objArr, int i, int i2) {
        Object[] objArrA1b;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            objArrA1b = i3 == 0 ? new Object[32] : AbstractC56224RyX.A1b(objArr, 32);
            C14O.A0P(objArr, objArrA1b, i3 + 1, i3, 31);
            c57095Sdm.A00 = objArr[31];
            objArrA1b[i3] = obj;
        } else {
            objArrA1b = AbstractC56224RyX.A1b(objArr, 32);
            int i4 = i - 5;
            Object obj2 = objArr[i3];
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA1b[i3] = A03(c57095Sdm, obj, (Object[]) obj2, i4, i2);
            for (int i5 = i3 + 1; i5 < 32 && objArrA1b[i5] != null; i5++) {
                Object obj3 = objArr[i5];
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrA1b[i5] = A03(c57095Sdm, c57095Sdm.A00, (Object[]) obj3, i4, 0);
            }
        }
        return objArrA1b;
    }

    private final Object[] A04(C57095Sdm c57095Sdm, Object[] objArr, int i, int i2) {
        Object[] objArrA04;
        int i3 = (i2 >> i) & 31;
        if (i != 5) {
            objArrA04 = A04(c57095Sdm, AbstractC56225RyY.A1a(objArr, i3), i - 5, i2);
            if (objArrA04 == null) {
            }
            return AbstractC56224RyX.A1a(objArrA04, objArr, 32, i3);
        }
        c57095Sdm.A00 = objArr[i3];
        objArrA04 = null;
        if (i3 == 0) {
            return null;
        }
        return AbstractC56224RyX.A1a(objArrA04, objArr, 32, i3);
    }

    private final Object[] A05(C57095Sdm c57095Sdm, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object[] objArrA1b = i3 == 0 ? new Object[32] : AbstractC56224RyX.A1b(objArr, 32);
            C14O.A0P(objArr, objArrA1b, i3, i3 + 1, 32);
            objArrA1b[31] = c57095Sdm.A00;
            c57095Sdm.A00 = objArr[i3];
            return objArrA1b;
        }
        int iA0M = objArr[31] == null ? ((AbstractC56225RyY.A0M(this) - 1) >> i) & 31 : 31;
        Object[] objArrA1b2 = AbstractC56224RyX.A1b(objArr, 32);
        int i4 = i - 5;
        int i5 = i3 + 1;
        if (i5 <= iA0M) {
            while (true) {
                Object obj = objArrA1b2[iA0M];
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrA1b2[iA0M] = A05(c57095Sdm, (Object[]) obj, i4, 0);
                if (iA0M == i5) {
                    break;
                }
                iA0M--;
            }
        }
        Object obj2 = objArrA1b2[i3];
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrA1b2[i3] = A05(c57095Sdm, (Object[]) obj2, i4, i2);
        return objArrA1b2;
    }

    private final Object[] A06(Object obj, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrA1b = AbstractC56224RyX.A1b(objArr, 32);
        if (i == 0) {
            objArrA1b[i3] = obj;
            return objArrA1b;
        }
        objArrA1b[i3] = A06(obj, AbstractC56225RyY.A1a(objArrA1b, i3), i - 5, i2);
        return objArrA1b;
    }

    private final Object[] A07(Object[] objArr, Object[] objArr2, int i) {
        int size = ((size() - 1) >> i) & 31;
        Object[] objArrA1b = objArr != null ? AbstractC56224RyX.A1b(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrA1b[size] = objArr2;
            return objArrA1b;
        }
        objArrA1b[size] = A07((Object[]) objArrA1b[size], objArr2, i - 5);
        return objArrA1b;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv A4s(Object obj) {
        int size = size() - AbstractC56225RyY.A0M(this);
        if (size < 32) {
            return new S50(this.A01, AbstractC56224RyX.A1a(obj, this.A02, 32, size), size() + 1, this.A00);
        }
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return A02(this.A01, this.A02, objArr);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv A57(Object obj, int i) {
        AbstractC58460THd.A01(i, size());
        if (i == size()) {
            return A4s(obj);
        }
        int iA0M = AbstractC56225RyY.A0M(this);
        if (i >= iA0M) {
            return A01(obj, this.A01, i - iA0M);
        }
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = null;
        return A01(c57095Sdm.A00, A03(c57095Sdm, obj, this.A01, this.A00, i), 0);
    }

    @Override // p000X.InterfaceC60213UDv
    public /* bridge */ /* synthetic */ C59925Tzy ACo() {
        return new C59925Tzy(this, this.A01, this.A02, this.A00);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv CoA(Function1 function1) {
        C59925Tzy c59925Tzy = new C59925Tzy(this, this.A01, this.A02, this.A00);
        c59925Tzy.A0R(function1);
        return c59925Tzy.A0Q();
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv CoJ(int i) {
        AbstractC58460THd.A00(i, size());
        int iA0M = AbstractC56225RyY.A0M(this);
        Object[] objArr = this.A01;
        int i2 = this.A00;
        if (i >= iA0M) {
            return A00(objArr, iA0M, i2, i - iA0M);
        }
        Object obj = this.A02[0];
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = obj;
        return A00(A05(c57095Sdm, objArr, i2, i), iA0M, i2, 0);
    }

    @Override // p000X.InterfaceC60213UDv
    public InterfaceC60213UDv Cvq(Object obj, int i) {
        AbstractC58460THd.A00(i, size());
        if (AbstractC56225RyY.A0M(this) <= i) {
            Object[] objArrA1b = AbstractC56224RyX.A1b(this.A02, 32);
            objArrA1b[i & 31] = obj;
            return new S50(this.A01, objArrA1b, size(), this.A00);
        }
        Object[] objArr = this.A01;
        int i2 = this.A00;
        return new S50(A06(obj, objArr, i2, i), this.A02, size(), i2);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        Object[] objArrA1a;
        AbstractC58460THd.A00(i, size());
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
        AbstractC58460THd.A01(i, size());
        Object[] objArr = this.A01;
        Object[] objArr2 = this.A02;
        int size = size();
        int i2 = (this.A00 / 5) + 1;
        C56402S4w c56402S4w = new C56402S4w();
        ((AbstractC59771TxN) c56402S4w).A00 = i;
        ((AbstractC59771TxN) c56402S4w).A01 = size;
        c56402S4w.A01 = objArr2;
        int i3 = (size - 1) & (-32);
        if (i > i3) {
            i = i3;
        }
        c56402S4w.A00 = new C56403S4x(objArr, i, i3, i2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56402S4w;
    }
}
