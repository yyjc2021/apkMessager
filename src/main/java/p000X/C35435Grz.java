package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Grz */
/* loaded from: classes7.dex */
public final class C35435Grz implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("forward");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, bundle);
        NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
        Message message = (Message) bundle.getParcelable("message");
        Parcelable parcelable = bundle.getParcelable("media_resource");
        String string = bundle.getString("ShareType");
        if (message == null) {
            if (parcelable == null) {
                throw C18N.A0k();
            }
        } else if (parcelable == null) {
            C2A9 c2a9 = C2A9.A07;
            C2A9 c2a9A04 = message.A04();
            if (c2a9 == c2a9A04 || C2A9.A0C == c2a9A04 || C2A9.A0D == c2a9A04 || C2A9.A0I == c2a9A04 || C2A9.A0M == c2a9A04 || C2A9.A0A == c2a9A04) {
                return null;
            }
            String strA13 = AbstractC93734aB.A13(message);
            if (strA13 == null) {
                strA13 = "";
            }
            C5QF c5qfA0k = ECF.A0k(message);
            C5QF.A00(c5qfA0k, strA13);
            Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
            C18P.A1I(messageA0g, navigationTriggerA00);
            ForwardIntentModel forwardIntentModel = new ForwardIntentModel();
            forwardIntentModel.A00 = messageA0g;
            forwardIntentModel.A01 = navigationTriggerA00;
            forwardIntentModel.A02 = AbstractC93734aB.A13(messageA0g);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return forwardIntentModel;
        }
        return new MediaShareIntentModel(null, navigationTriggerA00, "ShareType.forward".equals(string) ? EnumC32463FLf.A0A : AbstractC34268GFr.A00(bundle), AbstractC93734aB.A0y(parcelable), string, null);
    }
}
