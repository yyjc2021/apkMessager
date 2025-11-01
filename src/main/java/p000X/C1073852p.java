package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.52p */
/* loaded from: classes4.dex */
public final class C1073852p extends C79N {
    public final Set A00 = new HashSet();

    @NeverInline
    public C1073852p() {
    }

    @Override // p000X.HRF
    public final void ABD(MessagingNotification messagingNotification) {
    }

    @Override // p000X.HRF
    public final void Blc(FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        String str;
        int iOrdinal = messagingNotification.A02.ordinal();
        if (iOrdinal == 0 || iOrdinal == 4) {
            NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
            for (C7XV c7xv : this.A00) {
                Message message = newMessageNotification.A0I;
                C24750yX.A0G(message, 0);
                C136426aV c136426aV = c7xv.A00;
                C29T c29t = C136426aV.A0a;
                G50 g50 = c136426aV.A0F;
                if (g50 != null) {
                    FbUserSession fbUserSession2 = c136426aV.A0A;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (message.A0D == null) {
                        ParticipantInfo participantInfo = message.A0L;
                        UserKey userKeyA0a = (participantInfo == null || (str = participantInfo.A0G.f3830id) == null) ? null : C18N.A0a(str);
                        String strA13 = AbstractC93734aB.A13(message);
                        if (strA13 != null && strA13.length() != 0) {
                            g50.A06.execute(new HEX(fbUserSession2, g50, message, AbstractC93764aE.A0O(userKeyA0a, fbUserSession2)));
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.HRF
    public String getName() {
        return "ExtensionNotifHandler";
    }
}
