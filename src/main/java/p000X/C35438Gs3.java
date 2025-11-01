package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformExtensionShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs3 */
/* loaded from: classes7.dex */
public final class C35438Gs3 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("platform_extension_share_trigger");

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, bundle);
        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = (MessengerPlatformExtensibleShareContentFields) bundle.getParcelable("share_platform_extensible");
        if (messengerPlatformExtensibleShareContentFields == null) {
            return null;
        }
        NavigationTrigger navigationTrigger = A00;
        EnumC32463FLf enumC32463FLfA00 = AbstractC34268GFr.A00(bundle);
        C24750yX.A0G(enumC32463FLfA00, 3);
        PlatformExtensionShareIntentModel platformExtensionShareIntentModel = new PlatformExtensionShareIntentModel();
        platformExtensionShareIntentModel.A00 = messengerPlatformExtensibleShareContentFields;
        platformExtensionShareIntentModel.A01 = navigationTrigger;
        platformExtensionShareIntentModel.A02 = enumC32463FLfA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return platformExtensionShareIntentModel;
    }
}
