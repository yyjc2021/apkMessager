package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.notify.MessengerAiAgentsUserOffWaitlistNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gou */
/* loaded from: classes7.dex */
public final class C35261Gou implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C18O.A1K(abstractC38141kx, 0, pushProperty);
        C273418w.A0G(this.A01);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        if (C273418w.A0D(this.A02) != C02P.A0Q || strA0r == null || strA0r.length() == 0 || strA0w == null) {
            C18960nH.A0E("MessengerAiAgentsNotificationDataProcessor", "processNotificationData received invalid payload");
            return;
        }
        MessengerAiAgentsUserOffWaitlistNotification messengerAiAgentsUserOffWaitlistNotification = new MessengerAiAgentsUserOffWaitlistNotification(EnumC83273tb.A1r, pushProperty);
        messengerAiAgentsUserOffWaitlistNotification.A02 = strA0r;
        messengerAiAgentsUserOffWaitlistNotification.A01 = strA0w;
        messengerAiAgentsUserOffWaitlistNotification.A00 = pushProperty;
        messengerAiAgentsUserOffWaitlistNotification.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECJ.A15(this.A00, messengerAiAgentsUserOffWaitlistNotification);
    }
}
