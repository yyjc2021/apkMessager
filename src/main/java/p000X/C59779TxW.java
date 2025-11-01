package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.TxW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59779TxW implements RandomAccess {
    public int A00 = 0;
    public Object[] A01;
    public List A02;

    public C59779TxW(Object[] objArr) {
        this.A01 = objArr;
    }

    public static int A00(C59779TxW c59779TxW) {
        return c59779TxW.A07().size();
    }

    public static C59779TxW A01() {
        return new C59779TxW(new AbstractC58722TbZ[16]);
    }

    public static C59779TxW A02(Object[] objArr) {
        return new C59779TxW(objArr);
    }

    public static AbstractC58722TbZ A03(C59779TxW c59779TxW, int i) {
        return (AbstractC58722TbZ) c59779TxW.A06(i - 1);
    }

    public static final void A04(C59779TxW c59779TxW, int i) {
        Object[] objArr = c59779TxW.A01;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        c59779TxW.A01 = objArr2;
    }

    public final int A05() {
        return this.A00;
    }

    public final Object A06(int i) {
        Object[] objArr = this.A01;
        Object obj = objArr[i];
        int i2 = this.A00;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.A00 - 1;
        this.A00 = i4;
        objArr[i4] = null;
        return obj;
    }

    public final List A07() {
        List list = this.A02;
        if (list != null) {
            return list;
        }
        C59768TxK c59768TxK = new C59768TxK();
        c59768TxK.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c59768TxK;
        return c59768TxK;
    }

    public final void A08() {
        Object[] objArr = this.A01;
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.A00 = 0;
    }

    public final void A09(int i, int i2) {
        if (i2 > i) {
            int i3 = this.A00;
            if (i2 < i3) {
                Object[] objArr = this.A01;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.A00;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.A01[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.A00 = i5;
        }
    }

    public final void A0A(int i, Object obj) {
        int i2 = this.A00 + 1;
        if (this.A01.length < i2) {
            A04(this, i2);
        }
        Object[] objArr = this.A01;
        int i3 = this.A00;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.A00++;
    }

    public final void A0B(C59779TxW c59779TxW, int i) {
        int i2 = c59779TxW.A00;
        if (i2 != 0) {
            int i3 = this.A00 + i2;
            if (this.A01.length < i3) {
                A04(this, i3);
            }
            Object[] objArr = this.A01;
            int i4 = this.A00;
            if (i != i4) {
                System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
            }
            System.arraycopy(c59779TxW.A01, 0, objArr, i, i2);
            this.A00 += i2;
        }
    }

    public final void A0C(Comparator comparator) {
        Object[] objArr = this.A01;
        int i = this.A00;
        C24750yX.A0G(objArr, 0);
        Arrays.sort(objArr, 0, i, comparator);
    }

    public final boolean A0D(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.A00 + size;
        if (this.A01.length < i3) {
            A04(this, i3);
        }
        Object[] objArr = this.A01;
        int i4 = this.A00;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.A00 += size;
        return true;
    }

    public final boolean A0E(Object obj) {
        int i = this.A00 + 1;
        if (this.A01.length < i) {
            A04(this, i);
        }
        Object[] objArr = this.A01;
        int i2 = this.A00;
        objArr[i2] = obj;
        this.A00 = i2 + 1;
        return true;
    }

    public final boolean A0F(Object obj) {
        int i = this.A00 - 1;
        if (i >= 0) {
            for (int i2 = 0; !C24750yX.areEqual(this.A01[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A0G(Object obj) {
        Object[] objArr = this.A01;
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (AbstractC56224RyX.A1U(obj, objArr, i2)) {
                if (i2 < 0) {
                    return false;
                }
                A06(i2);
                return true;
            }
        }
        return false;
    }
}
