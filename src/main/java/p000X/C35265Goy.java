package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.notifications.MessengerMemoriesNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Goy */
/* loaded from: classes7.dex */
public final class C35265Goy implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C18O.A1K(abstractC38141kx, 0, pushProperty);
        String strA0w = ECH.A0w(this.A02, abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A02, abstractC38141kx);
        String strA0r = abstractC38141kxA0h != null ? AbstractC93754aD.A0r(abstractC38141kxA0h, "uuri") : null;
        if (C273418w.A0D(this.A03) != C02P.A0Q || strA0w == null || strA0w.length() == 0 || strA0r == null || strA0r.length() == 0) {
            C18960nH.A0E("MessengerMemoriesNotificationDataProcessor", "processNotificationData received invalid payload");
            return;
        }
        String strA0r2 = AbstractC93754aD.A0r(abstractC38141kxA0h, "j_u");
        MessengerMemoriesNotification messengerMemoriesNotification = new MessengerMemoriesNotification(EnumC83273tb.A2c, pushProperty);
        messengerMemoriesNotification.A02 = strA0w;
        messengerMemoriesNotification.A01 = strA0r;
        messengerMemoriesNotification.A03 = strA0r2;
        messengerMemoriesNotification.A00 = pushProperty;
        messengerMemoriesNotification.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C120065lK.A01((C120065lK) C273418w.A0D(this.A01), 5L, 0L, 3L);
        ECJ.A15(this.A00, messengerMemoriesNotification);
    }
}
