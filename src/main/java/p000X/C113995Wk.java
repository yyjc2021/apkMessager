package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5Wk */
/* loaded from: classes4.dex */
public final class C113995Wk {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    public C113995Wk() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A01 = C27791Ba.A00(contextA00, 131210);
        this.A00 = C273518x.A00(100476);
    }

    public final StatusBarNotification A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C09U c09uA00 = C09T.A00(((NotificationManager) C273418w.A0D(this.A01)).getActiveNotifications());
        while (c09uA00.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) c09uA00.next();
            Notification notification = statusBarNotification.getNotification();
            C24750yX.A0C(notification);
            if ((notification.flags & 4096) != 0) {
                Parcelable.Creator creator = NewMessageNotification.CREATOR;
                if (statusBarNotification.getId() == NewMessageNotification.A0O.A00(threadKey) && Objects.equal(statusBarNotification.getTag(), threadKey.A0z())) {
                    return statusBarNotification;
                }
            }
        }
        return null;
    }

    public final ImmutableList A01() throws Exception {
        ImmutableList.Builder builder = ImmutableList.builder();
        C09U c09uA00 = C09T.A00(((NotificationManager) this.A01.A00.get()).getActiveNotifications());
        while (c09uA00.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) c09uA00.next();
            Notification notification = statusBarNotification.getNotification();
            C24750yX.A0C(notification);
            if ((notification.flags & 4096) != 0) {
                int[] iArr = NewMessageNotification.A0P;
                int id = statusBarNotification.getId();
                int i = 0;
                while (true) {
                    if (iArr[i] == id) {
                        ThreadKey threadKeyA0Q = ThreadKey.A0Q(statusBarNotification.getTag(), true);
                        if (threadKeyA0Q != null) {
                            builder.add((Object) threadKeyA0Q);
                        }
                    } else {
                        i++;
                        if (i < 2) {
                        }
                    }
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public final boolean A02(Notification notification) {
        if (notification.getBubbleMetadata() == null) {
            return false;
        }
        C0M4 c0m4 = this.A01.A00;
        NotificationChannel notificationChannel = ((NotificationManager) c0m4.get()).getNotificationChannel(notification.getChannelId(), notification.getShortcutId());
        int i = Build.VERSION.SDK_INT;
        NotificationManager notificationManager = (NotificationManager) c0m4.get();
        if (i >= 31) {
            return AbstractC156127Ty.A00(notification, notificationChannel, notificationManager);
        }
        if (notificationManager.areBubblesAllowed()) {
            return AbstractC157307Zm.A00(notification, notificationChannel);
        }
        if (A01().isEmpty()) {
            return false;
        }
        return AbstractC157307Zm.A01(notification, notificationChannel);
    }

    public final boolean A03(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        try {
            C09U c09uA00 = C09T.A00(((NotificationManager) C273418w.A0D(this.A01)).getActiveNotifications());
            while (c09uA00.hasNext()) {
                StatusBarNotification statusBarNotification = (StatusBarNotification) c09uA00.next();
                Notification notification = statusBarNotification.getNotification();
                C24750yX.A0C(notification);
                if ((notification.flags & 4096) != 0) {
                    Parcelable.Creator creator = NewMessageNotification.CREATOR;
                    if (statusBarNotification.getId() == NewMessageNotification.A0O.A00(threadKey) && Objects.equal(statusBarNotification.getTag(), threadKey.A0z())) {
                        return true;
                    }
                }
            }
        } catch (RuntimeException e) {
            C18960nH.A0H("ThreadBubbleDetector", "getActiveNotifications failed", e);
            ((C5RE) C273418w.A0D(this.A00)).A00(fbUserSessionA03, null, "ThreadBubbleDetector.isThreadBubbled", null, null, e.getMessage());
        }
        ((C5RE) C273418w.A0D(this.A00)).A00(fbUserSessionA03, null, "ThreadBubbleDetector.isThreadBubbled", null, null, AnonymousClass001.A0Z(threadKey, "not bubbled for thread ", AnonymousClass001.A0k()));
        return false;
    }
}
