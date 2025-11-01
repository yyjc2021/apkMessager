package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.notify.MessengerNoteMentionNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp9 implements InterfaceC162447ik {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A01 = AbstractC93734aB.A0c();

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0I(abstractC38141kx, pushProperty);
        String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        String strA00 = C126325wx.A00(abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4A0I, abstractC38141kx);
        String strA0J2 = C0FA.A0J(abstractC38141kxA0l != null ? abstractC38141kxA0l.A0G("n") : null, null);
        String strA0J3 = C0FA.A0J(abstractC38141kxA0l != null ? abstractC38141kxA0l.A0G("a") : null, null);
        if (C273418w.A0D(this.A01) != C02P.A0Q || strA0J == null || strA0J.length() == 0 || strA00 == null || strA00.length() == 0 || strA0J2 == null || strA0J2.length() == 0 || strA0J3 == null || strA0J3.length() == 0) {
            return;
        }
        MessengerNoteMentionNotification messengerNoteMentionNotification = new MessengerNoteMentionNotification(EnumC83273tb.A2l, pushProperty);
        messengerNoteMentionNotification.A03 = strA0J;
        messengerNoteMentionNotification.A00 = strA00;
        messengerNoteMentionNotification.A01 = strA0J2;
        messengerNoteMentionNotification.A02 = strA0J3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C45E) AbstractC93754aD.A0l(66317)).BmB(messengerNoteMentionNotification);
    }
}
