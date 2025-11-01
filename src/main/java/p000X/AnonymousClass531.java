package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.orca.R$drawable.C01892;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.531 */
/* loaded from: classes4.dex */
public final class AnonymousClass531 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C83503uD A03;
    public final FbUserSession A04;
    public final C1Ae A05;
    public final C1ZI A06;

    public AnonymousClass531(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 98375);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A04 = fbUserSessionA06;
        this.A03 = C83503uD.A00(fbUserSessionA06);
        this.A01 = C273518x.A00(66066);
        this.A06 = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
        this.A02 = C273518x.A00(68741);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Notification notification, AnonymousClass531 anonymousClass531, MessagingNotification messagingNotification, String str, int i) {
        Notification notification2;
        String str2;
        Number number;
        Notification notificationBuild = notification;
        C0M4 c0m4 = anonymousClass531.A02.A00;
        C5y1 c5y1 = (C5y1) c0m4.get();
        C24750yX.A0G(anonymousClass531.A04, 0);
        if (C5y1.A00(c5y1, messagingNotification != null ? messagingNotification.A02 : null)) {
            C273418w.A0G(c5y1.A02);
            if (C18N.A1X(C1CO.A03(), 72341233678817958L)) {
                notificationBuild = Notification.Builder.recoverBuilder(c5y1.A01, notificationBuild).setGroup("DEFAULT_MESSENGER_GROUP_KEY").build();
                C24750yX.A0C(notificationBuild);
            }
        }
        C5y1 c5y12 = (C5y1) c0m4.get();
        if (C5y1.A00(c5y12, messagingNotification != null ? messagingNotification.A02 : null)) {
            C0M4 c0m42 = c5y12.A02.A00;
            if (C18N.A1X(C1CO.A04(c0m42), 72341233678883495L)) {
                int size = C86203zr.A00(c5y12.A03.A02).size();
                C4A5 c4a5A04 = C1CO.A04(c0m42);
                C1DO c1doA02 = AbstractC62132rj.A02();
                ((AbstractC62132rj) c1doA02).A00 = true;
                if (size == ((int) C18N.A0A(c1doA02.A02(), c4a5A04, 72622708655654004L))) {
                    if (((InterfaceC879447u) C273418w.A0D(anonymousClass531.A01)).BZb()) {
                        C0MK c0mkA01 = anonymousClass531.A03.A01(notificationBuild, str, i);
                        if (c0mkA01 == null) {
                            c0mkA01 = new C0MK(notificationBuild, str, Integer.valueOf(i));
                        }
                        notification2 = (Notification) c0mkA01.first;
                        str2 = (String) c0mkA01.second;
                        number = (Number) c0mkA01.third;
                        C24750yX.A0F(notification2);
                        QF4 qf4 = (QF4) C272118f.A01(148180);
                        Context contextA0D = C18N.A0D();
                        String channelId = notification2.getChannelId();
                        C271918d c271918d = new C271918d(contextA0D, 100516);
                        C273418w.A0G(qf4.A00);
                        Intent intentA07 = C18Q.A07("fb-messenger://threads");
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("message_type_id", "229");
                        PendingIntent pendingIntentA0C = ((C126775xz) c271918d.get()).A0C(intentA07, null, null, null, mapA0w, 900010070);
                        C1518078k c1518078k = new C1518078k(contextA0D, (String) null);
                        c1518078k.A08(C01892.orca_notification_icon);
                        c1518078k.A0d = true;
                        c1518078k.A0T = "DEFAULT_MESSENGER_GROUP_KEY";
                        c1518078k.A0N(true);
                        c1518078k.A0M(true);
                        c1518078k.A0A(pendingIntentA0C);
                        if (channelId != null) {
                            c1518078k.A0S = channelId;
                        }
                        Notification notificationA06 = c1518078k.A06();
                        C24750yX.A0C(notificationA06);
                        anonymousClass531.A04(null, 900010070, notificationA06);
                        C24750yX.A0F(number);
                        anonymousClass531.A04(str2, number.intValue(), notification2);
                    }
                } else if (((InterfaceC879447u) C273418w.A0D(anonymousClass531.A01)).BZb()) {
                    C0MK c0mkA012 = anonymousClass531.A03.A01(notificationBuild, str, i);
                    if (c0mkA012 == null) {
                        c0mkA012 = new C0MK(notificationBuild, str, Integer.valueOf(i));
                    }
                    notification2 = (Notification) c0mkA012.first;
                    str2 = (String) c0mkA012.second;
                    number = (Number) c0mkA012.third;
                    C24750yX.A0F(notification2);
                    C24750yX.A0F(number);
                    anonymousClass531.A04(str2, number.intValue(), notification2);
                }
            }
        }
        anonymousClass531.A03.A02(notificationBuild, messagingNotification, str, i);
    }

    public static void A01(StatusBarNotification statusBarNotification, AnonymousClass531 anonymousClass531) {
        anonymousClass531.A09(statusBarNotification.getTag(), statusBarNotification.getId());
    }

    public static void A02(C1518078k c1518078k, C273418w c273418w, MessagingNotification messagingNotification, String str, int i) {
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) c273418w.A00.get();
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        A00(notificationA06, anonymousClass531, messagingNotification, str, i);
    }

    public static void A03(C1518078k c1518078k, AnonymousClass531 anonymousClass531, MessagingNotification messagingNotification, String str, int i) {
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        A00(notificationA06, anonymousClass531, messagingNotification, str, i);
    }

    private final void A04(String str, int i, Notification notification) {
        String str2;
        try {
            ((C55322dd) C273418w.A0D(this.A00)).A01(str, i, notification);
        } catch (SecurityException e) {
            e = e;
            str2 = "Failure while trying to show a notification.";
            C18960nH.A0J("NotificationDispatcher", str2, e);
            C1ZI c1zi = this.A06;
            StringBuilder sbA0n = AnonymousClass001.A0n("Failure while trying to show a notification. NotifId: ");
            sbA0n.append(i);
            c1zi.Bet("notif_processing", AnonymousClass001.A0Z(e, ", ", sbA0n));
        } catch (RuntimeException e2) {
            e = e2;
            str2 = "Catch all exceptions. Failure while trying to show a notification.";
            C18960nH.A0J("NotificationDispatcher", str2, e);
            C1ZI c1zi2 = this.A06;
            StringBuilder sbA0n2 = AnonymousClass001.A0n("Failure while trying to show a notification. NotifId: ");
            sbA0n2.append(i);
            c1zi2.Bet("notif_processing", AnonymousClass001.A0Z(e, ", ", sbA0n2));
        }
    }

    public final List A05() {
        StatusBarNotification[] activeNotifications = ((C55322dd) C273418w.A0D(this.A00)).A00.getActiveNotifications();
        List listA0t = activeNotifications == null ? AnonymousClass001.A0t() : Arrays.asList(activeNotifications);
        C24750yX.A0C(listA0t);
        return listA0t;
    }

    public final void A06(int i) {
        ((C55322dd) this.A00.A00.get()).A00.cancel(null, i);
        this.A03.A03(null, i);
    }

    public final void A07(Notification notification, MessagingNotification messagingNotification, int i) {
        A00(notification, this, messagingNotification, null, i);
    }

    public final void A08(Notification notification, MessagingNotification messagingNotification, String str, int i) {
        C24750yX.A0G(notification, 2);
        A00(notification, this, messagingNotification, str, i);
    }

    public final void A09(String str, int i) {
        ((C55322dd) this.A00.A00.get()).A00.cancel(str, i);
        this.A03.A03(str, i);
    }
}
