package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErN */
/* loaded from: classes7.dex */
public abstract class AbstractC31722ErN extends AbstractC878046y {
    public static final RAI A00(C45U c45u) {
        Set set = RAI.A04;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAI rai = new RAI();
        rai.A00 = c1AeA0D;
        rai.A02 = EGU.A00(c1AeA0D, 41);
        rai.A01 = AbstractC165647oU.A0L(c1AeA0D, 115479);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rai;
    }

    public static final RAG A01(C45U c45u) {
        Set set = RAG.A02;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAG rag = new RAG();
        rag.A00 = c1AeA0D;
        rag.A01 = EGU.A00(c1AeA0D, 42);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rag;
    }

    public static final RAH A02(C45U c45u) {
        Set set = RAH.A02;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        RAH rah = new RAH();
        rah.A00 = c1AeA0D;
        rah.A01 = EGU.A00(c1AeA0D, 43);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rah;
    }
}
