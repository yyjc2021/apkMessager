package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bob, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24984Bob extends C1H4 {
    public final FbUserSession A00;
    public final AbstractC27651CzM A01;
    public final MigColorScheme A02;
    public final List A03;
    public final List A04;

    public C24984Bob(FbUserSession fbUserSession, AbstractC27651CzM abstractC27651CzM, MigColorScheme migColorScheme, List list, List list2) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, list);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = abstractC27651CzM;
        this.A04 = list;
        this.A03 = list2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C271818c c271818cA00 = C271818c.A00(67762);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, 0);
        long jA04 = AbstractC165617oR.A04();
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(null, num2, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132024576);
        C28261DSh.A01(c2h4A0V, c93934aXA0f, this, 21);
        FbUserSession fbUserSession = this.A00;
        AbstractC27651CzM abstractC27651CzM = this.A01;
        List list = this.A04;
        boolean zA1W = AbstractC22357AkI.A1W(list.size(), C18N.A08(AbstractC22359AkK.A0k((C34781ei) c271818cA00.get(), fbUserSession), 72622365057680409L));
        C24750yX.A0G(abstractC27651CzM, 3);
        C24576Bi1 c24576Bi1 = new C24576Bi1();
        c24576Bi1.A00 = fbUserSession;
        c24576Bi1.A02 = migColorScheme;
        c24576Bi1.A01 = abstractC27651CzM;
        c24576Bi1.A04 = zA1W;
        c24576Bi1.A03 = list;
        c24576Bi1.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24576Bi1);
        C29X c29xA002 = C61672qw.A00(AbstractC22363AkO.A0M(null, EnumC45451zD.A05, 0), num2, 0.0f, 1);
        AbstractC165627oS.A1H(new C22721AqR(null, migColorScheme, 0), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA002);
        List list2 = this.A03;
        boolean zA1W2 = AbstractC22357AkI.A1W(list2.size(), C18N.A08(AbstractC22353AkE.A0i((C34781ei) c271818cA00.get()), 72622365057745946L));
        C24575Bi0 c24575Bi0 = new C24575Bi0();
        c24575Bi0.A00 = fbUserSession;
        c24575Bi0.A02 = migColorScheme;
        c24575Bi0.A01 = abstractC27651CzM;
        c24575Bi0.A04 = zA1W2;
        c24575Bi0.A03 = list2;
        c24575Bi0.A05 = false;
        return new C22828AsM(AbstractC22358AkJ.A0S(c24575Bi0, c41681s6, c2h4A0V, c29xA00), c29xA0Q, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
    }
}
