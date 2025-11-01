package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;

/* loaded from: classes7.dex */
public final class GB9 {
    public int A00;
    public final C273418w A03 = C273518x.A00(98432);
    public final C273418w A05 = C273318u.A00(66266);
    public final C273418w A02 = C273318u.A00(82985);
    public final C273418w A01 = C273518x.A00(82986);
    public final C273418w A04 = C273518x.A00(81927);
    public final Handler A06 = AnonymousClass001.A09();

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00c2, code lost:
    
        if (r0 == false) goto L101;
     */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, Runnable runnable, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean zAc7;
        ?? A0Q = C24750yX.A0Q(0, fbUserSession, context);
        if (messagingNotification instanceof BackgroundAccountNotification) {
            str2 = ((BackgroundAccountNotification) messagingNotification).A03;
        } else {
            if (!(messagingNotification instanceof BackgroundAccountReplyReminderNotification)) {
                return EnumC126405xC.A04;
            }
            str2 = ((BackgroundAccountReplyReminderNotification) messagingNotification).A04;
        }
        InterfaceC36412HRm interfaceC36412HRm = (InterfaceC36412HRm) C272118f.A01(98432);
        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(this.A03)).AX5(str2);
        int size = interfaceC36412HRm.AX6().size();
        PushProperty pushProperty = messagingNotification.A03;
        Integer numValueOf = pushProperty != null ? Integer.valueOf(pushProperty.A00) : null;
        if (size < A0Q) {
            if (this.A00 >= 3) {
                ((C110905Ic) C273418w.A0D(this.A04)).A08(pushProperty, "background_account_fetch_retry_limit_hit");
                this.A00 = 0;
                return EnumC126405xC.A0A;
            }
            if (numValueOf != null) {
                ((C110905Ic) C273418w.A0D(this.A04)).A07(numValueOf.intValue(), "retrying_account_fetch");
            }
            this.A00++;
            this.A06.postDelayed(new HFC(context, fbUserSession, this, messagingNotification, runnable, str), 500L);
            return EnumC126405xC.A02;
        }
        this.A00 = 0;
        if (messengerAccountInfoAX5 != null && messengerAccountInfoAX5.A0A != null) {
            if (NotificationType.A3h.A00(str) || NotificationType.A3i.A00(str)) {
                boolean zA1X = C18N.A1X(C1CO.A08(), 2342165874053631428L);
                String str9 = messengerAccountInfoAX5.A0A;
                if (str9 == null) {
                    throw AnonymousClass001.A0O();
                }
                zAc7 = C273418w.A0B(AbstractC33526Fr5.A00).Ac7(AbstractC93744aC.A0N(C28061Ce.A01, C1DM.A5N, "setting", str9), false);
                if (!zA1X) {
                }
                runnable.run();
                return EnumC126405xC.A09;
            }
            if (NotificationType.A3g.A00(str)) {
                if (!messengerAccountInfoAX5.A0E) {
                    zAc7 = C24750yX.areEqual(messengerAccountInfoAX5.A0A, C273418w.A0D(this.A05));
                }
                runnable.run();
                return EnumC126405xC.A09;
            }
        }
        if (pushProperty != null) {
            str4 = pushProperty.A0A;
            str3 = pushProperty.A0G;
            str5 = pushProperty.A0C;
            str6 = pushProperty.A09;
            str7 = pushProperty.A0I;
            str8 = pushProperty.A0F;
        } else {
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        C273418w.A0G(this.A01);
        Integer numA01 = C82823sl.A01(messagingNotification);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(messagingNotification.A02.toString());
        sbA0k.append(" - notif_suppressed");
        sbA0k.append(messengerAccountInfoAX5 == null ? " - account_is_not_in_list" : " - account_is_not_eligible");
        sbA0k.append(" - account_number=");
        sbA0k.append(size);
        ((C110905Ic) C273418w.A0D(this.A04)).A09(pushProperty, "background_account_not_found");
        ((C94424bR) C273418w.A0D(this.A02)).A04(numA01, "open_message", AbstractC76793hO.A00(194), str4, str3, str5, str6, str7, str8, sbA0k.toString());
        return EnumC126405xC.A0A;
    }
}
