package p000X;

/* loaded from: classes11.dex */
public abstract class TH5 {
    public int A00;
    public Object[] A01;

    public TH5(int i) {
        this.A01 = i == 0 ? T8O.A01 : new Object[i];
    }

    public final Object A01(int i) {
        if (i >= 0 && i < this.A00) {
            return this.A01[i];
        }
        A02(i);
        throw C0RU.createAndThrow();
    }

    public final void A02(int i) {
        THX.A01(AbstractC10760Rg.A0C(i, this.A00 - 1, "Index ", " must be in 0.."));
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TH5)) {
            return false;
        }
        TH5 th5 = (TH5) obj;
        int i = th5.A00;
        int i2 = this.A00;
        if (i != i2) {
            return false;
        }
        Object[] objArr = this.A01;
        Object[] objArr2 = th5.A01;
        C066307b c066307bA09 = AbstractC066207a.A09(0, i2);
        int i3 = c066307bA09.A00;
        int i4 = c066307bA09.A01;
        if (i3 <= i4) {
            while (AbstractC56224RyX.A1U(objArr[i3], objArr2, i3)) {
                if (i3 != i4) {
                    i3++;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.A01;
        int i = this.A00;
        int iA03 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iA03 += AnonymousClass001.A03(objArr[i2]) * 31;
        }
        return iA03;
    }

    public String toString() {
        U3P u3pA00 = U3P.A00(this, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        Object[] objArr = this.A01;
        int i = this.A00;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sbA0k.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sbA0k.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sbA0k.append((CharSequence) ", ");
            }
            sbA0k.append((CharSequence) u3pA00.invoke(obj));
            i2++;
        }
        return C24750yX.A03(sbA0k);
    }
}
