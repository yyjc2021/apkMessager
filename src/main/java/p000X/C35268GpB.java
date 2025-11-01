package p000X;

import android.app.NotificationChannel;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.friending.notifications.FriendRequestNotification;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.GpB */
/* loaded from: classes7.dex */
public final class C35268GpB implements InterfaceC162447ik {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93734aB.A0c();
    public final C273418w A01 = C273318u.A00(100141);

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        int i;
        boolean zA0Q = C24750yX.A0Q(0, abstractC38141kx, pushProperty);
        C24750yX.A0G(fbUserSession, 2);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        c0m4A0I.get();
        String strA00 = C126325wx.A00(abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4A0I, abstractC38141kx);
        String strA0q = abstractC38141kxA0l != null ? AbstractC93744aC.A0q(abstractC38141kxA0l, "mgi", null) : null;
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0q2 = abstractC38141kxA0l != null ? AbstractC93744aC.A0q(abstractC38141kxA0l, "uuri", null) : null;
        if (C273418w.A0D(this.A02) != C02P.A0Q || strA0r == null || strA0r.length() == 0 || strA00 == null || strA00.length() == 0 || strA0q2 == null || strA0q2.length() == 0) {
            C18960nH.A0E("FriendRequestNotificationDataProcessor", "processNotificationData received invalid payload");
            return;
        }
        String strA0J = C0FA.A0J(abstractC38141kxA0l.A0G("notif_type"), null);
        if (strA0J == null) {
            strA0J = "";
        }
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0l, "PushNotifID", null);
        if (strA0q3 == null) {
            strA0q3 = "";
        }
        String str = pushProperty.A0F;
        if (str == null) {
            str = "";
        }
        FriendRequestNotification friendRequestNotification = new FriendRequestNotification(EnumC83273tb.A1h, pushProperty);
        friendRequestNotification.A07 = strA0r;
        friendRequestNotification.A02 = strA00;
        friendRequestNotification.A01 = strA0q2;
        friendRequestNotification.A04 = strA0q;
        friendRequestNotification.A05 = strA0J;
        friendRequestNotification.A03 = strA0q3;
        friendRequestNotification.A06 = str;
        friendRequestNotification.A00 = pushProperty;
        friendRequestNotification.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextA00 = FbInjector.A00();
        C0M4 c0m4 = this.A01.A00;
        GQ6 gq6 = (GQ6) c0m4.get();
        GQ6.A00(Pil.NOTIF_RECEIVED_PUSH, gq6, strA0q3, str, strA0J);
        GQ6.A01(Pim.NOTIF_RECEIVED_PUSH, gq6, strA0q3, str);
        if (C18N.A1X(ECF.A0w(66942), 72341048994830797L)) {
            C24750yX.A0F(contextA00);
            try {
                C34171GAn c34171GAn = (C34171GAn) C1C7.A02(null, fbUserSession, 100140);
                NotificationChannel notificationChannelA0E = ((C40341pU) C272118f.A01(66069)).A0E(C37501jc.A01(c34171GAn.A00) ? AbstractC76793hO.A00(571) : C37501jc.A00(c34171GAn.A00) ? AbstractC76793hO.A00(572) : "messenger_orca_550_friend_requests");
                if (notificationChannelA0E != null) {
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c34171GAn.A02);
                    C28051Cd c28051Cd = C34171GAn.A04;
                    if (C37501jc.A01(c34171GAn.A00)) {
                        i = 1;
                    } else {
                        i = 4;
                        if (C37501jc.A00(c34171GAn.A00)) {
                            i = 2;
                        }
                    }
                    int iAtr = fbSharedPreferencesA0B.Atr(c28051Cd, i);
                    int importance = notificationChannelA0E.getImportance();
                    if (iAtr != importance) {
                        C48c c48cA0A = C273418w.A0A(c34171GAn.A02);
                        c48cA0A.Ck8(c28051Cd, importance);
                        c48cA0A.commit();
                        if (importance == zA0Q || importance == 2) {
                            ((GQ6) c0m4.get()).A02(EnumC32512FNo.SILENT);
                        } else if (importance == 4 || importance == 3) {
                            ((GQ6) c0m4.get()).A02(EnumC32512FNo.ON);
                        } else if (importance == 0) {
                            ((GQ6) c0m4.get()).A02(EnumC32512FNo.OFF);
                        }
                    }
                }
            } catch (NoClassDefFoundError unused) {
            }
        }
        C24750yX.A0F(contextA00);
        ECH.A1A(contextA00, friendRequestNotification);
    }
}
