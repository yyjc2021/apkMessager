package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gs2 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("montage_share");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0G(bundle, 1);
        Message message = (Message) bundle.getParcelable("message");
        if (message == null) {
            return null;
        }
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
        MontageShareIntentModel montageShareIntentModel = new MontageShareIntentModel();
        montageShareIntentModel.A00 = message;
        montageShareIntentModel.A01 = navigationTriggerA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return montageShareIntentModel;
    }
}
