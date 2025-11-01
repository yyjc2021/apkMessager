package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.DgE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28753DgE implements Runnable {
    public static final String __redex_internal_original_name = "RecommendedPublicChannelsLoader$loadRecommendedChannelsFromDb$1$1";
    public final /* synthetic */ CXT A00;
    public final /* synthetic */ ImmutableList.Builder A01;

    public RunnableC28753DgE(CXT cxt, ImmutableList.Builder builder) {
        this.A01 = builder;
        this.A00 = cxt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListBuild = this.A01.build();
        CXT cxt = this.A00;
        G7k g7k = cxt.A05;
        if (g7k != null) {
            AbstractC22357AkI.A1P(immutableListBuild);
            C23916BQt c23916BQt = new C23916BQt();
            c23916BQt.A00 = immutableListBuild;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            g7k.A00(c23916BQt);
        }
        C26972Cma c26972Cma = cxt.A06;
        if (c26972Cma != null) {
            AbstractC93754aD.A1J(immutableListBuild);
            C23374B5v c23374B5v = c26972Cma.A00;
            if (c23374B5v.A1V()) {
                C23130Axh c23130Axh = (C23130Axh) c23374B5v.A0E.getValue();
                AbstractC22357AkI.A0G(c23130Axh.A01).A00(c23130Axh.A00, immutableListBuild);
            }
        }
    }
}
