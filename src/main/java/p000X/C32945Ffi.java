package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.notify.BaseMessengerChannelsNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDefaultNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDirectInviteNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsNewChannelNotification;

/* renamed from: X.Ffi */
/* loaded from: classes7.dex */
public final class C32945Ffi {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C1ZI A08;

    public final void A00(Context context, Intent intent, FbUserSession fbUserSession, BaseMessengerChannelsNotification baseMessengerChannelsNotification, int i) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        PendingIntent pendingIntentA05 = ((C126775xz) C273418w.A0D(this.A04)).A05(intent, baseMessengerChannelsNotification, i);
        PendingIntent pendingIntentA0D = ((C126775xz) C273418w.A0D(this.A04)).A0D(baseMessengerChannelsNotification, null, i);
        C5V0 c5v0A02 = ((C100474md) C273418w.A0D(this.A03)).A02(context, fbUserSession, baseMessengerChannelsNotification, i);
        C1518078k.A04(c5v0A02, this.A05);
        boolean z = baseMessengerChannelsNotification instanceof MessengerChannelsNewChannelNotification;
        c5v0A02.A0K(z ? ((MessengerChannelsNewChannelNotification) baseMessengerChannelsNotification).A06 : baseMessengerChannelsNotification instanceof MessengerChannelsDirectInviteNotification ? ((MessengerChannelsDirectInviteNotification) baseMessengerChannelsNotification).A05 : ((MessengerChannelsDefaultNotification) baseMessengerChannelsNotification).A09);
        c5v0A02.A0J(z ? ((MessengerChannelsNewChannelNotification) baseMessengerChannelsNotification).A04 : baseMessengerChannelsNotification instanceof MessengerChannelsDirectInviteNotification ? ((MessengerChannelsDirectInviteNotification) baseMessengerChannelsNotification).A03 : ((MessengerChannelsDefaultNotification) baseMessengerChannelsNotification).A06);
        c5v0A02.A0A(pendingIntentA05);
        c5v0A02.A0B(pendingIntentA0D);
        ((C1518078k) c5v0A02).A03 = 1;
        c5v0A02.A0M(true);
        C03G c03g = new C03G();
        Bitmap bitmapA03 = ((C876846i) C273418w.A0D(this.A06)).A03(EnumC34131dQ.A52, EnumC45771zl.SIZE_32);
        c03g.element = bitmapA03;
        long j = Long.parseLong(z ? ((MessengerChannelsNewChannelNotification) baseMessengerChannelsNotification).A01 : baseMessengerChannelsNotification instanceof MessengerChannelsDirectInviteNotification ? ((MessengerChannelsDirectInviteNotification) baseMessengerChannelsNotification).A01 : ((MessengerChannelsDefaultNotification) baseMessengerChannelsNotification).A05);
        String str = z ? ((MessengerChannelsNewChannelNotification) baseMessengerChannelsNotification).A05 : baseMessengerChannelsNotification instanceof MessengerChannelsDirectInviteNotification ? ((MessengerChannelsDirectInviteNotification) baseMessengerChannelsNotification).A04 : ((MessengerChannelsDefaultNotification) baseMessengerChannelsNotification).A08;
        if (str != null) {
            C126595xf c126595xf = new C126595xf(fbUserSession, AbstractC93744aC.A0K(this.A02), baseMessengerChannelsNotification, new GoN(c5v0A02, baseMessengerChannelsNotification, this, c03g, i, j), this.A08);
            ((C126605xg) C273418w.A0D(this.A01)).A00(fbUserSession, c126595xf);
            ((C876846i) C273418w.A0D(this.A06)).A0A(c126595xf, str);
        } else {
            if (bitmapA03 != null) {
                C273418w.A0G(this.A06);
                c5v0A02.A0D(bitmapA03.copy(bitmapA03.getConfig(), bitmapA03.isMutable()));
            }
            ECI.A1D(c5v0A02, ECH.A0P(this.A07), baseMessengerChannelsNotification, String.valueOf(j), i);
        }
    }
}
