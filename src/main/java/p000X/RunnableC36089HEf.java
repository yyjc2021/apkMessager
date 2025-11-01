package p000X;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.notify.MessengerRichResponseNotification;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.notifications.richresponse.handler.RichResponseNotificationHandlerImpl;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.HEf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36089HEf implements Runnable {
    public static final String __redex_internal_original_name = "RichResponseNotificationHandlerImpl$displayNotification$1";
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ RichResponseNotificationHandlerImpl A01;
    public final /* synthetic */ MessagingNotification A02;
    public final /* synthetic */ ListenableFuture A03;

    public RunnableC36089HEf(C1518078k c1518078k, RichResponseNotificationHandlerImpl richResponseNotificationHandlerImpl, MessagingNotification messagingNotification, ListenableFuture listenableFuture) {
        this.A03 = listenableFuture;
        this.A01 = richResponseNotificationHandlerImpl;
        this.A02 = messagingNotification;
        this.A00 = c1518078k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = (Bitmap) AbstractC85763z2.A00(this.A03);
        RichResponseNotificationHandlerImpl richResponseNotificationHandlerImpl = this.A01;
        MessengerRichResponseNotification messengerRichResponseNotification = (MessengerRichResponseNotification) this.A02;
        C1518078k c1518078k = this.A00;
        C1518078k.A04(c1518078k, richResponseNotificationHandlerImpl.A08);
        IconCompat iconCompatA01 = null;
        String str = messengerRichResponseNotification.A03;
        if (bitmap != null) {
            iconCompatA01 = IconCompat.A01(bitmap);
            C876846i c876846i = (C876846i) C273418w.A0D(richResponseNotificationHandlerImpl.A09);
            FbUserSession fbUserSession = richResponseNotificationHandlerImpl.A01;
            ThreadSummary threadSummaryA06 = c876846i.A06(fbUserSession, messengerRichResponseNotification.A00);
            if (threadSummaryA06 != null) {
                ((C63u) C273418w.A0D(richResponseNotificationHandlerImpl.A03)).A00(bitmap, c1518078k, fbUserSession, threadSummaryA06);
            }
        }
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle = new NotificationCompat$MessagingStyle(new C125715vs(null, C18P.A0Y().A0a.displayName, null, null, false, false));
        notificationCompat$MessagingStyle.A0A(new C63O(new C125715vs(iconCompatA01, str, null, null, false, false), messengerRichResponseNotification.A02, C273418w.A00(richResponseNotificationHandlerImpl.A04)));
        c1518078k.A0I(notificationCompat$MessagingStyle);
        ECI.A1D(c1518078k, (AnonymousClass531) C273318u.A05(richResponseNotificationHandlerImpl.A00, 67054), messengerRichResponseNotification, null, 10234);
        messengerRichResponseNotification.A05 = true;
        C5JQ c5jq = (C5JQ) C273418w.A0D(richResponseNotificationHandlerImpl.A0A);
        FbUserSession fbUserSession2 = richResponseNotificationHandlerImpl.A01;
        c5jq.A02(fbUserSession2, messengerRichResponseNotification);
        ((GEC) C273418w.A0D(richResponseNotificationHandlerImpl.A05)).A02(fbUserSession2);
    }
}
