package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpF */
/* loaded from: classes9.dex */
public abstract class AbstractC46066LpF extends AbstractC878046y {
    public static final RAC A00(C45U c45u) {
        Set set = RAC.A01;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAC rac = new RAC();
        rac.A00 = c1AeA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rac;
    }

    public static final RAE A01(C45U c45u) {
        Set set = RAE.A02;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAE rae = new RAE();
        rae.A00 = c1AeA0D;
        rae.A01 = new C44818L6z(ECJ.A04(c1AeA0D), 35);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rae;
    }
}
