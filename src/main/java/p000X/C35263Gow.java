package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketingmessages.MarketingMessagesUnreadOptinReminderNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gow */
/* loaded from: classes7.dex */
public final class C35263Gow implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        ThreadKey threadKeyA0N;
        AbstractC93764aE.A13(abstractC38141kx, pushProperty, fbUserSession);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        if (abstractC38141kxA0h == null || (threadKeyA0N = ECI.A0N(fbUserSession, this.A01.A00, abstractC38141kxA0h)) == null || C273418w.A0D(this.A02) != C02P.A0Q || strA0r == null || strA0r.length() == 0 || strA0w == null || strA0w.length() == 0) {
            return;
        }
        MarketingMessagesUnreadOptinReminderNotification marketingMessagesUnreadOptinReminderNotification = new MarketingMessagesUnreadOptinReminderNotification(EnumC83273tb.A1m, pushProperty);
        marketingMessagesUnreadOptinReminderNotification.A03 = strA0r;
        marketingMessagesUnreadOptinReminderNotification.A02 = strA0w;
        marketingMessagesUnreadOptinReminderNotification.A00 = threadKeyA0N;
        marketingMessagesUnreadOptinReminderNotification.A01 = pushProperty;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECJ.A15(this.A00, marketingMessagesUnreadOptinReminderNotification);
    }
}
