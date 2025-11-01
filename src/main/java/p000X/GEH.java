package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes7.dex */
public abstract class GEH {
    public static Notification.BubbleMetadata A00(C5VF c5vf) {
        String str = c5vf.A06;
        Notification.BubbleMetadata.Builder builder = str != null ? new Notification.BubbleMetadata.Builder(str) : new Notification.BubbleMetadata.Builder(c5vf.A04, AbstractC122055ou.A00(null, c5vf.A05));
        builder.setDeleteIntent(c5vf.A03).setAutoExpandBubble((c5vf.A02 & 1) != 0).setSuppressNotification(AnonymousClass001.A1N(c5vf.A02 & 2));
        int i = c5vf.A00;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        int i2 = c5vf.A01;
        if (i2 != 0) {
            builder.setDesiredHeightResId(i2);
        }
        return builder.build();
    }

    public static C5VF A01(Notification.BubbleMetadata bubbleMetadata) {
        GB6 gb6;
        if (bubbleMetadata.getShortcutId() != null) {
            String shortcutId = bubbleMetadata.getShortcutId();
            gb6 = new GB6();
            if (TextUtils.isEmpty(shortcutId)) {
                throw AnonymousClass001.A0R("Bubble requires a non-null shortcut id");
            }
            gb6.A06 = shortcutId;
        } else {
            PendingIntent intent = bubbleMetadata.getIntent();
            IconCompat iconCompatA01 = AbstractC122055ou.A01(bubbleMetadata.getIcon());
            gb6 = new GB6();
            if (intent == null) {
                throw AnonymousClass001.A0R("Bubble requires non-null pending intent");
            }
            gb6.A04 = intent;
            gb6.A05 = iconCompatA01;
        }
        boolean autoExpandBubble = bubbleMetadata.getAutoExpandBubble();
        int i = gb6.A02;
        int i2 = i & (-2);
        if (autoExpandBubble) {
            i2 = i | 1;
        }
        gb6.A02 = i2;
        gb6.A03 = bubbleMetadata.getDeleteIntent();
        boolean zIsNotificationSuppressed = bubbleMetadata.isNotificationSuppressed();
        int i3 = gb6.A02;
        int i4 = i3 & (-3);
        if (zIsNotificationSuppressed) {
            i4 = i3 | 2;
        }
        gb6.A02 = i4;
        if (bubbleMetadata.getDesiredHeight() != 0) {
            gb6.A00 = Math.max(bubbleMetadata.getDesiredHeight(), 0);
            gb6.A01 = 0;
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            gb6.A01 = bubbleMetadata.getDesiredHeightResId();
            gb6.A00 = 0;
        }
        return gb6.A00();
    }
}
