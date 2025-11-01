package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.invites.notifications.MessengerContactInviteNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp5 implements InterfaceC162447ik {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A01 = AbstractC93734aB.A0c();

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C18O.A1K(abstractC38141kx, 0, pushProperty);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        c0m4A0I.get();
        String strA00 = C126325wx.A00(abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4A0I, abstractC38141kx);
        String strA0q = abstractC38141kxA0l != null ? AbstractC93744aC.A0q(abstractC38141kxA0l, "mgi", null) : null;
        if (strA0q == null) {
            strA0q = "";
        }
        C0M4 c0m4 = this.A01.A00;
        Object obj = c0m4.get();
        C02P c02p = C02P.A0Q;
        if (obj == c02p && strA0r != null && strA0r.length() != 0 && strA00 != null && strA00.length() != 0) {
            String strA0J = C0FA.A0J(abstractC38141kxA0l != null ? abstractC38141kxA0l.A0G("notif_type") : null, null);
            if (strA0J == null) {
                strA0J = "";
            }
            String strA0J2 = C0FA.A0J(abstractC38141kxA0l != null ? abstractC38141kxA0l.A0G("PushNotifID") : null, null);
            if (strA0J2 == null) {
                strA0J2 = "";
            }
            String str = pushProperty.A0F;
            if (str == null) {
                str = "";
            }
            if (c0m4.get() == c02p) {
                C24750yX.A0G(strA0J2, 5);
                MessengerContactInviteNotification messengerContactInviteNotification = new MessengerContactInviteNotification(EnumC83273tb.A2a, pushProperty);
                messengerContactInviteNotification.A06 = strA0r;
                messengerContactInviteNotification.A01 = strA00;
                messengerContactInviteNotification.A03 = strA0q;
                messengerContactInviteNotification.A04 = strA0J;
                messengerContactInviteNotification.A02 = strA0J2;
                messengerContactInviteNotification.A05 = str;
                messengerContactInviteNotification.A00 = pushProperty;
                messengerContactInviteNotification.A07 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context contextA00 = FbInjector.A00();
                C24750yX.A0F(contextA00);
                ECH.A1A(contextA00, messengerContactInviteNotification);
                return;
            }
        }
        C18960nH.A0E("MessengerContactInviteNotificationDataProcessor", "processNotificationData received invalid payload");
    }
}
