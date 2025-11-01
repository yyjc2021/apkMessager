package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jd9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41159Jd9 {
    public static final C273418w A00 = C273518x.A00(67668);

    @NeverInline
    public static final Object A00() {
        C476427v c476427v = (C476427v) C273418w.A0D(A00);
        Integer num = C0RG.A0C;
        C17700kr c17700kr = C17700kr.A00;
        C18P.A1I(num, c17700kr);
        K5R k5r = new K5R();
        k5r.A00 = num;
        k5r.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(k5r);
        return null;
    }
}
