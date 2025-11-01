package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.MessengerGenericTincanMessage;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Random;

/* loaded from: classes7.dex */
public final class Go6 implements HRW {
    public final Random A01 = new SecureRandom();
    public final C273418w A00 = C273518x.A00(68228);

    @Override // p000X.HRW
    public PendingIntent DM2(PendingIntent pendingIntent, Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, int i) {
        String str;
        MessengerAccountType messengerAccountType;
        if (messagingNotification != null) {
            if (messagingNotification instanceof NewMessageNotification) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                str = newMessageNotification.A07;
                messengerAccountType = newMessageNotification.A00;
            } else if ((messagingNotification instanceof MessageReactionNotification) && C18N.A1X(C273418w.A09(this.A00), 36316555533102304L)) {
                MessageReactionNotification messageReactionNotification = (MessageReactionNotification) messagingNotification;
                str = messageReactionNotification.A08;
                messengerAccountType = messageReactionNotification.A01;
            } else if (messagingNotification instanceof MissedCallNotification) {
                MissedCallNotification missedCallNotification = (MissedCallNotification) messagingNotification;
                str = missedCallNotification.A0B;
                messengerAccountType = missedCallNotification.A01;
            } else {
                if ((messagingNotification instanceof MessengerCommunityChatNotification) && C18N.A1X(C273418w.A09(this.A00), 36316555533036767L)) {
                    str = ((MessengerCommunityChatNotification) messagingNotification).A0G;
                } else if (messagingNotification instanceof MessengerGenericTincanMessage) {
                    str = ((MessengerGenericTincanMessage) messagingNotification).A01;
                }
                messengerAccountType = MessengerAccountType.A03;
            }
            if (str != null && !AbstractC18130li.A0Q(str)) {
                Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(160));
                intentA07.putExtra(AbstractC76793hO.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), pendingIntent);
                intentA07.putExtra(AbstractC76793hO.A00(124), str);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                intentA07.putExtra(AbstractC76793hO.A00(123), new MessengerAccountSwitchUiInfo((messengerAccountType == null || messengerAccountType.ordinal() != 4) ? EnumC32451FKt.A05 : EnumC32451FKt.A04, "", null, str, AbstractC93764aE.A0e("targetAccountType", hashSetA0x, hashSetA0x)));
                C072409y c072409yA0d = ECI.A0d(context, intentA07);
                c072409yA0d.A09();
                c072409yA0d.A08();
                return c072409yA0d.A01(context, this.A01.nextInt(), 134217728);
            }
        }
        return pendingIntent;
    }
}
