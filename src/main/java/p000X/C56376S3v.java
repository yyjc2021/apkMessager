package p000X;

/* renamed from: X.S3v, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56376S3v extends TH5 {
    public C56376S3v() {
        super(16);
    }

    public static final void A00(C56376S3v c56376S3v, Object[] objArr, int i) {
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        C14O.A0P(objArr, objArr2, 0, 0, length);
        c56376S3v.A01 = objArr2;
    }

    public final Object A03(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A00)) {
            A02(i);
            throw C0RU.createAndThrow();
        }
        Object[] objArr = this.A01;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.A00 - 1;
        this.A00 = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void A04() {
        C14O.A0O(this.A01, 0, this.A00);
        this.A00 = 0;
    }

    public final void A05(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.A00) || i2 < 0 || i2 > i3) {
            THX.A01(AbstractC10760Rg.A0s("Start (", ") and end (", ") must be in 0..", i, i2, this.A00));
        } else {
            if (i2 >= i) {
                if (i2 != i) {
                    if (i2 < i3) {
                        Object[] objArr = this.A01;
                        C14O.A0P(objArr, objArr, i, i2, i3);
                    }
                    int i4 = this.A00;
                    int i5 = i4 - (i2 - i);
                    C14O.A0O(this.A01, i5, i4);
                    this.A00 = i5;
                    return;
                }
                return;
            }
            THX.A00(AbstractC10760Rg.A0g("Start (", ") is more than end (", ')', i, i2));
        }
        throw C0RU.createAndThrow();
    }

    public final void A06(Object obj) {
        int i = this.A00 + 1;
        Object[] objArr = this.A01;
        if (objArr.length < i) {
            A00(this, objArr, i);
        }
        Object[] objArr2 = this.A01;
        int i2 = this.A00;
        objArr2[i2] = obj;
        this.A00 = i2 + 1;
    }

    public final void A07(Object obj) {
        int i = 0;
        Object[] objArr = this.A01;
        int i2 = this.A00;
        if (obj == null) {
            while (i < i2) {
                if (objArr[i] != null) {
                    i++;
                }
            }
            return;
        } else {
            while (i < i2) {
                if (!obj.equals(objArr[i])) {
                    i++;
                }
            }
            return;
        }
        if (i >= 0) {
            A03(i);
        }
    }
}
