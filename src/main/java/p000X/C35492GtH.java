package p000X;

import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtH */
/* loaded from: classes7.dex */
public final class C35492GtH implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return SpeakeasyRoomShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel = (SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(speakeasyRoomShareIntentModel, 0);
        SpeakeasyShareSheetModel speakeasyShareSheetModel = speakeasyRoomShareIntentModel.A00;
        if (speakeasyShareSheetModel == null) {
            throw AnonymousClass001.A0O();
        }
        C35449GsT c35449GsT = new C35449GsT();
        c35449GsT.A00 = speakeasyShareSheetModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c35449GsT);
    }
}
