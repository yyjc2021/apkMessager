package p000X;

import android.app.NotificationChannel;

/* renamed from: X.5aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC114725aQ {
    public static final boolean A00(NotificationChannel notificationChannel, C78753lI c78753lI) {
        C24750yX.A0G(c78753lI, 0);
        String conversationId = notificationChannel.getConversationId();
        if (conversationId == null || conversationId.length() == 0) {
            return false;
        }
        return c78753lI.A04.containsKey(C3lY.A01(notificationChannel.getParentChannelId()));
    }
}
