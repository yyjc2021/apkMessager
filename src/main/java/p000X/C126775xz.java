package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.logging.MessagesSystemTrayLogService;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Random;
import kotlin.Deprecated;

/* renamed from: X.5xz */
/* loaded from: classes4.dex */
public final class C126775xz {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public Random A04;

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    public static Intent A01(Intent intent, Serializable serializable, String str, int i) {
        Intent intentPutExtra = intent.putExtra("event_params", serializable).putExtra("notif_android_id", i);
        C24750yX.A0C(intentPutExtra);
        if (str != null) {
            intentPutExtra.putExtra("notif_android_tag", str);
        }
        return intentPutExtra;
    }

    public static final Intent A02(FbUserSession fbUserSession, C126775xz c126775xz, MessagingNotification messagingNotification) {
        if (!((C872844f) C273418w.A0D(c126775xz.A02)).A00(fbUserSession, messagingNotification)) {
            return null;
        }
        return ((PackageManager) C273418w.A0D(c126775xz.A03)).getLaunchIntentForPackage(c126775xz.A00.getPackageName());
    }

    public static void A03(InterfaceC163677kq interfaceC163677kq, AbstractMap abstractMap) {
        String string;
        Long lB9d = interfaceC163677kq.B9d();
        if (lB9d == null || (string = lB9d.toString()) == null) {
            return;
        }
        abstractMap.put(AbstractC76793hO.A00(88), string);
    }

    public static void A04(InterfaceC163677kq interfaceC163677kq, AbstractMap abstractMap) {
        abstractMap.put("is_sync_path_channel", String.valueOf(interfaceC163677kq.Bbi()));
    }

    public final PendingIntent A05(Intent intent, MessagingNotification messagingNotification, int i) {
        return A0C(intent, messagingNotification, null, null, null, i);
    }

