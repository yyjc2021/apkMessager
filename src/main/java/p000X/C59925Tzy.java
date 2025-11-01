package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzy */
/* loaded from: classes11.dex */
public final class C59925Tzy<E> extends C0NM<E> implements PersistentList.Builder<E>, Collection, C0SL, C0KQ {
    public int A00;
    public int A01;
    public C57378SmI A02 = new C57378SmI();
    public Object[] A03;
    public Object[] A04;
    public InterfaceC60213UDv A05;
    public Object[] A06;
    public Object[] A07;

    public C59925Tzy(InterfaceC60213UDv interfaceC60213UDv, Object[] objArr, Object[] objArr2, int i) {
        this.A05 = interfaceC60213UDv;
        this.A06 = objArr;
        this.A07 = objArr2;
        this.A00 = i;
        this.A03 = objArr;
        this.A04 = objArr2;
        this.A01 = interfaceC60213UDv.size();
    }

    private final int A00() {
        if (size() <= 32) {
            return 0;
        }
        return ECF.A06(this) & (-32);
    }

    private final int A01(C57095Sdm c57095Sdm, List list, List list2, Function1 function1, Object[] objArr, int i, int i2) {
        if (A0B(objArr)) {
            list.add(objArr);
        }
        Object obj = c57095Sdm.A00;
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrA0C = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!AbstractC165627oS.A1Z(obj2, function1)) {
                if (i2 == 32) {
                    objArrA0C = !list.isEmpty() ? (Object[]) list.remove(AnonymousClass001.A05(list)) : A0C();
                    i2 = 0;
                }
                objArrA0C[i2] = obj2;
                i2++;
            }
        }
        c57095Sdm.A00 = objArrA0C;
        if (objArr2 != objArrA0C) {
            list2.add(objArr2);
        }
        return i2;
    }

    private final int A02(C57095Sdm c57095Sdm, Function1 function1, int i) {
        Object[] objArr = this.A04;
        Object[] objArrA0I = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (AbstractC165627oS.A1Z(obj, function1)) {
                if (!z) {
                    objArrA0I = A0I(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrA0I[i2] = obj;
                i2++;
            }
        }
        c57095Sdm.A00 = objArrA0I;
        if (i2 == i) {
            return i;
        }
        C24750yX.A0K(objArrA0I, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        C14O.A0O(objArrA0I, i2, i);
        this.A04 = objArrA0I;
        this.A01 = size() - (i - i2);
        return i2;
    }

    private final AbstractC59771TxN A03(int i) {
        Object[] objArr = this.A03;
        if (objArr == null) {
            throw AnonymousClass001.A0P("Invalid root");
        }
        int iA00 = A00() >> 5;
        AbstractC58460THd.A01(i, iA00);
        int i2 = this.A00;
        if (i2 != 0) {
            return new C56403S4x(objArr, i, iA00, i2 / 5);
        }
        C56401S4v c56401S4v = new C56401S4v();
        ((AbstractC59771TxN) c56401S4v).A00 = i;
        c56401S4v.A01 = 1;
        c56401S4v.A00 = objArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56401S4v;
    }

    private final Object A04(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        if (size == 1) {
            Object obj = this.A04[0];
            A09(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.A04;
        Object obj2 = objArr2[i3];
        Object[] objArrA0I = A0I(objArr2);
        C14O.A0P(objArr2, objArrA0I, i3, i3 + 1, size);
        objArrA0I[size - 1] = null;
        this.A03 = objArr;
        this.A04 = objArrA0I;
        this.A01 = (i + size) - 1;
        this.A00 = i2;
        return obj2;
    }

    private final void A05(Object obj, Object[] objArr, int i) {
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        Object[] objArrA0I = A0I(this.A04);
        if (iA0F < 32) {
            C14O.A0P(this.A04, objArrA0I, i + 1, i, iA0F);
            objArrA0I[i] = obj;
            this.A03 = objArr;
            this.A04 = objArrA0I;
            this.A01 = size() + 1;
            return;
        }
        Object[] objArr2 = this.A04;
        Object obj2 = objArr2[31];
        C14O.A0P(objArr2, objArrA0I, i + 1, i, 31);
        objArrA0I[i] = obj;
        Object[] objArrA1Z = AbstractC56225RyY.A1Z(obj2);
        objArrA1Z[32] = this.A02;
        A0A(objArr, objArrA0I, objArrA1Z);
    }

    private final void A06(Collection collection, Object[] objArr, Object[] objArr2, Object[][] objArr3, int i, int i2, int i3) {
        Object[] objArrA0C;
        if (i3 < 1) {
            throw AnonymousClass001.A0L("requires at least one nullBuffer");
        }
        Object[] objArrA0I = A0I(objArr);
        objArr3[0] = objArrA0I;
        int i4 = i & 31;
        int iA0D = (AbstractC56224RyX.A0D(collection, i) - 1) & 31;
        int i5 = iA0D + (i2 - i4);
        if (i5 < 32) {
            C14O.A0P(objArrA0I, objArr2, iA0D + 1, i4, i2);
        } else {
            int i6 = (i5 - 32) + 1;
            if (i3 == 1) {
                objArrA0C = objArrA0I;
            } else {
                objArrA0C = A0C();
                i3--;
                objArr3[i3] = objArrA0C;
            }
            int i7 = i2 - i6;
            C14O.A0P(objArrA0I, objArr2, 0, i7, i2);
            C14O.A0P(objArrA0I, objArrA0C, iA0D + 1, i4, i7);
            objArr2 = objArrA0C;
        }
        Iterator<E> it = collection.iterator();
        A08(it, objArrA0I, i4);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrA0C2 = A0C();
            A08(it, objArrA0C2, 0);
            objArr3[i8] = objArrA0C2;
        }
        A08(it, objArr2, 0);
    }

    private final void A07(Collection collection, Object[] objArr, Object[][] objArr2, int i, int i2, int i3) {
        Object[] objArr3;
        Object[] objArr4 = objArr;
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("root is null");
        }
        int i4 = i >> 5;
        int i5 = i3;
        Object[] objArrA0J = objArr4;
        AbstractC59771TxN abstractC59771TxNA03 = A03(A00() >> 5);
        while (true) {
            int iPreviousIndex = abstractC59771TxNA03.previousIndex();
            objArr3 = (Object[]) abstractC59771TxNA03.previous();
            if (iPreviousIndex == i4) {
                break;
            }
            C14O.A0P(objArr3, objArrA0J, 0, 32 - i2, 32);
            objArrA0J = A0J(objArr3, i2);
            i5--;
            objArr2[i5] = objArrA0J;
        }
        int iA00 = i3 - (((A00() >> 5) - 1) - i4);
        if (iA00 < i3) {
            objArr4 = objArr2[iA00];
            C24750yX.A0F(objArr4);
        }
        A06(collection, objArr3, objArr4, objArr2, i, 32, iA00);
    }

    public static final void A08(Iterator it, Object[] objArr, int i) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    private final void A09(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.A03 = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.A04 = objArr;
            this.A01 = i;
        } else {
            C57095Sdm c57095Sdm = new C57095Sdm();
            c57095Sdm.A00 = null;
            C24750yX.A0F(objArr);
            Object[] objArrA0F = A0F(c57095Sdm, objArr, i2, i);
            C24750yX.A0F(objArrA0F);
            Object obj = c57095Sdm.A00;
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            this.A04 = (Object[]) obj;
            this.A01 = i;
            if (objArrA0F[1] == null) {
                this.A03 = (Object[]) objArrA0F[0];
                i2 -= 5;
            } else {
                this.A03 = objArrA0F;
            }
        }
        this.A00 = i2;
    }

    private final void A0A(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.A00;
        if (size > (1 << i)) {
            Object[] objArrA1Z = AbstractC56225RyY.A1Z(objArr);
            objArrA1Z[32] = this.A02;
            this.A03 = A0L(objArrA1Z, objArr2, i + 5);
            this.A04 = objArr3;
            this.A00 += 5;
        } else {
            if (objArr == null) {
                this.A03 = objArr2;
            } else {
                this.A03 = A0L(objArr, objArr2, i);
            }
            this.A04 = objArr3;
        }
        this.A01 = size() + 1;
    }

    private final boolean A0B(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.A02;
    }

    private final Object[] A0C() {
        Object[] objArr = new Object[33];
        objArr[32] = this.A02;
        return objArr;
    }

    private final Object[] A0D(C57095Sdm c57095Sdm, Object obj, Object[] objArr, int i, int i2) {
        Object obj2;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            c57095Sdm.A00 = objArr[31];
            Object[] objArrA0I = A0I(objArr);
            C14O.A0P(objArr, objArrA0I, i3 + 1, i3, 31);
            objArrA0I[i3] = obj;
            return objArrA0I;
        }
        Object[] objArrA0I2 = A0I(objArr);
        int i4 = i - 5;
        Object obj3 = objArrA0I2[i3];
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj3;
        while (true) {
            objArrA0I2[i3] = A0D(c57095Sdm, obj, objArr2, i4, i2);
            i3++;
            if (i3 >= 32 || (obj2 = objArrA0I2[i3]) == null) {
                return objArrA0I2;
            }
            objArr2 = (Object[]) obj2;
            i2 = 0;
            obj = c57095Sdm.A00;
        }
    }

    private final Object[] A0E(C57095Sdm c57095Sdm, Object obj, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrA0I = A0I(objArr);
        if (i != 0) {
            Object obj2 = objArrA0I[i3];
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA0I[i3] = A0E(c57095Sdm, obj, (Object[]) obj2, i - 5, i2);
            return objArrA0I;
        }
        if (objArrA0I != objArr) {
            ((AbstractList) this).modCount++;
        }
        c57095Sdm.A00 = objArrA0I[i3];
        objArrA0I[i3] = obj;
        return objArrA0I;
    }

    private final Object[] A0F(C57095Sdm c57095Sdm, Object[] objArr, int i, int i2) {
        Object[] objArrA0F;
        int i3 = ((i2 - 1) >> i) & 31;
        if (i != 5) {
            objArrA0F = A0F(c57095Sdm, AbstractC56225RyY.A1a(objArr, i3), i - 5, i2);
            if (objArrA0F == null) {
            }
            Object[] objArrA0I = A0I(objArr);
            objArrA0I[i3] = objArrA0F;
            return objArrA0I;
        }
        c57095Sdm.A00 = objArr[i3];
        objArrA0F = null;
        if (i3 == 0) {
            return null;
        }
        Object[] objArrA0I2 = A0I(objArr);
        objArrA0I2[i3] = objArrA0F;
        return objArrA0I2;
    }

    private final Object[] A0G(C57095Sdm c57095Sdm, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] objArrA0I = A0I(objArr);
            C14O.A0P(objArr, objArrA0I, i3, i3 + 1, 32);
            objArrA0I[31] = c57095Sdm.A00;
            c57095Sdm.A00 = obj;
            return objArrA0I;
        }
        int iA00 = objArr[31] == null ? ((A00() - 1) >> i) & 31 : 31;
        Object[] objArrA0I2 = A0I(objArr);
        int i4 = i - 5;
        int i5 = i3 + 1;
        if (i5 <= iA00) {
            while (true) {
                Object obj2 = objArrA0I2[iA00];
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrA0I2[iA00] = A0G(c57095Sdm, (Object[]) obj2, i4, 0);
                if (iA00 == i5) {
                    break;
                }
                iA00--;
            }
        }
        Object obj3 = objArrA0I2[i3];
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrA0I2[i3] = A0G(c57095Sdm, (Object[]) obj3, i4, i2);
        return objArrA0I2;
    }

    private final Object[] A0H(Iterator it, Object[] objArr, int i, int i2) {
        String str;
        if (!it.hasNext()) {
            str = "invalid buffersIterator";
        } else if (i2 < 0) {
            str = "negative shift";
        } else {
            if (i2 == 0) {
                return (Object[]) it.next();
            }
            Object[] objArrA0I = A0I(objArr);
            int i3 = (i >> i2) & 31;
            int i4 = i2 - 5;
            Object[] objArrA0H = A0H(it, (Object[]) objArrA0I[i3], i, i4);
            while (true) {
                objArrA0I[i3] = objArrA0H;
                i3++;
                if (i3 >= 32 || !it.hasNext()) {
                    return objArrA0I;
                }
                objArrA0H = A0H(it, (Object[]) objArrA0I[i3], 0, i4);
            }
        }
        throw AnonymousClass001.A0L(str);
    }

    private final Object[] A0I(Object[] objArr) {
        if (objArr == null) {
            return A0C();
        }
        if (A0B(objArr)) {
            return objArr;
        }
        Object[] objArrA0C = A0C();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        C14O.A0P(objArr, objArrA0C, 0, 0, length);
        return objArrA0C;
    }

    private final Object[] A0J(Object[] objArr, int i) {
        if (A0B(objArr)) {
            C14O.A0P(objArr, objArr, i, 0, 32 - i);
            return objArr;
        }
        Object[] objArrA0C = A0C();
        C14O.A0P(objArr, objArrA0C, i, 0, 32 - i);
        return objArrA0C;
    }

    private final Object[] A0K(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            throw AnonymousClass001.A0L("shift should be positive");
        }
        if (i2 != 0) {
            int i3 = (i >> i2) & 31;
            Object objA0K = A0K(AbstractC56225RyY.A1a(objArr, i3), i, i2 - 5);
            if (i3 < 31) {
                int i4 = i3 + 1;
                if (objArr[i4] != null) {
                    if (A0B(objArr)) {
                        Arrays.fill(objArr, i4, 32, (Object) null);
                    }
                    Object[] objArrA0C = A0C();
                    C14O.A0P(objArr, objArrA0C, 0, 0, i4);
                    objArr = objArrA0C;
                }
            }
            if (objA0K != objArr[i3]) {
                Object[] objArrA0I = A0I(objArr);
                objArrA0I[i3] = objA0K;
                return objArrA0I;
            }
        }
        return objArr;
    }

    private final Object[] A0L(Object[] objArr, Object[] objArr2, int i) {
        int iA06 = (ECF.A06(this) >> i) & 31;
        Object[] objArrA0I = A0I(objArr);
        if (i != 5) {
            objArr2 = A0L((Object[]) objArrA0I[iA06], objArr2, i - 5);
        }
        objArrA0I[iA06] = objArr2;
        return objArrA0I;
    }

    private final Object[] A0M(Object[] objArr, Object[][] objArr2, int i) {
        C09U c09uA00 = C09T.A00(objArr2);
        int i2 = i >> 5;
        int i3 = this.A00;
        Object[] objArrA0H = i2 < (1 << i3) ? A0H(c09uA00, objArr, i, i3) : A0I(objArr);
        while (c09uA00.hasNext()) {
            int i4 = this.A00 + 5;
            this.A00 = i4;
            objArrA0H = AbstractC56225RyY.A1Z(objArrA0H);
            objArrA0H[32] = this.A02;
            A0H(c09uA00, objArrA0H, 1 << i4, i4);
        }
        return objArrA0H;
    }

    @Override // p000X.C0NM
    public int A0N() {
        return this.A01;
    }

    @Override // p000X.C0NM
    public Object A0O(int i) {
        AbstractC58460THd.A00(i, size());
        ((AbstractList) this).modCount++;
        int iA00 = A00();
        if (i >= iA00) {
            return A04(this.A03, iA00, this.A00, i - iA00);
        }
        Object obj = this.A04[0];
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = obj;
        Object[] objArr = this.A03;
        C24750yX.A0F(objArr);
        A04(A0G(c57095Sdm, objArr, this.A00, i), iA00, this.A00, 0);
        return c57095Sdm.A00;
    }

    public final int A0P() {
        return ((AbstractList) this).modCount;
    }

    public InterfaceC60213UDv A0Q() {
        InterfaceC60213UDv s50;
        InterfaceC60213UDv interfaceC60213UDv;
        Object[] objArr = this.A03;
        if (objArr == this.A06 && this.A04 == this.A07) {
            interfaceC60213UDv = this.A05;
        } else {
            this.A02 = new C57378SmI();
            this.A06 = objArr;
            Object[] objArr2 = this.A04;
            this.A07 = objArr2;
            if (objArr != null) {
                s50 = new S50(objArr, objArr2, size(), this.A00);
            } else if (objArr2.length == 0) {
                interfaceC60213UDv = C56405S4z.A01;
            } else {
                s50 = new C56405S4z(AbstractC56224RyX.A1b(objArr2, size()));
            }
            interfaceC60213UDv = s50;
        }
        this.A05 = interfaceC60213UDv;
        return interfaceC60213UDv;
    }

    public final boolean A0R(Function1 function1) {
        int iA02;
        int i;
        Object[] objArrA0K;
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = null;
        if (this.A03 == null) {
            iA02 = A02(c57095Sdm, function1, iA0F);
        } else {
            AbstractC59771TxN abstractC59771TxNA03 = A03(0);
            while (abstractC59771TxNA03.hasNext()) {
                Object[] objArr = (Object[]) abstractC59771TxNA03.next();
                int i2 = 0;
                Object[] objArrA0I = objArr;
                int iA01 = 32;
                boolean z = false;
                do {
                    Object obj = objArr[i2];
                    if (AbstractC165627oS.A1Z(obj, function1)) {
                        if (!z) {
                            objArrA0I = A0I(objArr);
                            z = true;
                            iA01 = i2;
                        }
                    } else if (z) {
                        objArrA0I[iA01] = obj;
                        iA01++;
                    }
                    i2++;
                } while (i2 < 32);
                c57095Sdm.A00 = objArrA0I;
                if (iA01 != 32) {
                    int iPreviousIndex = abstractC59771TxNA03.previousIndex() << 5;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    while (abstractC59771TxNA03.hasNext()) {
                        iA01 = A01(c57095Sdm, arrayListA0t2, arrayListA0t, function1, (Object[]) abstractC59771TxNA03.next(), 32, iA01);
                    }
                    int iA012 = A01(c57095Sdm, arrayListA0t2, arrayListA0t, function1, this.A04, iA0F, iA01);
                    Object obj2 = c57095Sdm.A00;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    Object[] objArr2 = (Object[]) obj2;
                    C14O.A0O(objArr2, iA012, 32);
                    boolean zIsEmpty = arrayListA0t.isEmpty();
                    Object[] objArrA0H = this.A03;
                    if (zIsEmpty) {
                        C24750yX.A0F(objArrA0H);
                    } else {
                        objArrA0H = A0H(arrayListA0t.iterator(), objArrA0H, iPreviousIndex, this.A00);
                    }
                    int size2 = iPreviousIndex + (arrayListA0t.size() << 5);
                    if ((size2 & 31) != 0) {
                        throw AnonymousClass001.A0L("invalid size");
                    }
                    if (size2 == 0) {
                        this.A00 = 0;
                        objArrA0K = null;
                    } else {
                        int i3 = size2 - 1;
                        while (true) {
                            i = this.A00;
                            if ((i3 >> i) != 0) {
                                break;
                            }
                            this.A00 = i - 5;
                            Object[] objArr3 = objArrA0H[0];
                            C24750yX.A0K(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                            objArrA0H = objArr3;
                        }
                        objArrA0K = A0K(objArrA0H, i3, i);
                    }
                    this.A03 = objArrA0K;
                    this.A04 = objArr2;
                    this.A01 = size2 + iA012;
                    ((AbstractList) this).modCount++;
                    return true;
                }
            }
            iA02 = A02(c57095Sdm, function1, iA0F);
            if (iA02 == 0) {
                A09(this.A03, size(), this.A00);
            }
        }
        if (iA02 == iA0F) {
            return false;
        }
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        if (iA0F >= 32) {
            Object[] objArrA1Z = AbstractC56225RyY.A1Z(obj);
            objArrA1Z[32] = this.A02;
            A0A(this.A03, this.A04, objArrA1Z);
            return true;
        }
        Object[] objArrA0I = A0I(this.A04);
        objArrA0I[iA0F] = obj;
        this.A04 = objArrA0I;
        this.A01 = size() + 1;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        Object[] objArrA0C;
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        Iterator<E> it = collection.iterator();
        if (32 - iA0F >= collection.size()) {
            objArrA0C = A0I(this.A04);
            A08(it, objArrA0C, iA0F);
        } else {
            int size2 = ((collection.size() + iA0F) - 1) / 32;
            Object[][] objArr = new Object[size2][];
            Object[] objArrA0I = A0I(this.A04);
            A08(it, objArrA0I, iA0F);
            objArr[0] = objArrA0I;
            for (int i = 1; i < size2; i++) {
                Object[] objArrA0C2 = A0C();
                A08(it, objArrA0C2, 0);
                objArr[i] = objArrA0C2;
            }
            this.A03 = A0M(this.A03, objArr, A00());
            objArrA0C = A0C();
            A08(it, objArrA0C, 0);
        }
        this.A04 = objArrA0C;
        this.A01 = AbstractC56224RyX.A0D(collection, size());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        Object[] objArrA1a;
        AbstractC58460THd.A00(i, size());
        if (A00() <= i) {
            objArrA1a = this.A04;
        } else {
            objArrA1a = this.A03;
            C24750yX.A0F(objArrA1a);
            for (int i2 = this.A00; i2 > 0; i2 -= 5) {
                objArrA1a = AbstractC56225RyY.A1a(objArrA1a, (i >> i2) & 31);
            }
        }
        return objArrA1a[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        AbstractC58460THd.A01(i, size());
        int size = size();
        C56404S4y c56404S4y = new C56404S4y();
        ((AbstractC59771TxN) c56404S4y).A00 = i;
        ((AbstractC59771TxN) c56404S4y).A01 = size;
        c56404S4y.A02 = this;
        c56404S4y.A00 = ((AbstractList) this).modCount;
        c56404S4y.A01 = -1;
        C56404S4y.A01(c56404S4y);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56404S4y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        return A0R(C59831TyN.A00(collection, 37));
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        AbstractC58460THd.A00(i, size());
        if (A00() > i) {
            C57095Sdm c57095Sdm = new C57095Sdm();
            c57095Sdm.A00 = null;
            Object[] objArr = this.A03;
            C24750yX.A0F(objArr);
            this.A03 = A0E(c57095Sdm, obj, objArr, this.A00, i);
            return c57095Sdm.A00;
        }
        Object[] objArrA0I = A0I(this.A04);
        if (objArrA0I != this.A04) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrA0I[i2];
        objArrA0I[i2] = obj;
        this.A04 = objArrA0I;
        return obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        AbstractC58460THd.A01(i, size());
        if (i == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iA00 = A00();
        if (i >= iA00) {
            A05(obj, this.A03, i - iA00);
            return;
        }
        C57095Sdm c57095Sdm = new C57095Sdm();
        c57095Sdm.A00 = null;
        Object[] objArr = this.A03;
        C24750yX.A0F(objArr);
        A05(c57095Sdm.A00, A0D(c57095Sdm, obj, objArr, this.A00, i), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        Object[] objArrA0C;
        AbstractC58460THd.A01(i, size());
        if (i == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int iA0D = (AbstractC56224RyX.A0D(collection, size() - i2) - 1) / 32;
        if (iA0D == 0) {
            A00();
            int i3 = i & 31;
            int iA0D2 = (AbstractC56224RyX.A0D(collection, i) - 1) & 31;
            Object[] objArr = this.A04;
            objArrA0C = A0I(objArr);
            int i4 = iA0D2 + 1;
            int size = size();
            C14O.A0P(objArr, objArrA0C, i4, i3, AbstractC56225RyY.A0F(size, size));
            A08(collection.iterator(), objArrA0C, i3);
        } else {
            Object[][] objArr2 = new Object[iA0D][];
            int size2 = size();
            int iA0F = AbstractC56225RyY.A0F(size2, size2);
            int iA0D3 = AbstractC56224RyX.A0D(collection, size());
            int iA0F2 = AbstractC56225RyY.A0F(iA0D3, iA0D3);
            if (i >= A00()) {
                objArrA0C = A0C();
                A06(collection, this.A04, objArrA0C, objArr2, i, iA0F, iA0D);
            } else if (iA0F2 > iA0F) {
                int i5 = iA0F2 - iA0F;
                objArrA0C = A0J(this.A04, i5);
                A07(collection, objArrA0C, objArr2, i, i5, iA0D);
            } else {
                Object[] objArr3 = this.A04;
                objArrA0C = A0C();
                int i6 = iA0F - iA0F2;
                C14O.A0P(objArr3, objArrA0C, 0, i6, iA0F);
                int i7 = 32 - i6;
                Object[] objArrA0J = A0J(this.A04, i7);
                int i8 = iA0D - 1;
                objArr2[i8] = objArrA0J;
                A07(collection, objArrA0J, objArr2, i, i7, i8);
            }
            this.A03 = A0M(this.A03, objArr2, i2);
        }
        this.A04 = objArrA0C;
        this.A01 = AbstractC56224RyX.A0D(collection, size());
        return true;
    }
}
