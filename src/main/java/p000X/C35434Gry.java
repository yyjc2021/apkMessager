package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.CowatchShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gry */
/* loaded from: classes7.dex */
public final class C35434Gry implements InterfaceC36309HNk {
    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        boolean zA0V = C24750yX.A0V(fbUserSession, bundle);
        CowatchShareModel cowatchShareModel = (CowatchShareModel) bundle.getParcelable("parcelable_share_extras");
        if (cowatchShareModel == null) {
            return null;
        }
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, NavigationTrigger.A03("cowatch_share"));
        EnumC32463FLf enumC32463FLfA00 = AbstractC34268GFr.A00(bundle);
        C24750yX.A0G(enumC32463FLfA00, 3);
        CowatchShareIntentModel cowatchShareIntentModel = new CowatchShareIntentModel();
        cowatchShareIntentModel.A03 = zA0V;
        cowatchShareIntentModel.A00 = cowatchShareModel;
        cowatchShareIntentModel.A01 = navigationTriggerA00;
        cowatchShareIntentModel.A02 = enumC32463FLfA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cowatchShareIntentModel;
    }
}
