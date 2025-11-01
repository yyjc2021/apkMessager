package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N7P {
    public static final C273418w A00 = C273518x.A00(67668);

    @NeverInline
    public static final Object A00() {
        C476427v c476427v = (C476427v) C273418w.A0D(A00);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 1);
        C49300Nlf c49300Nlf = new C49300Nlf();
        c49300Nlf.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(c49300Nlf);
        return null;
    }
}
