package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MCt extends MN6 {
    public boolean A01;
    public Object[] A02 = new Object[4];
    public int A00 = 0;

    public final AbstractC46518MCz A00() {
        this.A01 = true;
        Object[] objArr = this.A02;
        int i = this.A00;
        MD5 md5 = AbstractC46518MCz.A00;
        if (i == 0) {
            return C46516MCx.A02;
        }
        C46516MCx c46516MCx = new C46516MCx();
        c46516MCx.A01 = objArr;
        c46516MCx.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46516MCx;
    }

    public final void A01(Object obj) {
        if (obj == null) {
            throw null;
        }
        int i = this.A00 + 1;
        Object[] objArrCopyOf = this.A02;
        int length = objArrCopyOf.length;
        if (length >= i) {
            if (this.A01) {
                objArrCopyOf = (Object[]) objArrCopyOf.clone();
            }
            int i2 = this.A00;
            this.A00 = i2 + 1;
            objArrCopyOf[i2] = obj;
        }
        objArrCopyOf = Arrays.copyOf(objArrCopyOf, AbstractC44815L6u.A02(length, i));
        this.A02 = objArrCopyOf;
        this.A01 = false;
        int i22 = this.A00;
        this.A00 = i22 + 1;
        objArrCopyOf[i22] = obj;
    }
}