    public final PendingIntent A06(Intent intent, MessagingNotification messagingNotification, Integer num, int i) {
        return A09(intent, messagingNotification, num, null, null, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PendingIntent A07(Intent intent, MessagingNotification messagingNotification, Integer num, String str, int i) {
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        if (messagingNotification instanceof InterfaceC163677kq) {
            InterfaceC163677kq interfaceC163677kq = (InterfaceC163677kq) messagingNotification;
            A03(interfaceC163677kq, mapA03);
            A04(interfaceC163677kq, mapA03);
        }
        Context context = this.A00;
        Intent intentA01 = A01(C18N.A0E(context, MessagesSystemTrayLogService.class).putExtra("event_type_extra", "messaging_notification_click_from_action_view").putExtra("redirect_intent", intent), mapA03, str, i);
        intentA01.putExtra("redirect_type", A00(num));
        try {
            C072409y c072409y = new C072409y();
            AbstractC93754aD.A15(context, intentA01, c072409y);
            c072409y.A0B();
            return c072409y.A03(context, this.A04.nextInt(), 134217728);
        } catch (SecurityException unused) {
            return null;
        }
    }

    @Deprecated(message = "use [createPendingIntentForNotificationDelete(MessagingNotification)] instead\n    ")
    public final PendingIntent A08(Intent intent, MessagingNotification messagingNotification, Integer num, String str, int i) {
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        Context context = this.A00;
        Intent intentA01 = A01(C18N.A0E(context, MessagesSystemTrayLogService.class).putExtra("event_type_extra", "messaging_notification_dismiss_from_tray"), mapA03, str, i);
        if (intent != null) {
            intentA01.putExtra("redirect_intent", intent);
        }
        if (num != null) {
            intentA01.putExtra("redirect_type", A00(num));
        }
        try {
            C072409y c072409y = new C072409y();
            AbstractC93754aD.A15(context, intentA01, c072409y);
            c072409y.A0B();
            return c072409y.A03(context, this.A04.nextInt(), 134217728);
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PendingIntent A09(Intent intent, MessagingNotification messagingNotification, Integer num, String str, String str2, int i) {
        int iA00;
        C24750yX.A0G(messagingNotification, 0);
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        if (messagingNotification instanceof InterfaceC163677kq) {
            InterfaceC163677kq interfaceC163677kq = (InterfaceC163677kq) messagingNotification;
            A03(interfaceC163677kq, mapA03);
            A04(interfaceC163677kq, mapA03);
        }
        Intent intentA02 = A02(C1BN.A08(AbstractC93744aC.A0f(this.A01, 65552)), this, messagingNotification);
        if (intentA02 != null) {
            intent = intentA02;
        }
        intent.putExtra("event_type_extra", "messaging_notification_click_from_action_view").putExtra("event_params", mapA03).putExtra("notif_android_id", i);
        if (str != null) {
            intent.putExtra("notif_android_tag", str);
        }
        try {
            if (intentA02 == null) {
                if (num != null) {
                    iA00 = A00(num);
                }
                C072409y c072409y = new C072409y();
                Context context = this.A00;
                AbstractC93754aD.A15(context, intent, c072409y);
                c072409y.A02 = true;
                c072409y.A03 = true;
                c072409y.A01 = str2;
                c072409y.A09();
                return c072409y.A01(context, this.A04.nextInt(), 134217728);
            }
            iA00 = A00(C0RG.A0C);
            C072409y c072409y2 = new C072409y();
            Context context2 = this.A00;
            AbstractC93754aD.A15(context2, intent, c072409y2);
            c072409y2.A02 = true;
            c072409y2.A03 = true;
            c072409y2.A01 = str2;
            c072409y2.A09();
            return c072409y2.A01(context2, this.A04.nextInt(), 134217728);
        } catch (SecurityException unused) {
            return null;
        }
        intent.putExtra("redirect_type", iA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "use [createPendingIntentForNotificationClickNoService(MessagingNotification,\n        Intent, int, String)] * instead\n    ")
    public final PendingIntent A0A(Intent intent, MessagingNotification messagingNotification, String str, int i) {
        C24750yX.A0G(messagingNotification, 0);
        HashMap mapA03 = messagingNotification.A03();
        C24750yX.A0C(mapA03);
        if (messagingNotification instanceof InterfaceC163677kq) {
            InterfaceC163677kq interfaceC163677kq = (InterfaceC163677kq) messagingNotification;
            A03(interfaceC163677kq, mapA03);
            A04(interfaceC163677kq, mapA03);
        }
        Intent intentA02 = A02(C1BN.A08(AbstractC93744aC.A0f(this.A01, 65552)), this, messagingNotification);
        Context context = this.A00;
        Intent intentPutExtra = C18N.A0E(context, MessagesSystemTrayLogService.class).putExtra("event_type_extra", "messaging_notification_click_from_tray");
        if (intentA02 != null) {
            intent = intentA02;
        }
        Intent intentA01 = A01(intentPutExtra.putExtra("redirect_intent", intent), mapA03, str, i);
        if (intentA02 != null) {
            intentA01.putExtra("redirect_type", A00(C0RG.A0C));
        }
        C072409y c072409y = new C072409y();
        AbstractC93754aD.A15(context, intentA01, c072409y);
        c072409y.A0B();
        PendingIntent pendingIntentA03 = c072409y.A03(context, this.A04.nextInt(), 134217728);
        C24750yX.A0C(pendingIntentA03);
        return pendingIntentA03;
    }

    public final PendingIntent A0B(Intent intent, MessagingNotification messagingNotification, String str, int i) {
        return A0C(intent, messagingNotification, str, null, null, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PendingIntent A0C(Intent intent, MessagingNotification messagingNotification, String str, String str2, HashMap map, int i) {
        Intent intentA02 = A02(C1BN.A08(AbstractC93744aC.A0f(this.A01, 65552)), this, messagingNotification);
        if (intentA02 == null) {
            intentA02 = intent;
        }
        if (messagingNotification != 0) {
            intentA02.putExtra("notification_type", messagingNotification.A02);
            map = messagingNotification.A03();
            if (messagingNotification instanceof InterfaceC163677kq) {
                InterfaceC163677kq interfaceC163677kq = (InterfaceC163677kq) messagingNotification;
                A03(interfaceC163677kq, map);
                A04(interfaceC163677kq, map);
            }
        } else if (map == null) {
            map = AnonymousClass001.A0w();
        }
        intentA02.putExtra("event_type_extra", "messaging_notification_click_from_tray").putExtra("event_params", map).putExtra("notif_android_id", i);
        if (str != null) {
            intentA02.putExtra("notif_android_tag", str);
        }
        C072409y c072409y = new C072409y();
        Context context = this.A00;
        AbstractC93754aD.A15(context, intentA02, c072409y);
        c072409y.A02 = true;
        c072409y.A03 = true;
        c072409y.A01 = str2;
        String str3 = intent.getPackage();
        if (str3 == null || str3.equals(context.getPackageName())) {
            c072409y.A09();
        } else {
            c072409y.A0A();
            c072409y.A0B = str3;
        }
        try {
            return c072409y.A01(context, this.A04.nextInt(), 134217728);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public final PendingIntent A0D(MessagingNotification messagingNotification, String str, int i) {
        C24750yX.A0G(messagingNotification, 0);
        return A08(null, messagingNotification, null, str, i);
    }
}
