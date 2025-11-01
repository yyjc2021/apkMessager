package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzz */
/* loaded from: classes11.dex */
public final class C59926Tzz<E> extends C0NM<E> implements InterfaceC60217UDz<E> {
    public int A00;
    public int A01;
    public InterfaceC60214UDw A02;
    public C57731SuC A03;
    public Object[] A04;
    public Object[] A05;
    public Object[] A06;
    public Object[] A07;

    private final int A00() {
        if (size() <= 32) {
            return 0;
        }
        return ECF.A06(this) & (-32);
    }

    private final int A01(List list, List list2, Function1 function1, C57117Sek c57117Sek, Object[] objArr, int i, int i2) {
        if (A0B(objArr)) {
            list.add(objArr);
        }
        Object obj = c57117Sek.A00;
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
        c57117Sek.A00 = objArrA0C;
        if (objArr2 != objArrA0C) {
            list2.add(objArr2);
        }
        return i2;
    }

    private final int A02(Function1 function1, C57117Sek c57117Sek, int i) {
        Object[] objArr = this.A05;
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
        c57117Sek.A00 = objArrA0I;
        if (i2 == i) {
            return i;
        }
        C24750yX.A0K(objArrA0I, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        C14O.A0O(objArrA0I, i2, i);
        this.A05 = objArrA0I;
        this.A01 = size() - (i - i2);
        return i2;
    }

    private final Object A03(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        if (size == 1) {
            Object obj = this.A05[0];
            A09(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.A05;
        Object obj2 = objArr2[i3];
        Object[] objArrA0I = A0I(objArr2);
        C14O.A0P(objArr2, objArrA0I, i3, i3 + 1, size);
        objArrA0I[size - 1] = null;
        this.A04 = objArr;
        this.A05 = objArrA0I;
        this.A01 = (i + size) - 1;
        this.A00 = i2;
        return obj2;
    }

    private final AbstractC59772TxO A04(int i) {
        if (this.A04 == null) {
            throw AnonymousClass001.A0O();
        }
        int iA00 = A00() >> 5;
        TIU.A01(i, iA00);
        int i2 = this.A00;
        if (i2 != 0) {
            int i3 = i2 / 5;
            Object[] objArr = this.A04;
            C24750yX.A0F(objArr);
            return new U5F(objArr, i, iA00, i3);
        }
        Object[] objArr2 = this.A04;
        C24750yX.A0F(objArr2);
        U5D u5d = new U5D();
        ((AbstractC59772TxO) u5d).A00 = i;
        u5d.A01 = 1;
        u5d.A00 = objArr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5d;
    }

    private final void A05(Object obj, Object[] objArr, int i) {
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        Object[] objArrA0I = A0I(this.A05);
        if (iA0F < 32) {
            C14O.A0P(this.A05, objArrA0I, i + 1, i, iA0F);
            objArrA0I[i] = obj;
            this.A04 = objArr;
            this.A05 = objArrA0I;
            this.A01 = size() + 1;
            return;
        }
        Object[] objArr2 = this.A05;
        Object obj2 = objArr2[31];
        C14O.A0P(objArr2, objArrA0I, i + 1, i, 31);
        objArrA0I[i] = obj;
        Object[] objArrA1Z = AbstractC56225RyY.A1Z(obj2);
        objArrA1Z[32] = this.A03;
        A0A(objArr, objArrA0I, objArrA1Z);
    }

    private final void A06(Collection collection, Object[] objArr, Object[] objArr2, Object[][] objArr3, int i, int i2, int i3) {
        Object[] objArrA0C;
        if (i3 < 1) {
            throw C18N.A0k();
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
        if (this.A04 == null) {
            throw AnonymousClass001.A0O();
        }
        int i4 = i >> 5;
        int i5 = i3;
        Object[] objArrA0J = objArr4;
        AbstractC59772TxO abstractC59772TxOA04 = A04(A00() >> 5);
        while (true) {
            int iPreviousIndex = abstractC59772TxOA04.previousIndex();
            objArr3 = (Object[]) abstractC59772TxOA04.previous();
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
            this.A04 = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.A05 = objArr;
            this.A01 = i;
        } else {
            C57117Sek c57117Sek = new C57117Sek();
            c57117Sek.A00 = null;
            C24750yX.A0F(objArr);
            Object[] objArrA0G = A0G(c57117Sek, objArr, i2, i);
            C24750yX.A0F(objArrA0G);
            Object obj = c57117Sek.A00;
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            this.A05 = (Object[]) obj;
            this.A01 = i;
            if (objArrA0G[1] == null) {
                this.A04 = (Object[]) objArrA0G[0];
                i2 -= 5;
            } else {
                this.A04 = objArrA0G;
            }
        }
        this.A00 = i2;
    }

    private final void A0A(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.A00;
        if (size > (1 << i)) {
            Object[] objArrA1Z = AbstractC56225RyY.A1Z(objArr);
            objArrA1Z[32] = this.A03;
            this.A04 = A0L(objArrA1Z, objArr2, i + 5);
            this.A05 = objArr3;
            this.A00 += 5;
        } else {
            if (objArr == null) {
                this.A04 = objArr2;
            } else {
                this.A04 = A0L(objArr, objArr2, i);
            }
            this.A05 = objArr3;
        }
        this.A01 = size() + 1;
    }

    private final boolean A0B(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.A03;
    }

    private final Object[] A0C() {
        Object[] objArr = new Object[33];
        objArr[32] = this.A03;
        return objArr;
    }

    private final Object[] A0D(Object obj, C57117Sek c57117Sek, Object[] objArr, int i, int i2) {
        Object obj2;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            c57117Sek.A00 = objArr[31];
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
            objArrA0I2[i3] = A0D(obj, c57117Sek, objArr2, i4, i2);
            i3++;
            if (i3 >= 32 || (obj2 = objArrA0I2[i3]) == null) {
                return objArrA0I2;
            }
            objArr2 = (Object[]) obj2;
            i2 = 0;
            obj = c57117Sek.A00;
        }
    }

    private final Object[] A0E(Object obj, C57117Sek c57117Sek, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrA0I = A0I(objArr);
        if (i != 0) {
            Object obj2 = objArrA0I[i3];
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA0I[i3] = A0E(obj, c57117Sek, (Object[]) obj2, i - 5, i2);
            return objArrA0I;
        }
        if (objArrA0I != objArr) {
            ((AbstractList) this).modCount++;
        }
        c57117Sek.A00 = objArrA0I[i3];
        objArrA0I[i3] = obj;
        return objArrA0I;
    }

    private final Object[] A0F(Iterator it, Object[] objArr, int i, int i2) {
        if (!it.hasNext()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (i2 < 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrA0I = A0I(objArr);
        int i3 = (i >> i2) & 31;
        int i4 = i2 - 5;
        Object[] objArrA0F = A0F(it, (Object[]) objArrA0I[i3], i, i4);
        while (true) {
            objArrA0I[i3] = objArrA0F;
            i3++;
            if (i3 >= 32 || !it.hasNext()) {
                return objArrA0I;
            }
            objArrA0F = A0F(it, (Object[]) objArrA0I[i3], 0, i4);
        }
    }

    private final Object[] A0G(C57117Sek c57117Sek, Object[] objArr, int i, int i2) {
        Object[] objArrA0G;
        int i3 = ((i2 - 1) >> i) & 31;
        if (i != 5) {
            objArrA0G = A0G(c57117Sek, AbstractC56225RyY.A1a(objArr, i3), i - 5, i2);
            if (objArrA0G == null) {
            }
            Object[] objArrA0I = A0I(objArr);
            objArrA0I[i3] = objArrA0G;
            return objArrA0I;
        }
        c57117Sek.A00 = objArr[i3];
        objArrA0G = null;
        if (i3 == 0) {
            return null;
        }
        Object[] objArrA0I2 = A0I(objArr);
        objArrA0I2[i3] = objArrA0G;
        return objArrA0I2;
    }

    private final Object[] A0H(C57117Sek c57117Sek, Object[] objArr, int i, int i2) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] objArrA0I = A0I(objArr);
            C14O.A0P(objArr, objArrA0I, i3, i3 + 1, 32);
            objArrA0I[31] = c57117Sek.A00;
            c57117Sek.A00 = obj;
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
                objArrA0I2[iA00] = A0H(c57117Sek, (Object[]) obj2, i4, 0);
                if (iA00 == i5) {
                    break;
                }
                iA00--;
            }
        }
        Object obj3 = objArrA0I2[i3];
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrA0I2[i3] = A0H(c57117Sek, (Object[]) obj3, i4, i2);
        return objArrA0I2;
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
            throw C18N.A0k();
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
        Object[] objArrA0F = i2 < (1 << i3) ? A0F(c09uA00, objArr, i, i3) : A0I(objArr);
        while (c09uA00.hasNext()) {
            int i4 = this.A00 + 5;
            this.A00 = i4;
            objArrA0F = AbstractC56225RyY.A1Z(objArrA0F);
            objArrA0F[32] = this.A03;
            A0F(c09uA00, objArrA0F, 1 << i4, i4);
        }
        return objArrA0F;
    }

    @Override // p000X.C0NM
    public int A0N() {
        return this.A01;
    }

    @Override // p000X.C0NM
    public Object A0O(int i) {
        TIU.A00(i, size());
        ((AbstractList) this).modCount++;
        int iA00 = A00();
        if (i >= iA00) {
            return A03(this.A04, iA00, this.A00, i - iA00);
        }
        Object obj = this.A05[0];
        C57117Sek c57117Sek = new C57117Sek();
        c57117Sek.A00 = obj;
        Object[] objArr = this.A04;
        C24750yX.A0F(objArr);
        A03(A0H(c57117Sek, objArr, this.A00, i), iA00, this.A00, 0);
        return c57117Sek.A00;
    }

    public final int A0P() {
        return ((AbstractList) this).modCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC60217UDz
    public InterfaceC60214UDw ACU() {
        U5I u5i;
        U5I u5i2;
        Object[] objArr = this.A04;
        if (objArr == this.A06 && this.A05 == this.A07) {
            u5i2 = this.A02;
        } else {
            this.A03 = new C57731SuC();
            this.A06 = objArr;
            Object[] objArr2 = this.A05;
            this.A07 = objArr2;
            if (objArr != null) {
                u5i = new U5I(objArr, objArr2, size(), this.A00);
            } else if (objArr2.length == 0) {
                u5i2 = U5H.A01;
            } else {
                Object[] objArrA1b = AbstractC56224RyX.A1b(objArr2, size());
                U5H u5h = new U5H();
                u5h.A00 = objArrA1b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u5i = u5h;
            }
            u5i2 = u5i;
        }
        this.A02 = u5i2;
        return u5i2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        if (iA0F >= 32) {
            Object[] objArrA1Z = AbstractC56225RyY.A1Z(obj);
            objArrA1Z[32] = this.A03;
            A0A(this.A04, this.A05, objArrA1Z);
            return true;
        }
        Object[] objArrA0I = A0I(this.A05);
        objArrA0I[iA0F] = obj;
        this.A05 = objArrA0I;
        this.A01 = size() + 1;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        Object[] objArrA0C;
        C24750yX.A0G(collection, 0);
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        Iterator<E> it = collection.iterator();
        if (32 - iA0F >= collection.size()) {
            objArrA0C = A0I(this.A05);
            A08(it, objArrA0C, iA0F);
        } else {
            int size2 = ((collection.size() + iA0F) - 1) / 32;
            Object[][] objArr = new Object[size2][];
            Object[] objArrA0I = A0I(this.A05);
            A08(it, objArrA0I, iA0F);
            objArr[0] = objArrA0I;
            for (int i = 1; i < size2; i++) {
                Object[] objArrA0C2 = A0C();
                A08(it, objArrA0C2, 0);
                objArr[i] = objArrA0C2;
            }
            this.A04 = A0M(this.A04, objArr, A00());
            objArrA0C = A0C();
            A08(it, objArrA0C, 0);
        }
        this.A05 = objArrA0C;
        this.A01 = AbstractC56224RyX.A0D(collection, size());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        Object[] objArrA1a;
        TIU.A00(i, size());
        if (A00() <= i) {
            objArrA1a = this.A05;
        } else {
            objArrA1a = this.A04;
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
        TIU.A01(i, size());
        int size = size();
        U5G u5g = new U5G();
        ((AbstractC59772TxO) u5g).A00 = i;
        ((AbstractC59772TxO) u5g).A01 = size;
        u5g.A02 = this;
        u5g.A00 = ((AbstractList) this).modCount;
        u5g.A01 = -1;
        U5G.A01(u5g);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iA02;
        int i;
        Object[] objArrA0K;
        C24750yX.A0G(collection, 0);
        HV9 hv9 = new HV9(collection, 12);
        int size = size();
        int iA0F = AbstractC56225RyY.A0F(size, size);
        C57117Sek c57117Sek = new C57117Sek();
        c57117Sek.A00 = null;
        if (this.A04 == null) {
            iA02 = A02(hv9, c57117Sek, iA0F);
        } else {
            AbstractC59772TxO abstractC59772TxOA04 = A04(0);
            while (abstractC59772TxOA04.hasNext()) {
                Object[] objArr = (Object[]) abstractC59772TxOA04.next();
                int i2 = 0;
                Object[] objArrA0I = objArr;
                int iA01 = 32;
                boolean z = false;
                do {
                    Object obj = objArr[i2];
                    if (AnonymousClass001.A1U(hv9.invoke(obj))) {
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
                c57117Sek.A00 = objArrA0I;
                if (iA01 != 32) {
                    int iPreviousIndex = abstractC59772TxOA04.previousIndex() << 5;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    while (abstractC59772TxOA04.hasNext()) {
                        iA01 = A01(arrayListA0t2, arrayListA0t, hv9, c57117Sek, (Object[]) abstractC59772TxOA04.next(), 32, iA01);
                    }
                    int iA012 = A01(arrayListA0t2, arrayListA0t, hv9, c57117Sek, this.A05, iA0F, iA01);
                    Object obj2 = c57117Sek.A00;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    Object[] objArr2 = (Object[]) obj2;
                    C14O.A0O(objArr2, iA012, 32);
                    boolean zIsEmpty = arrayListA0t.isEmpty();
                    Object[] objArrA0F = this.A04;
                    if (zIsEmpty) {
                        C24750yX.A0F(objArrA0F);
                    } else {
                        objArrA0F = A0F(arrayListA0t.iterator(), objArrA0F, iPreviousIndex, this.A00);
                    }
                    int size2 = iPreviousIndex + (arrayListA0t.size() << 5);
                    if ((size2 & 31) != 0) {
                        throw C18N.A0k();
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
                            Object[] objArr3 = objArrA0F[0];
                            C24750yX.A0K(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                            objArrA0F = objArr3;
                        }
                        objArrA0K = A0K(objArrA0F, i3, i);
                    }
                    this.A04 = objArrA0K;
                    this.A05 = objArr2;
                    this.A01 = size2 + iA012;
                    ((AbstractList) this).modCount++;
                    return true;
                }
            }
            iA02 = A02(hv9, c57117Sek, iA0F);
            if (iA02 == 0) {
                A09(this.A04, size(), this.A00);
            }
        }
        if (iA02 == iA0F) {
            return false;
        }
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        TIU.A00(i, size());
        if (A00() > i) {
            C57117Sek c57117Sek = new C57117Sek();
            c57117Sek.A00 = null;
            Object[] objArr = this.A04;
            C24750yX.A0F(objArr);
            this.A04 = A0E(obj, c57117Sek, objArr, this.A00, i);
            return c57117Sek.A00;
        }
        Object[] objArrA0I = A0I(this.A05);
        if (objArrA0I != this.A05) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrA0I[i2];
        objArrA0I[i2] = obj;
        this.A05 = objArrA0I;
        return obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        TIU.A01(i, size());
        if (i == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iA00 = A00();
        if (i >= iA00) {
            A05(obj, this.A04, i - iA00);
            return;
        }
        C57117Sek c57117Sek = new C57117Sek();
        c57117Sek.A00 = null;
        Object[] objArr = this.A04;
        C24750yX.A0F(objArr);
        A05(c57117Sek.A00, A0D(obj, c57117Sek, objArr, this.A00, i), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        Object[] objArrA0C;
        C24750yX.A0G(collection, 1);
        TIU.A01(i, size());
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
            Object[] objArr = this.A05;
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
                A06(collection, this.A05, objArrA0C, objArr2, i, iA0F, iA0D);
            } else if (iA0F2 > iA0F) {
                int i5 = iA0F2 - iA0F;
                objArrA0C = A0J(this.A05, i5);
                A07(collection, objArrA0C, objArr2, i, i5, iA0D);
            } else {
                Object[] objArr3 = this.A05;
                objArrA0C = A0C();
                int i6 = iA0F - iA0F2;
                C14O.A0P(objArr3, objArrA0C, 0, i6, iA0F);
                int i7 = 32 - i6;
                Object[] objArrA0J = A0J(this.A05, i7);
                int i8 = iA0D - 1;
                objArr2[i8] = objArrA0J;
                A07(collection, objArrA0J, objArr2, i, i7, i8);
            }
            this.A04 = A0M(this.A04, objArr2, i2);
        }
        this.A05 = objArrA0C;
        this.A01 = AbstractC56224RyX.A0D(collection, size());
        return true;
    }
}
