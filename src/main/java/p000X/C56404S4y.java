package p000X;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* renamed from: X.S4y */
/* loaded from: classes11.dex */
public final class C56404S4y extends AbstractC59771TxN implements ListIterator, C0SI {
    public int A00;
    public int A01;
    public C59925Tzy A02;
    public C56403S4x A03;

    public static final void A00(C56404S4y c56404S4y) {
        if (c56404S4y.A00 != c56404S4y.A02.A0P()) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void A01(C56404S4y c56404S4y) {
        C56403S4x c56403S4x;
        C59925Tzy c59925Tzy = c56404S4y.A02;
        Object[] objArr = c59925Tzy.A03;
        if (objArr == null) {
            c56403S4x = null;
        } else {
            int iA06 = ECF.A06(c59925Tzy) & (-32);
            int i = ((AbstractC59771TxN) c56404S4y).A00;
            if (i > iA06) {
                i = iA06;
            }
            int i2 = (c59925Tzy.A00 / 5) + 1;
            C56403S4x c56403S4x2 = c56404S4y.A03;
            if (c56403S4x2 != null) {
                ((AbstractC59771TxN) c56403S4x2).A00 = i;
                ((AbstractC59771TxN) c56403S4x2).A01 = iA06;
                c56403S4x2.A00 = i2;
                Object[] objArr2 = c56403S4x2.A02;
                if (objArr2.length < i2) {
                    objArr2 = new Object[i2];
                    c56403S4x2.A02 = objArr2;
                }
                objArr2[0] = objArr;
                ?? r1 = i == iA06 ? 1 : 0;
                c56403S4x2.A01 = r1;
                C56403S4x.A00(c56403S4x2, i - r1, 1);
                return;
            }
            c56403S4x = new C56403S4x(objArr, i, iA06, i2);
        }
        c56404S4y.A03 = c56403S4x;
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
        C56403S4x c56403S4x = this.A03;
        if (c56403S4x == null) {
            objArr = this.A02.A04;
            super.A00 = i2;
        } else {
            int i3 = ((AbstractC59771TxN) c56403S4x).A01;
            if (i <= i3) {
                super.A00 = i2;
                return c56403S4x.previous();
            }
            objArr = this.A02.A04;
            super.A00 = i2;
            i2 -= i3;
        }
        return objArr[i2];
    }
}
