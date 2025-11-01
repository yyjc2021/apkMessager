package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* renamed from: X.1qj */
/* loaded from: classes2.dex */
public final class C40991qj {
    public final C0M4 A01;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A04 = new C271818c(16398);
    public final C0M4 A06 = new C271818c(68224);
    public final C0M4 A00 = new C271818c(66918);
    public final C0M4 A02 = new C271818c(16588);

    public C40991qj(FbUserSession fbUserSession) {
        Integer num = C1C7.A00;
        this.A03 = new C29931Lm(fbUserSession, 49653);
        this.A07 = new C29931Lm(fbUserSession, 49297);
        this.A01 = new C29931Lm(fbUserSession, 98374);
        this.A05 = new C29931Lm(fbUserSession, 147792);
    }

    public static ThreadKey A00(Intent intent) {
        if (intent.hasExtra("thread_key")) {
            return (ThreadKey) intent.getParcelableExtra("thread_key");
        }
        String str = "thread_key_string";
        if (!intent.hasExtra("thread_key_string")) {
            str = "threadkey";
            if (!intent.hasExtra("threadkey")) {
                if (intent.hasExtra("user_id")) {
                    return ((C51S) C28231Dh.A01(FbInjector.A00(), 65901)).A02(Long.parseLong(intent.getStringExtra("user_id")));
                }
                return null;
            }
        }
        return ThreadKey.A0Q(intent.getStringExtra(str), true);
    }

    public static void A01(Intent intent) throws Exception {
        String queryParameter;
        ThreadKey threadKeyA0P;
        Uri data = intent.getData();
        Preconditions.checkNotNull(data);
        String authority = data.getAuthority();
        List<String> pathSegments = data.getPathSegments();
        String str = pathSegments.isEmpty() ? "" : (String) C18N.A0p(pathSegments);
        String string = data.toString();
        if ("user".equals(authority)) {
            intent.putExtra("user_id", str);
            return;
        }
        if ("groupthreadfbid".equals(authority)) {
            threadKeyA0P = ThreadKey.A0A(Long.parseLong(str));
        } else if (string.startsWith("fb-messenger://advanced_crypto_one_to_one/")) {
            threadKeyA0P = ThreadKey.A02(Long.parseLong(str));
        } else if (string.startsWith("fb-messenger://advanced_crypto_group/")) {
            threadKeyA0P = ThreadKey.A01(Long.parseLong(str));
        } else if ("social_channel".equals(authority)) {
            threadKeyA0P = ThreadKey.A0P(C2M9.A0S, Long.parseLong(str));
        } else if ("broadcast_channel".equals(authority)) {
            threadKeyA0P = ThreadKey.A07(Long.parseLong(str));
        } else if (ECE.A00(146).equals(authority)) {
            threadKeyA0P = ThreadKey.A0Q(str, true);
            if (threadKeyA0P == null || !threadKeyA0P.A17()) {
                return;
            }
        } else if (!"community_subthread".equals(authority) || (queryParameter = data.getQueryParameter("subthread_fbid")) == null) {
            return;
        } else {
            threadKeyA0P = ThreadKey.A0P(C2M9.A0A, Long.parseLong(queryParameter));
        }
        intent.putExtra("thread_key", threadKeyA0P);
    }

