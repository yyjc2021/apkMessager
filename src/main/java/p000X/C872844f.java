package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.44f */
/* loaded from: classes3.dex */
public final class C872844f {
    public final C273418w A01 = C273518x.A00(67656);
    public final C273418w A00 = C273518x.A00(65725);

    public final boolean A00(FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        C24750yX.A0G(fbUserSession, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36322585667521672L) || ((C1YA) this.A01.A00.get()).A00()) {
            return false;
        }
        if (messagingNotification != null && (messagingNotification instanceof NewMessageNotification) && ((NewMessageNotification) messagingNotification).A0A) {
            return true;
        }
        return mobileConfigUnsafeContext.Ac4(36322585667390598L);
    }
}
