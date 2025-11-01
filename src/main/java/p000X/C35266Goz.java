package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDirectInviteNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsNewChannelNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Goz */
/* loaded from: classes7.dex */
public final class C35266Goz implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        ThreadKey threadKeyA0N;
        String strA0q;
        String strA0q2;
        String strA0q3;
        MessengerChannelsDirectInviteNotification messengerChannelsDirectInviteNotification;
        AbstractC93764aE.A13(abstractC38141kx, pushProperty, fbUserSession);
        if (ECH.A0Q(this.A02).A00().A02()) {
            String str = pushProperty.A0D;
            String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
            String strA0w = ECH.A0w(this.A01, abstractC38141kx);
            AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
            if (abstractC38141kxA0h != null) {
                threadKeyA0N = ECI.A0N(fbUserSession, this.A01.A00, abstractC38141kxA0h);
                strA0q = AbstractC93744aC.A0q(abstractC38141kxA0h, "rc_url", null);
                strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0h, "lh", null);
                C273418w.A0G(this.A01);
                strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0h, "d", null);
            } else {
                threadKeyA0N = null;
                strA0q = null;
                strA0q2 = null;
                strA0q3 = null;
            }
            if (C273418w.A0D(this.A03) != C02P.A0Q || strA0J == null || strA0J.length() == 0 || strA0w == null || strA0w.length() == 0 || strA0q2 == null || strA0q2.length() == 0 || threadKeyA0N == null) {
                return;
            }
            NotificationType notificationType = NotificationType.A1E;
            NotificationType notificationTypeA00 = AbstractC126305wv.A00(str != null ? AbstractC93754aD.A0t(str) : null);
            if (notificationTypeA00 != null) {
                C7UO c7uo = C7UO.$redex_init_class;
                int iOrdinal = notificationTypeA00.ordinal();
                if (iOrdinal == 292) {
                    String strA0g = C18O.A0g(threadKeyA0N);
                    C24750yX.A0G(strA0g, 3);
                    MessengerChannelsDirectInviteNotification messengerChannelsDirectInviteNotification2 = new MessengerChannelsDirectInviteNotification(EnumC83273tb.A1t, pushProperty);
                    messengerChannelsDirectInviteNotification2.A05 = strA0J;
                    messengerChannelsDirectInviteNotification2.A03 = strA0w;
                    messengerChannelsDirectInviteNotification2.A01 = strA0g;
                    messengerChannelsDirectInviteNotification2.A02 = strA0q2;
                    messengerChannelsDirectInviteNotification2.A04 = strA0q;
                    messengerChannelsDirectInviteNotification2.A00 = pushProperty;
                    messengerChannelsDirectInviteNotification = messengerChannelsDirectInviteNotification2;
                } else {
                    if (iOrdinal != 343) {
                        return;
                    }
                    String strA0g2 = C18O.A0g(threadKeyA0N);
                    C24750yX.A0G(strA0g2, 3);
                    MessengerChannelsNewChannelNotification messengerChannelsNewChannelNotification = new MessengerChannelsNewChannelNotification(EnumC83273tb.A1u, pushProperty);
                    messengerChannelsNewChannelNotification.A06 = strA0J;
                    messengerChannelsNewChannelNotification.A04 = strA0w;
                    messengerChannelsNewChannelNotification.A01 = strA0g2;
                    messengerChannelsNewChannelNotification.A03 = strA0q2;
                    messengerChannelsNewChannelNotification.A05 = strA0q;
                    messengerChannelsNewChannelNotification.A00 = pushProperty;
                    messengerChannelsNewChannelNotification.A02 = strA0q3;
                    messengerChannelsDirectInviteNotification = messengerChannelsNewChannelNotification;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECJ.A15(this.A00, messengerChannelsDirectInviteNotification);
            }
        }
    }
}
