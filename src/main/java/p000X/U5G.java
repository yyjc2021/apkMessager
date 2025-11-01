package p000X;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public final class U5G extends AbstractC59772TxO implements ListIterator, C0SI {
    public int A00;
    public int A01;
    public C59926Tzz A02;
    public U5F A03;

    public static final void A00(U5G u5g) {
        if (u5g.A00 != u5g.A02.A0P()) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void A01(U5G u5g) {
        U5F u5f;
        C59926Tzz c59926Tzz = u5g.A02;
        Object[] objArr = c59926Tzz.A04;
        if (objArr == null) {
            u5f = null;
        } else {
            int iA06 = ECF.A06(c59926Tzz) & (-32);
            int i = ((AbstractC59772TxO) u5g).A00;
            if (i > iA06) {
                i = iA06;
            }
            int i2 = (c59926Tzz.A00 / 5) + 1;
            U5F u5f2 = u5g.A03;
            if (u5f2 != null) {
                ((AbstractC59772TxO) u5f2).A00 = i;
                ((AbstractC59772TxO) u5f2).A01 = iA06;
                u5f2.A00 = i2;
                Object[] objArr2 = u5f2.A02;
                if (objArr2.length < i2) {
                    objArr2 = new Object[i2];
                    u5f2.A02 = objArr2;
                }
                objArr2[0] = objArr;
                ?? r1 = i == iA06 ? 1 : 0;
                u5f2.A01 = r1;
                U5F.A00(u5f2, i - r1, 1);
                return;
            }
            u5f = new U5F(objArr, i, iA06, i2);
        }
        u5g.A03 = u5f;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        Object[] objArr;
        A00(this);
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        int i = super.A00;
        int i2 = i - 1;
        this.A01 = i2;
        U5F u5f = this.A03;
        if (u5f == null) {
            objArr = this.A02.A05;
            super.A00 = i2;
        } else {
            int i3 = ((AbstractC59772TxO) u5f).A01;
            if (i <= i3) {
                super.A00 = i2;
                return u5f.previous();
            }
            objArr = this.A02.A05;
            super.A00 = i2;
            i2 -= i3;
        }
        return objArr[i2];
    }
}
