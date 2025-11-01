package p000X;

import android.app.KeyguardManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.535 */
/* loaded from: classes4.dex */
public final class AnonymousClass535 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A04;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final Context A0C;
    public final C1ZI A0D;
    public final C273418w A05 = C273518x.A00(66011);
    public final C273418w A03 = C273518x.A00(163869);

    public AnonymousClass535() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C273318u.A01(contextA00, 67037);
        this.A0B = C273518x.A00(49159);
        this.A08 = C273518x.A00(66069);
        this.A04 = C273518x.A00(69545);
        this.A0A = C273518x.A00(65777);
        this.A02 = C273318u.A00(65680);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A09 = C273318u.A01(contextA002, 98375);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0C = contextA003;
        this.A06 = C27791Ba.A00(contextA003, 131201);
        this.A00 = C273518x.A00(65725);
        this.A07 = C273518x.A00(100090);
        this.A0D = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
    }

    public static final Integer A00(FbUserSession fbUserSession, AnonymousClass535 anonymousClass535, ThreadKey threadKey, MessagingNotification messagingNotification, PushProperty pushProperty, boolean z) {
        String str;
        C63I c63i;
        String str2;
        String str3 = pushProperty != null ? pushProperty.A0A : null;
        PushProperty pushProperty2 = messagingNotification.A03;
        String str4 = pushProperty2 == null ? null : pushProperty2.A0C;
        C0M4 c0m4 = anonymousClass535.A03.A00;
        C63I c63i2 = (C63I) c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        C82913sv.A01(threadKey, (C82913sv) c63i2.A00.A00.get(), C0RG.A02, str3, str4, null);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        String str5 = "";
        if (!((Boolean) AbstractC272018e.A07(contextA00, 98399)).booleanValue()) {
            str = "chat_heads_not_enabled";
        } else if (!((C55322dd) anonymousClass535.A09.A00.get()).A00.areNotificationsEnabled()) {
            str = "notifications_disabled";
        } else if (((C48202Ak) anonymousClass535.A01.A00.get()).A01()) {
            str = "bubbles_supported";
        } else {
            if (!((L77) C273418w.A0D(anonymousClass535.A0A)).A0B()) {
                str5 = "no_draw_overlay_permission";
            } else if (z) {
                str = "chat_heads_disabled";
            } else if (pushProperty == null) {
                str5 = "null_push_property";
            }
            str = str5;
        }
        if (str.length() > 0) {
            int length = str5.length();
            C63I c63i3 = (C63I) c0m4.get();
            if (length > 0) {
                C82913sv.A01(threadKey, (C82913sv) C273418w.A0D(c63i3.A00), C0RG.A06, str4, str3, str);
                c63i3.A01.Bet("chat_head", AbstractC10760Rg.A0x("Chat Heads failed to render (", str, "), msgId: ", str4));
            } else {
                c63i3.A03(threadKey, str3, str4, str);
            }
        } else {
            C24750yX.A0K(pushProperty, "null cannot be cast to non-null type com.facebook.push.constants.PushProperty");
            boolean z2 = ((C4HI) C273418w.A0D(anonymousClass535.A02)).A00(threadKey) || !(A6F.A04((NotificationManager) C273418w.A0D(((C206929ri) C273418w.A0D(anonymousClass535.A04)).A00)) || A01((C40341pU) C273418w.A0D(anonymousClass535.A08)));
            if (C18P.A1O() && (messagingNotification instanceof NewMessageNotification) && pushProperty.A04 != EnumC110885Ia.A0M) {
                c63i = (C63I) c0m4.get();
                str2 = "page_admin_for_page_account";
            } else {
                Boolean boolA0K = AnonymousClass001.A0K();
                C273418w c273418w = anonymousClass535.A05;
                if (boolA0K.equals(((C4uf) AbstractC29061Hl.A06(C273418w.A05(c273418w), 49198)).A03(AbstractC104354uk.A00)) && boolA0K.equals(((C4uf) AbstractC29061Hl.A06(C273418w.A05(c273418w), 49198)).A03(AbstractC104354uk.A08))) {
                    c63i = (C63I) c0m4.get();
                    str2 = "chat_heads_hidden_intentionally";
                } else {
                    if (!((KeyguardManager) C273418w.A0D(anonymousClass535.A06)).inKeyguardRestrictedInputMode() || ((C1GO) C273418w.A0D(anonymousClass535.A00)).A0C() == null) {
                        if (!z2) {
                            return C0RG.A0C;
                        }
                        anonymousClass535.A0D.Bet("chat_head", AbstractC10760Rg.A0x("Chat Heads suppressed (Thread muted or DND is on), msgId: ", str3, ", notifId: ", str4));
                        return C0RG.A01;
                    }
                    c63i = (C63I) c0m4.get();
                    str2 = "lock_screen_up";
                }
            }
            c63i.A03(threadKey, str3, str4, str2);
        }
        return C0RG.A00;
    }

    public static final boolean A01(C40341pU c40341pU) {
        C24750yX.A0G(c40341pU, 0);
        NotificationChannel notificationChannelA0E = c40341pU.A0E(AbstractC76793hO.A00(184));
        if (notificationChannelA0E != null) {
            return notificationChannelA0E.canBypassDnd();
        }
        return false;
    }

    public final boolean A02() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        return !((Boolean) AbstractC272018e.A07(contextA00, 98399)).booleanValue() || ((C48202Ak) this.A01.A00.get()).A01();
    }

    public final boolean A03(FbUserSession fbUserSession, MissedCallNotification missedCallNotification) {
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey = missedCallNotification.A02;
        return threadKey != null && threadKey.A12() && A00(fbUserSession, this, threadKey, missedCallNotification, ((MessagingNotification) missedCallNotification).A03, false) == C0RG.A0C;
    }
}
