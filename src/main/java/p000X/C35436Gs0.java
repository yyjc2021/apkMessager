package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.GameShareIntentModel;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs0 */
/* loaded from: classes7.dex */
public final class C35436Gs0 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("game_share");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0G(bundle, 1);
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
        GameShareExtras gameShareExtras = (GameShareExtras) bundle.getParcelable("parcelable_share_extras");
        if (gameShareExtras == null) {
            return null;
        }
        GameShareIntentModel gameShareIntentModel = new GameShareIntentModel();
        gameShareIntentModel.A02 = true;
        gameShareIntentModel.A01 = gameShareExtras;
        gameShareIntentModel.A00 = navigationTriggerA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gameShareIntentModel;
    }
}
