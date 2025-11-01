package p000X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;

/* renamed from: X.8ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC185878ou {
    public static final boolean A00(Context context, String str) {
        NotificationManager notificationManager;
        NotificationChannel notificationChannel;
        C24750yX.A0G(str, 1);
        if (((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled() && (notificationChannel = (notificationManager = (NotificationManager) context.getSystemService("notification")).getNotificationChannel(str)) != null) {
            NotificationChannelGroup notificationChannelGroup = notificationChannel.getGroup() != null ? notificationManager.getNotificationChannelGroup(notificationChannel.getGroup()) : null;
            if (notificationChannel.getImportance() >= 1 && (notificationChannelGroup == null || !notificationChannelGroup.isBlocked())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(Context context, String str) {
        boolean z;
        NotificationManager.Policy notificationPolicy;
        C24750yX.A0G(str, 1);
        Object systemService = context.getSystemService("notification");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        NotificationManager notificationManager = (NotificationManager) systemService;
        int currentInterruptionFilter = notificationManager.getCurrentInterruptionFilter();
        if (currentInterruptionFilter != 0 && currentInterruptionFilter != 1) {
            if (currentInterruptionFilter == 2) {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
                boolean zCanBypassDnd = notificationChannel != null ? notificationChannel.canBypassDnd() : false;
                try {
                    notificationPolicy = notificationManager.getNotificationPolicy();
                } catch (SecurityException unused) {
                }
                if (notificationPolicy == null || (notificationPolicy.priorityCategories & 8) != 8) {
                    z = false;
                    if (zCanBypassDnd && !z) {
                        return true;
                    }
                } else {
                    z = true;
                    if (notificationPolicy.priorityCallSenders != 0) {
                    }
                    if (zCanBypassDnd) {
                    }
                }
            } else if (currentInterruptionFilter == 3 || currentInterruptionFilter == 4) {
                return true;
            }
        }
        return false;
    }
}
