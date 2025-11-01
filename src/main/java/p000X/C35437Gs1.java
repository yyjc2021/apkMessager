package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs1 */
/* loaded from: classes7.dex */
public final class C35437Gs1 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("forward");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0G(bundle, 1);
        GroupInviteLinkData groupInviteLinkData = (GroupInviteLinkData) bundle.getParcelable("parcelable_share_extras");
        if (groupInviteLinkData == null) {
            return null;
        }
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
        Parcelable parcelable = bundle.getParcelable("message");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        Message message = (Message) parcelable;
        String strA13 = AbstractC93734aB.A13(message);
        if (strA13 == null) {
            strA13 = "";
        }
        C5QF c5qfA0k = ECF.A0k(message);
        C5QF.A00(c5qfA0k, strA13);
        Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
        InviteLinkShareIntentModel inviteLinkShareIntentModel = new InviteLinkShareIntentModel();
        inviteLinkShareIntentModel.A04 = true;
        inviteLinkShareIntentModel.A01 = messageA0g;
        inviteLinkShareIntentModel.A03 = AbstractC93734aB.A13(messageA0g);
        inviteLinkShareIntentModel.A02 = navigationTriggerA00;
        inviteLinkShareIntentModel.A00 = groupInviteLinkData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inviteLinkShareIntentModel;
    }
}
