package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEV extends AbstractC878046y {
    public static final JY4 A00(Object obj) {
        Context contextA0C = AbstractC165647oU.A0C(obj);
        JY4 jy4 = new JY4();
        jy4.A00 = contextA0C;
        jy4.A03 = C273518x.A00(99259);
        jy4.A04 = C273318u.A00(99258);
        jy4.A02 = C273518x.A00(99260);
        jy4.A01 = AbstractC165607oQ.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jy4;
    }
}
