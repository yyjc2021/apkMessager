package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformLinkShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs4 */
/* loaded from: classes7.dex */
public final class C35439Gs4 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("platform_link_share_trigger");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, bundle);
        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = (MessengerPlatformExtensibleShareContentFields) bundle.getParcelable("share_platform_extensible");
        if (messengerPlatformExtensibleShareContentFields == null) {
            return null;
        }
        String str = messengerPlatformExtensibleShareContentFields.A00 == C0RG.A01 ? messengerPlatformExtensibleShareContentFields.A0D : messengerPlatformExtensibleShareContentFields.A09;
        if (str == null || str.length() == 0) {
            return null;
        }
        NavigationTrigger navigationTrigger = A00;
        EnumC32463FLf enumC32463FLfA00 = AbstractC34268GFr.A00(bundle);
        C24750yX.A0G(enumC32463FLfA00, 4);
        PlatformLinkShareIntentModel platformLinkShareIntentModel = new PlatformLinkShareIntentModel();
        platformLinkShareIntentModel.A03 = str;
        platformLinkShareIntentModel.A00 = messengerPlatformExtensibleShareContentFields;
        platformLinkShareIntentModel.A01 = navigationTrigger;
        platformLinkShareIntentModel.A02 = enumC32463FLfA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return platformLinkShareIntentModel;
    }
}
