package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.constants.PushProperty;

/* loaded from: classes7.dex */
public final class Gp2 implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C118315hS A05;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0h;
        int iA04 = AbstractC93754aD.A04(abstractC38141kx, fbUserSession, 0);
        if (!ECH.A0Q(this.A03).A00().A02() || (abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx)) == null) {
            return;
        }
        C273418w.A0G(this.A01);
        String strA0J = C0FA.A0J(abstractC38141kxA0h.A0G("n"), null);
        ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, this.A01.A00, abstractC38141kxA0h);
        if (C273418w.A0D(this.A04) != C02P.A0Q || strA0J == null) {
            return;
        }
        ((C4DC) C273418w.A0D(this.A02)).A00(strA0J);
        C22369AkV.A04(CO7.A0R, ECI.A0t(threadKeyA0N), null, null, C05A.A03(AbstractC22356AkH.A1b(TraceFieldType.MsgId, strA0J, C18N.A17("recall_reason", "msg_unsend"))), 112, iA04, 66, 3);
    }
}
