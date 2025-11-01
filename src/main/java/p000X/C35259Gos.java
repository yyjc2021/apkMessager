package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerFbPayReferralExpirationNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gos */
/* loaded from: classes7.dex */
public final class C35259Gos implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        AbstractC93764aE.A13(abstractC38141kx, pushProperty, fbUserSession);
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, this.A01.A00, abstractC38141kx);
        if (strA0w == null || strA0w.length() == 0 || threadKeyA0N == null) {
            return;
        }
        MessengerFbPayReferralExpirationNotification messengerFbPayReferralExpirationNotification = new MessengerFbPayReferralExpirationNotification(EnumC83273tb.A2u, pushProperty);
        messengerFbPayReferralExpirationNotification.A00 = threadKeyA0N;
        messengerFbPayReferralExpirationNotification.A01 = strA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECJ.A15(this.A00, messengerFbPayReferralExpirationNotification);
    }
}
