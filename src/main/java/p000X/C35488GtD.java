package p000X;

import android.net.Uri;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;

/* renamed from: X.GtD */
/* loaded from: classes7.dex */
public final class C35488GtD implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return InviteLinkShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        InviteLinkShareIntentModel inviteLinkShareIntentModel = (InviteLinkShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(inviteLinkShareIntentModel, 0);
        GroupInviteLinkData groupInviteLinkData = inviteLinkShareIntentModel.A00;
        Uri uri = groupInviteLinkData.A03;
        if (uri != null) {
            return new C34320GIa(new C35454GsY(uri.toString(), groupInviteLinkData.A0G, "", groupInviteLinkData.A0E, null));
        }
        throw AnonymousClass001.A0O();
    }
}
