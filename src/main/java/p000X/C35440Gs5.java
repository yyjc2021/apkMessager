package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs5 */
/* loaded from: classes7.dex */
public final class C35440Gs5 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("speakeasy_room_share");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0G(bundle, 1);
        SpeakeasyShareSheetModel speakeasyShareSheetModel = (SpeakeasyShareSheetModel) bundle.getParcelable("parcelable_share_extras");
        if (speakeasyShareSheetModel == null) {
            return null;
        }
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
        SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel = new SpeakeasyRoomShareIntentModel();
        speakeasyRoomShareIntentModel.A00 = speakeasyShareSheetModel;
        speakeasyRoomShareIntentModel.A01 = navigationTriggerA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return speakeasyRoomShareIntentModel;
    }
}
