package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cowatch.notifications.MessengerCowatchVideoStartedNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.DPh */
/* loaded from: classes6.dex */
public final class C28183DPh implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(abstractC38141kx, 0);
        C18P.A1I(pushProperty, fbUserSession);
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("title"), null);
        C273418w.A0G(this.A01);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        String strA0J2 = C0FA.A0J(abstractC38141kxA0G != null ? abstractC38141kxA0G.A0G("csid") : null, null);
        boolean zA0L = C0FA.A0L(abstractC38141kxA0G != null ? abstractC38141kxA0G.A0G("is_audio_only") : null, false);
        ThreadKey threadKeyA02 = abstractC38141kxA0G != null ? ((C126325wx) C273418w.A0D(this.A01)).A02(fbUserSession, abstractC38141kxA0G) : null;
        C273418w.A0G(this.A01);
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (C273418w.A0D(this.A02) != C02P.A0Q || strA00 == null || strA00.length() == 0 || strA0J == null || strA0J.length() == 0 || strA0J2 == null || strA0J2.length() == 0 || threadKeyA02 == null || abstractC38141kxA0G == null) {
            return;
        }
        MessengerCowatchVideoStartedNotification messengerCowatchVideoStartedNotification = new MessengerCowatchVideoStartedNotification(EnumC83273tb.A2Q, pushProperty);
        messengerCowatchVideoStartedNotification.A03 = strA0J;
        messengerCowatchVideoStartedNotification.A01 = strA00;
        messengerCowatchVideoStartedNotification.A00 = threadKeyA02;
        messengerCowatchVideoStartedNotification.A02 = strA0J2;
        messengerCowatchVideoStartedNotification.A04 = zA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C45E) AbstractC93744aC.A0f(this.A00, 66317)).BmB(messengerCowatchVideoStartedNotification);
    }
}
