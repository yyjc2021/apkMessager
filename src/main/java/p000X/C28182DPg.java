package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.deepsleepmode.MessengerDeepSleepModeNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.DPg */
/* loaded from: classes6.dex */
public final class C28182DPg implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C18O.A1K(abstractC38141kx, 0, pushProperty);
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("title"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "message", null);
        if (C273418w.A0D(this.A01) != C02P.A0Q || strA0J == null || strA0q == null) {
            return;
        }
        MessengerDeepSleepModeNotification messengerDeepSleepModeNotification = new MessengerDeepSleepModeNotification(EnumC83273tb.A2R, pushProperty);
        messengerDeepSleepModeNotification.A01 = strA0J;
        messengerDeepSleepModeNotification.A00 = strA0q;
        messengerDeepSleepModeNotification.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C45E) AbstractC93744aC.A0f(this.A00, 66317)).BmB(messengerDeepSleepModeNotification);
    }
}