    public C2AC A02(C5QV c5qv, Message message, NavigationTrigger navigationTrigger, boolean z, boolean z2) {
        if (z2) {
            ((C45E) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66317)).AFz(message.A0V, "SendMessage");
        } else {
            ((C1OG) this.A02.get()).A01(message.A0V);
        }
        ((MessagingPerformanceLogger) this.A00.get()).A0l(message.A1q);
        return C2AA.A00(new C64812we(this, 0), ((C5QQ) this.A03.get()).A0N(c5qv, null, message, null, navigationTrigger, "app", null, z), (Executor) this.A04.get());
    }

    public String A03() {
        return Long.toString(((C51X) this.A06.get()).A02());
    }

    public void A04(ThreadKey threadKey, Boolean bool) {
        C117575fp c117575fp = (C117575fp) this.A07.get();
        ThreadSummary threadSummaryBJ9 = C36611i3.A00((C36611i3) c117575fp.A02.get(), threadKey).BJ9(threadKey);
        if (threadSummaryBJ9 != null) {
            C117575fp.A01(threadSummaryBJ9, c117575fp, true, bool.booleanValue());
        } else {
            ((C180528eM) c117575fp.A04.get()).A06(threadKey);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(Intent intent, Message message) {
        boolean z;
        String stringExtra;
        String strA00;
        PushProperty pushProperty;
        ParticipantInfo participantInfo;
        String str;
        SecretString secretString;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        C45E c45e = (C45E) AbstractC272018e.A08(FbInjector.A00(), null, 66317);
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            z = threadKey.A1H();
        }
        EnumC110885Ia enumC110885Ia = (EnumC110885Ia) (Build.VERSION.SDK_INT >= 33 ? intent.getSerializableExtra("notification_push_source", EnumC110885Ia.class) : intent.getSerializableExtra("notification_push_source"));
        if (enumC110885Ia == null) {
            enumC110885Ia = EnumC110885Ia.A04;
        }
        if (enumC110885Ia == EnumC110885Ia.A03) {
            if (!z) {
                stringExtra = message.A1f;
                strA00 = stringExtra != null ? C4IP.A00(stringExtra) : null;
            }
            pushProperty = new PushProperty(enumC110885Ia, null, null, null, stringExtra, strA00, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
            if (z) {
                this.A05.get();
                if (threadKey == null || (participantInfo = message.A0L) == null || (str = participantInfo.A0G.f3830id) == null || ((((secretString = participantInfo.A0A) == null || (stringExtra2 = secretString.A00) == null) && (stringExtra2 = intent.getStringExtra("cc_notif_direct_reply_fallback_sender_name")) == null) || (stringExtra3 = intent.getStringExtra("cc_notif_direct_reply_msg_id")) == null || (stringExtra4 = intent.getStringExtra("communityID")) == null || (stringExtra5 = intent.getStringExtra("groupID")) == null)) {
                    return false;
                }
                String stringExtra6 = intent.getStringExtra(AbstractC93724aA.A00(194));
                String stringExtra7 = intent.getStringExtra("subthread_fbid");
                int intExtra = intent.getIntExtra(AbstractC93724aA.A00(322), 0);
                String stringExtra8 = intent.getStringExtra("cc_notif_direct_reply_title");
                if (stringExtra8 == null) {
                    stringExtra8 = "";
                }
                String stringExtra9 = intent.getStringExtra("cc_notif_direct_reply_subtitle");
                if (stringExtra9 == null) {
                    stringExtra9 = "";
                }
                String stringExtra10 = intent.getStringExtra("cc_notif_direct_reply_icon");
                String stringExtra11 = intent.getStringExtra("cc_notif_direct_reply_community_notif_id");
                String str2 = message.A0F().A00;
                String strA0b = AbstractC10760Rg.A0b(stringExtra2, str2 != null ? str2 : "", ':');
                String strA03 = C24750yX.A03(EnumC83273tb.A20);
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                String lowerCase = strA03.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                c45e.BmB(new MessengerCommunityChatNotification(message, C2A9.A0N, threadKey, pushProperty, lowerCase, stringExtra8, stringExtra9, strA0b, stringExtra4, stringExtra5, stringExtra3, stringExtra10, stringExtra11, str, null, null, stringExtra6, stringExtra7, null, null, intExtra, false, true, false, true, false, false, false));
                return true;
            }
            NewMessageNotification newMessageNotificationA04 = ((C90254Jb) this.A01.get()).A04(message, ServerMessageAlertFlags.A05, pushProperty);
            newMessageNotificationA04.A0B = true;
            c45e.BmW(newMessageNotificationA04);
            return true;
        }
        if (!z) {
            pushProperty = new PushProperty(enumC110885Ia);
            NewMessageNotification newMessageNotificationA042 = ((C90254Jb) this.A01.get()).A04(message, ServerMessageAlertFlags.A05, pushProperty);
            newMessageNotificationA042.A0B = true;
            c45e.BmW(newMessageNotificationA042);
            return true;
        }
        stringExtra = intent.getStringExtra("cc_notif_direct_reply_push_notif_id");
        strA00 = intent.getStringExtra("cc_notif_direct_reply_msg_id");
        pushProperty = new PushProperty(enumC110885Ia, null, null, null, stringExtra, strA00, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
        if (z) {
        }
        NewMessageNotification newMessageNotificationA0422 = ((C90254Jb) this.A01.get()).A04(message, ServerMessageAlertFlags.A05, pushProperty);
        newMessageNotificationA0422.A0B = true;
        c45e.BmW(newMessageNotificationA0422);
        return true;
    }
}
