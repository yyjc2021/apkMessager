package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErL */
/* loaded from: classes7.dex */
public abstract class AbstractC31720ErL extends AbstractC878046y {
    public static final RAD A00(C45U c45u) {
        Set set = RAD.A01;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAD rad = new RAD();
        rad.A00 = c1AeA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rad;
    }
}
