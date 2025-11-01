package p000X;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.pando.PandoParseConfig;
import com.facebook.pando.primaryexecution.tigon.PandoTigonConfig;
import com.facebook.pando.primaryexecution.tigongraphstore.PandoTigonGraphStoreService;
import com.facebook.tigon.iface.TigonServiceHolder;

/* renamed from: X.MfI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47269MfI {
    public static final PandoTigonGraphStoreService A00(C4H7 c4h7, TigonServiceHolder tigonServiceHolder) {
        C47285MfY c47285MfY = PandoTigonGraphStoreService.Companion;
        PandoParseConfig pandoParseConfig = new PandoParseConfig(false, false, null);
        PandoTigonConfig pandoTigonConfig = new PandoTigonConfig(OQN.A00, null, true, true);
        C24750yX.A0G(tigonServiceHolder, 2);
        GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance("fbandroid");
        C24750yX.A0C(graphServiceAsset);
        return new PandoTigonGraphStoreService(PandoTigonGraphStoreService.initHybridData("https://graph.facebook.com/graphql", tigonServiceHolder, c4h7, graphServiceAsset, pandoParseConfig, pandoTigonConfig));
    }
}
