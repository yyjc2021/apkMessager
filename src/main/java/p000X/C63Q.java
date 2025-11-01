package p000X;

import android.content.Context;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat$MessagingStyle;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.63Q */
/* loaded from: classes4.dex */
public final class C63Q {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C1ZI A0A;

    public static final void A00(BTP btp, Message message, C63Q c63q, MessagingNotification messagingNotification, String str, int i) {
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle;
        StatusBarNotification statusBarNotificationA00 = ((C5RK) C273418w.A0D(c63q.A06)).A00(str, i);
        if (statusBarNotificationA00 != null) {
            ENQ enqA03 = ENQ.A03(statusBarNotificationA00.getNotification());
            if (!(enqA03 instanceof NotificationCompat$MessagingStyle) || (notificationCompat$MessagingStyle = (NotificationCompat$MessagingStyle) enqA03) == null) {
                C18960nH.A0E("MediaPreviewUpdater", "Couldn't extract MessagingStyle from notification");
            } else {
                C63P c63p = (C63P) C273418w.A0D(c63q.A04);
                String str2 = message.A1f;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C63O c63oA00 = c63p.A00(notificationCompat$MessagingStyle, str2);
                if (c63oA00 != null) {
                    messagingNotification.A01 = true;
                    String str3 = btp.A02;
                    Uri uriBuild = ((Uri) btp.A01).buildUpon().appendPath("/").build();
                    c63oA00.A02 = str3;
                    c63oA00.A00 = uriBuild;
                    C1518078k c1518078k = new C1518078k(statusBarNotificationA00.getNotification(), c63q.A00);
                    c1518078k.A0I(notificationCompat$MessagingStyle);
                    c1518078k.A0N(true);
                    AnonymousClass531.A02(c1518078k, c63q.A05, messagingNotification, str, i);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    if (!mobileConfigUnsafeContext.AcD(C1DO.A0A, 36316233410489308L)) {
                        mobileConfigUnsafeContext.Bfl(36316233410292698L);
                    }
                    AbstractC93744aC.A0K(c63q.A08).A0L(messagingNotification, "update_media_preview_success");
                    return;
                }
            }
        }
        AbstractC93744aC.A0K(c63q.A08).A0L(messagingNotification, "update_media_preview_unknown");
    }
}
