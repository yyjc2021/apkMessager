package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.app.NotificationCompat$BigTextStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.friendinstall.notificationhandler.FriendInstallNotificationHandlerImplementation;
import com.facebook.messaging.notify.FriendInstallNotification;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.ProductExtras;
import com.facebook.messaging.payments.plugins.p2p.notificationhandler.PaymentNotificationHandlerImplementation;

/* renamed from: X.ErA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31709ErA extends AbstractC37843Hyi {

    /* renamed from: $t */
    public final int f1725$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C31709ErA(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1725$t = i;
        this.A00 = obj;
        this.A02 = obj5;
        this.A05 = obj2;
        this.A01 = obj3;
        this.A03 = obj6;
        this.A04 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(Bitmap bitmap) {
        String str;
        String str2;
        Uri uriA06;
        Intent intentA08;
        Context context = (Context) this.A01;
        C126775xz c126775xz = (C126775xz) AbstractC272018e.A07(context, 100516);
        PaymentNotification paymentNotification = (PaymentNotification) this.A05;
        ProductExtras productExtras = paymentNotification.A02;
        if (productExtras != null) {
            String str3 = paymentNotification.A04;
            if (AbstractC29281Ij.A0D(str3)) {
                EnumC32440FKh enumC32440FKh = paymentNotification.A01;
                if (enumC32440FKh == EnumC32440FKh.A03) {
                    int i = paymentNotification.A00;
                    MJ7[] mj7Arr = C48401N2t.A02;
                    int i2 = 0;
                    while (i != mj7Arr[i2].ordinal()) {
                        i2++;
                        if (i2 >= 3) {
                            String str4 = paymentNotification.A06;
                            uriA06 = (str4 != null ? AbstractC93734aB.A0H(C18M.A00(1282)).buildUpon().appendPath(str4) : AbstractC93734aB.A0H(C18M.A00(183)).buildUpon().appendPath(paymentNotification.A04)).build();
                            if (uriA06 == null) {
                                return;
                            }
                            intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                            intentA08.setData(uriA06);
                        }
                    }
                    str = paymentNotification.A05;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    str2 = "requests";
                } else {
                    if (enumC32440FKh != EnumC32440FKh.A04) {
                        return;
                    }
                    str = paymentNotification.A05;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    str2 = "transfers";
                }
                uriA06 = ECG.A06(AbstractC93734aB.A0H("fb-messenger://payments/").buildUpon().appendPath(str2).appendPath(str));
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(uriA06);
            } else {
                C51S c51s = (C51S) this.A04;
                C06D.A02(str3);
                intentA08 = new Intent("android.intent.action.VIEW", ((C122035or) ((PaymentNotificationHandlerImplementation) this.A00).A00.get()).A09(c51s.A02(Long.parseLong(str3))));
                intentA08.putExtra("notification_product_extras", productExtras);
            }
        }
        intentA08.putExtra("from_notification", true);
        String str5 = paymentNotification.A05;
        PendingIntent pendingIntentA0B = c126775xz.A0B(intentA08, paymentNotification, str5, 10014);
        PendingIntent pendingIntentA0D = c126775xz.A0D(paymentNotification, str5, 10014);
        C100474md c100474md = (C100474md) AbstractC272018e.A07(context, 67056);
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, paymentNotification, 10014);
        c5v0A02.A0K(paymentNotification.A08);
        String str6 = paymentNotification.A03;
        c5v0A02.A0J(str6);
        c5v0A02.A0L(paymentNotification.A07);
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
        notificationCompat$BigTextStyle.A0A(str6);
        c5v0A02.A0I(notificationCompat$BigTextStyle);
        c5v0A02.A0D(bitmap);
        c5v0A02.A0A(pendingIntentA0B);
        c5v0A02.A0B(pendingIntentA0D);
        c5v0A02.A0M(true);
        ((AnonymousClass531) AbstractC272018e.A07(context, 67054)).A08(c5v0A02.A06(), (MessagingNotification) this.A03, str5, 10014);
        paymentNotification.A09 = true;
        ((MessagingNotification) paymentNotification).A00 = true;
        ((C5JQ) ((PaymentNotificationHandlerImplementation) this.A00).A02.get()).A02(fbUserSession, paymentNotification);
    }

    private final void A07(Bitmap bitmap) {
        Context context = (Context) this.A00;
        C126775xz c126775xz = (C126775xz) C273318u.A05(context, 100516);
        FriendInstallNotification friendInstallNotification = (FriendInstallNotification) this.A02;
        Intent intent = (Intent) this.A05;
        String str = friendInstallNotification.A01;
        PendingIntent pendingIntentA0A = c126775xz.A0A(intent, friendInstallNotification, str, 10003);
        PendingIntent pendingIntentA0D = c126775xz.A0D(friendInstallNotification, str, 10003);
        C100474md c100474md = (C100474md) C273318u.A05(context, 67056);
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, friendInstallNotification, 10003);
        c5v0A02.A0K(friendInstallNotification.A03);
        String str2 = friendInstallNotification.A00;
        c5v0A02.A0J(str2);
        c5v0A02.A0L(friendInstallNotification.A02);
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
        notificationCompat$BigTextStyle.A0A(str2);
        c5v0A02.A0I(notificationCompat$BigTextStyle);
        c5v0A02.A0D(bitmap);
        c5v0A02.A0A(pendingIntentA0A);
        c5v0A02.A0B(pendingIntentA0D);
        c5v0A02.A0M(true);
        ((AnonymousClass531) C273318u.A05(context, 67054)).A08(ECG.A04(c5v0A02), (MessagingNotification) this.A03, str, 10003);
        friendInstallNotification.A04 = true;
        ((MessagingNotification) friendInstallNotification).A00 = true;
        C5JQ.A00(fbUserSession, ((FriendInstallNotificationHandlerImplementation) this.A04).A02, friendInstallNotification);
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        if (this.f1725$t != 0) {
            A06(null);
        } else {
            A07(null);
        }
    }

    @Override // p000X.AbstractC37843Hyi
    public void A05(Bitmap bitmap) {
        if (this.f1725$t != 0) {
            A06(bitmap);
        } else {
            A07(bitmap);
        }
    }
}
