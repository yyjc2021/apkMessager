package p000X;

import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Map;

/* renamed from: X.5xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC126435xG {
    public static final String A00(MessagingNotification messagingNotification) {
        C24750yX.A0G(messagingNotification, 0);
        String string = EnumC110885Ia.A03.toString();
        PushProperty pushProperty = messagingNotification.A03;
        if (C24750yX.areEqual(string, pushProperty == null ? null : pushProperty.A04.toString())) {
            if (messagingNotification instanceof NewMessageNotification) {
                return ((NewMessageNotification) messagingNotification).A06;
            }
            if (messagingNotification instanceof MessageReactionNotification) {
                return ((MessageReactionNotification) messagingNotification).A07;
            }
            if (messagingNotification instanceof MessageRequestNotification) {
                return ((MessageRequestNotification) messagingNotification).A05;
            }
        } else if (pushProperty != null) {
            return pushProperty.A0A;
        }
        return null;
    }

    public static final void A01(String str, Map map, long j) {
        if (j > 0) {
            map.put(str, Long.toString(j));
        }
    }
}
