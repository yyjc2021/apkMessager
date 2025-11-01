package p000X;

import java.util.Comparator;

/* renamed from: X.5jy */
/* loaded from: classes4.dex */
public abstract class AbstractC119365jy {
    public static final AbstractC119365jy A00 = new AbstractC119365jy() { // from class: X.5jz
    };
    public static final AbstractC119365jy A02 = new C119385k0(-1);
    public static final AbstractC119365jy A01 = new C119385k0(1);

    public int A00() {
        if (this instanceof C119375jz) {
            return 0;
        }
        return ((C119385k0) this).A00;
    }

    public AbstractC119365jy A01(int left, int right) {
        return this instanceof C119375jz ? left == right ? A00 : left < right ? A02 : A01 : this;
    }

    public AbstractC119365jy A02(Comparable left, Comparable right) {
        if (!(this instanceof C119375jz)) {
            return this;
        }
        int iCompareTo = left.compareTo(right);
        return iCompareTo < 0 ? A02 : iCompareTo > 0 ? A01 : A00;
    }

    public AbstractC119365jy A03(Object left, Object right, Comparator comparator) {
        if (this instanceof C119385k0) {
            return this;
        }
        int iCompare = comparator.compare(left, right);
        return iCompare < 0 ? A02 : iCompare > 0 ? A01 : A00;
    }

    public AbstractC119365jy A04(boolean left, boolean right) {
        return this instanceof C119385k0 ? this : left == right ? A00 : left ? A01 : A02;
    }

    public AbstractC119365jy A05(boolean left, boolean right) {
        return this instanceof C119385k0 ? this : right == left ? A00 : right ? A01 : A02;
    }
}
