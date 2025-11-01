package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.BjX */
/* loaded from: classes6.dex */
public final class C24670BjX extends C1H4 {
    public int A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC187048r6 A03;
    public QuickReplyItem A04;
    public ThreadKey A05;
    public InterfaceC165037nE A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29287DqC.A00);
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22361AkM.A0P(AbstractC22361AkM.A0Q(C0RG.A08, 0, AbstractC480029j.A03(c479229a)), new C22732Aqe(31, c479229a, this, c2jgA0T)), new C22732Aqe(32, c479229a, this, c2jgA0T));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2p(this.A03.B0P());
        c2heA0p.A2q(this.A04.A0A);
        c2heA0p.A2U();
        c2heA0p.A2Z();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0e(c41681s6, c2h4A0V, c29xA0V);
    }
}
