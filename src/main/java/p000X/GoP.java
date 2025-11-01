package p000X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$DecoratedCustomViewStyle;
import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.messaging.notify.plugins.handler.messagereminder.MessageNotificationSurveyReceiver;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GoP implements InterfaceC44450Kws {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ MessengerMessageReminderNotification A03;
    public final /* synthetic */ C34405GPu A04;
    public final /* synthetic */ ArrayList A05;

    public GoP(Context context, FbUserSession fbUserSession, MessengerMessageReminderNotification messengerMessageReminderNotification, C34405GPu c34405GPu, ArrayList arrayList, int i) {
        this.A05 = arrayList;
        this.A04 = c34405GPu;
        this.A01 = context;
        this.A03 = messengerMessageReminderNotification;
        this.A00 = i;
        this.A02 = fbUserSession;
    }

    private final void A00(Map map) {
        C34405GPu c34405GPu = this.A04;
        Context context = this.A01;
        MessengerMessageReminderNotification messengerMessageReminderNotification = this.A03;
        int i = this.A00;
        FbUserSession fbUserSession = this.A02;
        String str = messengerMessageReminderNotification.A05;
        String str2 = messengerMessageReminderNotification.A03;
        ThreadKey threadKey = messengerMessageReminderNotification.A00;
        String strA03 = C24750yX.A03(threadKey);
        PendingIntent pendingIntentA05 = ((C126765xy) C273418w.A0D(c34405GPu.A08)).A05(fbUserSession, threadKey, messengerMessageReminderNotification, strA03, i);
        PendingIntent pendingIntentA0D = ((C126775xz) C273418w.A0D(c34405GPu.A09)).A0D(messengerMessageReminderNotification, strA03, i);
        int iA00 = ((C78773lK) C273418w.A0D(c34405GPu.A0A)).A00();
        C5V0 c5v0A00 = ((C100474md) C273418w.A0D(c34405GPu.A06)).A00(context, fbUserSession, i);
        ((C1518078k) c5v0A00).A01 = iA00;
        c5v0A00.A0K(str);
        c5v0A00.A0J(str2);
        c5v0A00.A0R = "reminder";
        c5v0A00.A0A(pendingIntentA05);
        c5v0A00.A0B(pendingIntentA0D);
        c5v0A00.A0M(true);
        c5v0A00.A09(C273418w.A00(c34405GPu.A01));
        c5v0A00.A0g = true;
        ((C1518078k) c5v0A00).A03 = 2;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || !messengerMessageReminderNotification.A06) {
            C272118f.A01(100661);
            C4A5 c4a5A03 = C1CO.A03();
            C1DO c1do = C1DO.A0A;
            if (!C18N.A1V(c1do, c4a5A03, 72342358959661769L) && !C18N.A1V(c1do, C1CO.A03(), 72342358959596232L)) {
                User user = (User) AbstractC93744aC.A0f(c34405GPu.A00, 66265);
                NotificationCompat$MessagingStyle notificationCompat$MessagingStyle = null;
                if (user != null) {
                    UserKey userKeyA0P = AbstractC93744aC.A0P(threadKey.A05);
                    Bitmap bitmap = (Bitmap) map.get(userKeyA0P);
                    C125715vs c125715vs = new C125715vs(bitmap == null ? null : IconCompat.A01(bitmap), user.A0a.displayName, userKeyA0P.A04(), null, false, false);
                    UserKey userKeyA0P2 = AbstractC93744aC.A0P(threadKey.A02);
                    Bitmap bitmap2 = (Bitmap) map.get(userKeyA0P2);
                    C125715vs c125715vs2 = new C125715vs(bitmap2 != null ? IconCompat.A01(bitmap2) : null, str, userKeyA0P2.A04(), null, false, false);
                    notificationCompat$MessagingStyle = new NotificationCompat$MessagingStyle(c125715vs);
                    notificationCompat$MessagingStyle.A0A(new C63O(c125715vs2, str2, C273418w.A00(c34405GPu.A01)));
                }
                c5v0A00.A0I(notificationCompat$MessagingStyle);
            }
            if (C34405GPu.A02(threadKey, c34405GPu) && messengerMessageReminderNotification.A01 != EnumC32484FMc.A02) {
                c5v0A00.A0G(((C1284963o) C273418w.A0D(c34405GPu.A05)).A00(context, fbUserSession, threadKey, messengerMessageReminderNotification));
            }
            if (C34405GPu.A02(threadKey, c34405GPu) && messengerMessageReminderNotification.A01 != EnumC32484FMc.A02) {
                c5v0A00.A0G(((C1284963o) C273418w.A0D(c34405GPu.A05)).A01(context, fbUserSession, threadKey, messengerMessageReminderNotification, true));
            }
            if (C34405GPu.A02(threadKey, c34405GPu)) {
                c5v0A00.A0G(((C1284963o) C273418w.A0D(c34405GPu.A05)).A02(context, threadKey, messengerMessageReminderNotification));
            }
        } else {
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) MessageNotificationSurveyReceiver.class), 1, 1);
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C01932._name_removed__res_0x7f1e06c5);
            remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1707, str);
            remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1681, str2);
            Bitmap bitmap3 = (Bitmap) map.get(AbstractC93744aC.A0P(threadKey.A02));
            if (bitmap3 != null) {
                remoteViews.setImageViewBitmap(R.id._name_removed__res_0x7f0b01bc, bitmap3);
            } else {
                remoteViews.setViewVisibility(R.id._name_removed__res_0x7f0b01bc, 8);
            }
            RemoteViews remoteViewsA01 = C34405GPu.A01(context, threadKey, c34405GPu, str, str2, map, true);
            RemoteViews remoteViewsA012 = C34405GPu.A01(context, threadKey, c34405GPu, str, str2, map, false);
            c5v0A00.A0F = remoteViews;
            c5v0A00.A0E = remoteViewsA01;
            c5v0A00.A0G = remoteViewsA012;
            c5v0A00.A0I(new NotificationCompat$DecoratedCustomViewStyle());
            C5JT c5jt = (C5JT) C273418w.A0D(c34405GPu.A0C);
            String str3 = messengerMessageReminderNotification.A04;
            C24750yX.A0G(str3, 1);
            C5JT.A02(threadKey, c5jt, "notification_survey_shown", str3);
        }
        ECI.A1D(c5v0A00, ECH.A0P(c34405GPu.A0E), messengerMessageReminderNotification, strA03, i);
        messengerMessageReminderNotification.A07 = true;
        C18N.A1I(C273418w.A0A(((C33851Fwu) C273418w.A0D(c34405GPu.A0D)).A00), C1DM.A1g, true);
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bru() {
        A00(AnonymousClass001.A0w());
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bw3(List list) {
        HashMap mapA0w = AnonymousClass001.A0w();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C2D2 c2d2 = (C2D2) list.get(i);
            try {
                C4LQ c4lq = (C4LQ) c2d2.A09();
                mapA0w.put(this.A05.get(i), c4lq instanceof C2D5 ? ((C2D5) c4lq).A04 : null);
                c2d2.close();
            } catch (Throwable th) {
                C2D2.A04(c2d2);
                throw th;
            }
        }
        A00(mapA0w);
    }
}
