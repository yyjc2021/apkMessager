package p000X;

import android.app.Notification;

/* renamed from: X.7UM, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UM {
    public static final boolean A00(Notification notification) {
        Notification.BubbleMetadata bubbleMetadata = notification.getBubbleMetadata();
        return bubbleMetadata != null && bubbleMetadata.isNotificationSuppressed();
    }
}
