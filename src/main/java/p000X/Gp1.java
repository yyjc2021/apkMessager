package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDefaultNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp1 implements InterfaceC162447ik {
    public C50612Kw A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        Integer num;
        AbstractC93764aE.A13(abstractC38141kx, pushProperty, fbUserSession);
        if (ECH.A0Q(this.A04).A00().A02()) {
            C273418w.A0G(this.A03);
            String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
            String strA0w = ECH.A0w(this.A03, abstractC38141kx);
            AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A03, abstractC38141kx);
            if (abstractC38141kxA0h != null) {
                ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, this.A03.A00, abstractC38141kxA0h);
                C273418w.A0G(this.A03);
                String strA0J = C0FA.A0J(abstractC38141kxA0h.A0G("rc_url"), null);
                String str = pushProperty.A0D;
                String strA0t = str != null ? AbstractC93754aD.A0t(str) : null;
                if (strA0t == null) {
                    strA0t = "";
                }
                EnumC83273tb enumC83273tbA00 = EnumC83273tb.A00(strA0t);
                C273418w.A0G(this.A03);
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0h, MDq.__redex_internal_original_name, null);
                C273418w.A0G(this.A03);
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0h, "adm_id", null);
                C273418w.A0G(this.A03);
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0h, "bc_mn", null);
                C273418w.A0G(this.A03);
                switch (C0FA.A02(abstractC38141kxA0h.A0G("tt"), 0)) {
                    case 152:
                        num = C0RG.A0C;
                        break;
                    case 153:
                        num = C0RG.A0N;
                        break;
                    case 154:
                        num = C0RG.A00;
                        break;
                    case 155:
                        num = C0RG.A01;
                        break;
                    default:
                        num = null;
                        break;
                }
                if (!this.A00.contains(enumC83273tbA00) || C273418w.A0D(this.A05) != C02P.A0Q || strA0w == null || strA0w.length() == 0 || threadKeyA0N == null) {
                    return;
                }
                if (strA0r == null) {
                    strA0r = "";
                }
                String strA0g = C18O.A0g(threadKeyA0N);
                Integer numA0n = strA0q3 != null ? ECG.A0n(strA0q3) : null;
                C24750yX.A0G(strA0g, 3);
                MessengerChannelsDefaultNotification messengerChannelsDefaultNotification = new MessengerChannelsDefaultNotification(enumC83273tbA00, pushProperty);
                messengerChannelsDefaultNotification.A09 = strA0r;
                messengerChannelsDefaultNotification.A06 = strA0w;
                messengerChannelsDefaultNotification.A05 = strA0g;
                messengerChannelsDefaultNotification.A08 = strA0J;
                messengerChannelsDefaultNotification.A07 = strA0q;
                messengerChannelsDefaultNotification.A03 = num;
                messengerChannelsDefaultNotification.A04 = strA0q2;
                messengerChannelsDefaultNotification.A01 = pushProperty;
                messengerChannelsDefaultNotification.A00 = enumC83273tbA00;
                messengerChannelsDefaultNotification.A02 = numA0n;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((C45E) C273418w.A0D(this.A02)).BmB(messengerChannelsDefaultNotification);
            }
        }
    }
}
