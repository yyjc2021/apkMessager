package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountrecovery.notifications.PushToSessionNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Got */
/* loaded from: classes7.dex */
public final class C35260Got implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0I(abstractC38141kx, pushProperty);
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        if (strA0w == null) {
            strA0w = "";
        }
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        String strA0J = C0FA.A0J(abstractC38141kxA0h != null ? abstractC38141kxA0h.A0G("path") : null, null);
        if (C273418w.A0D(this.A02) != C02P.A0Q || strA0w.length() == 0 || strA0J == null || strA0J.length() == 0) {
            return;
        }
        EnumC83273tb enumC83273tb = EnumC83273tb.A3b;
        PushToSessionNotification pushToSessionNotification = new PushToSessionNotification(enumC83273tb, pushProperty);
        pushToSessionNotification.A02 = strA0w;
        pushToSessionNotification.A03 = strA0J;
        pushToSessionNotification.A01 = pushProperty;
        pushToSessionNotification.A00 = enumC83273tb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECJ.A15(this.A00, pushToSessionNotification);
    }
}
