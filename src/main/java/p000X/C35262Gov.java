package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.MessengerSupportInboxNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gov */
/* loaded from: classes7.dex */
public final class C35262Gov implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        boolean zA0Q = C24750yX.A0Q(0, abstractC38141kx, pushProperty);
        if (C273418w.A0D(this.A02) == C02P.A0Q) {
            String strA0w = ECH.A0w(this.A01, abstractC38141kx);
            AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
            if (strA0w == null || abstractC38141kxA0h == null) {
                return;
            }
            long jA03 = C0FA.A03(abstractC38141kxA0h.A0G("si_id"), 0L);
            if (jA03 != 0) {
                MessengerSupportInboxNotification messengerSupportInboxNotification = new MessengerSupportInboxNotification(EnumC83273tb.A1j, pushProperty);
                messengerSupportInboxNotification.A01 = strA0w;
                messengerSupportInboxNotification.A00 = jA03;
                messengerSupportInboxNotification.A02 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((C45E) AbstractC93744aC.A0f(this.A00, 66317)).Bmm(messengerSupportInboxNotification);
                messengerSupportInboxNotification.A02 = zA0Q;
            }
        }
    }
}
