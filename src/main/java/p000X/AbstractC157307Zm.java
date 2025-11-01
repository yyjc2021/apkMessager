package p000X;

import android.app.Notification;
import android.app.NotificationChannel;

/* renamed from: X.7Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157307Zm {
    public static final boolean A00(Notification notification, NotificationChannel notificationChannel) {
        return notificationChannel == null || C24750yX.areEqual(notification.getShortcutId(), notificationChannel.getConversationId()) || notificationChannel.canBubble();
    }

    public static final boolean A01(Notification notification, NotificationChannel notificationChannel) {
        return notificationChannel != null && C24750yX.areEqual(notification.getShortcutId(), notificationChannel.getConversationId()) && notificationChannel.canBubble();
    }
}
