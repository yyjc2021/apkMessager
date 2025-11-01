package p000X;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class N2C {
    public C48359Mzx A01;
    public Object[] A02 = new Object[8];
    public int A00 = 0;

    public final C50207OGp A00() {
        C48359Mzx c48359Mzx = this.A01;
        if (c48359Mzx == null) {
            C50207OGp c50207OGpA03 = C50207OGp.A03(this, this.A02, this.A00);
            c48359Mzx = this.A01;
            if (c48359Mzx == null) {
                return c50207OGpA03;
            }
        }
        throw c48359Mzx.A00();
    }

    public final void A01(Object obj, Object obj2) {
        int i = this.A00 + 1;
        Object[] objArr = this.A02;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.A02 = Arrays.copyOf(objArr, AbstractC44815L6u.A02(length, i2));
        }
        AbstractC47432Mi2.A00(obj, obj2);
        Object[] objArr2 = this.A02;
        int i3 = this.A00;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.A00 = i3 + 1;
    }
}
