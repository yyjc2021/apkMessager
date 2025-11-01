package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErK */
/* loaded from: classes7.dex */
public abstract class AbstractC31719ErK extends AbstractC878046y {
    public static final RAF A00(C45U c45u) {
        Set set = RAF.A03;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAF raf = new RAF();
        raf.A00 = c1AeA0D;
        raf.A01 = AbstractC165647oU.A0L(c1AeA0D, 656);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return raf;
    }
}
