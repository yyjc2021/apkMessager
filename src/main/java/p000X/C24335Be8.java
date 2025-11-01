package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Be8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24335Be8 extends C1H4 {
    public FbUserSession A00;
    public CR5 A01;
    public MigColorScheme A02;
    public User A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ArrayList arrayListAfF = this.A01.A00.A00.AfF();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A0A);
        c53402ZqA0g.A2R(this.A02);
        c53402ZqA0g.A0G();
        c53402ZqA0g.A2S(C18N.A0a(this.A03.A17));
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC93744aC.A1E(c53402ZqA0g, enumC45451zD);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22363AkO.A0J(null, enumC45451zD, 0);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C29X c29xA0I = AbstractC22363AkO.A0I(c29xA0J, enumC45451zD2, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        AbstractC22358AkJ.A1T(c2heA0p, this.A03.A0a.toString());
        c2heA0p.A2p(this.A02);
        c2heA0p.A2Q();
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA0I, c2heA0p);
        if (arrayListAfF.isEmpty()) {
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            c2heA05.A2q(c41681s62.A0K(2132031070));
            c2heA05.A2Q();
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A2p(this.A02);
            AbstractC165617oR.A1G(c2heA05, enumC45451zD2);
            AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        } else {
            Iterator it = arrayListAfF.iterator();
            while (it.hasNext()) {
                AbstractC22357AkI.A1J(c2h4A0V, it);
            }
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
