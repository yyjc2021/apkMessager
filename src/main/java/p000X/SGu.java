package p000X;

import android.content.Context;
import com.facebook.common.network.FbNetworkManager;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGu extends AbstractC878046y {
    public static final C57204Sim A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C57204Sim c57204Sim = new C57204Sim();
        c57204Sim.A05 = c1AeA0D;
        c57204Sim.A07 = C18N.A0L();
        c57204Sim.A08 = (C207929ts) C272118f.A01(69578);
        c57204Sim.A06 = C273518x.A00(131160);
        c57204Sim.A04 = (FbNetworkManager) C272118f.A01(65824);
        c57204Sim.A03 = (C1GO) C272118f.A01(65725);
        c57204Sim.A01 = (C82873sr) C272118f.A01(32872);
        Context contextA04 = ECJ.A04(c1AeA0D);
        c57204Sim.A00 = contextA04;
        C24750yX.A0G(contextA04, 1);
        c57204Sim.A02 = (C49Y) C28231Dh.A01(contextA04, 65622);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57204Sim;
    }
}
