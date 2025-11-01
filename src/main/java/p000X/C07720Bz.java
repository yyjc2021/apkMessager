package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Bz */
/* loaded from: classes.dex */
public final class C07720Bz {
    public int A00;
    public int A01;
    public int A02;
    public Object[] A03;

    @NeverInline
    public final Object A00() {
        int i = this.A01;
        if (i == this.A02) {
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.A03;
        Object obj = objArr[i];
        objArr[i] = null;
        this.A01 = (i + 1) & this.A00;
        return obj;
    }

    public final void A01(Object obj) {
        Object[] objArr = this.A03;
        int i = this.A02;
        objArr[i] = obj;
        int i2 = this.A00 & (i + 1);
        this.A02 = i2;
        int i3 = this.A01;
        if (i2 == i3) {
            int length = objArr.length;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 < 0) {
                throw AnonymousClass001.A0T("Max array capacity exceeded");
            }
            Object[] objArr2 = new Object[i5];
            C14O.A0P(objArr, objArr2, 0, i3, length);
            C14O.A0P(this.A03, objArr2, i4, 0, this.A01);
            this.A03 = objArr2;
            this.A01 = 0;
            this.A02 = length;
            this.A00 = i5 - 1;
        }
    }

    public C07720Bz(int i) {
        if (i > 1073741824) {
            THX.A00("capacity must be <= 2^30");
            throw C0RU.createAndThrow();
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.A00 = i - 1;
        this.A03 = new Object[i];
    }

    public C07720Bz() {
        this(8);
    }
}
