package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTopic;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.BiB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24586BiB extends C1H4 {
    public FbUserSession A00;
    public C23372B5s A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public List A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C29802Dyj c29802Dyj = C29802Dyj.A00;
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, c29802Dyj, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        c93934aXA0X.A2T(this.A02);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A03, zA1b);
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2h(2132024930);
        c2heA05.A1z(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19001b);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA05.A21(anonymousClass277, C01882._name_removed__res_0x7f190002);
        c2heA05.A2Q();
        c2heA05.A2p(this.A02);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        AbstractC22353AkE.A1H(c2heA05, c2h4A0V, 2132024930);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, zA1b ? 1 : 0);
        c2heA0e.A2Q();
        c2heA0e.A2p(this.A02);
        EnumC45451zD enumC45451zD = EnumC45451zD.A08;
        AbstractC165617oR.A1J(c2heA0e, enumC45451zD, anonymousClass277);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC22362AkN.A1N(c2heA0e, enumC45451zD2, enumC45451zD);
        c2heA0e.A2h(2132024932);
        C29V c29v = C29V.A0B;
        c2heA0e.A2n(c29v);
        c2heA0e.A2Z();
        c2heA0e.A2I(true);
        AbstractC22353AkE.A1H(c2heA0e, c2h4A0V, 2132024932);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        C29X c29xA0Q = AbstractC22362AkN.A0Q(null, AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (CommunityTopic communityTopic : this.A04) {
            MigColorScheme migColorScheme = this.A02;
            String str = communityTopic.A00;
            c2h4A0V2.A00(new C25081BqA(null, null, AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0B, zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), migColorScheme, this.A05.contains(communityTopic.A01) ? C0RG.A01 : num, num, str, C22408Al8.A08(communityTopic, this, 29), Integer.MAX_VALUE));
        }
        c2h4A0V.A00(C2H5.A0g(c41681s62, c2h4A0V2, c29xA0Q, null, null, null, enumC49622Gn, enumC25949CKv, zA1b));
        MigColorScheme migColorScheme2 = this.A02;
        List list = this.A05;
        boolean zA1b2 = AbstractC165607oQ.A1b(list);
        DSI dsiA01 = DSI.A01(this, 40);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132024931);
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165637oT.A0R(AbstractC22361AkM.A0L(null, 1), C0RG.A0F, 2, AbstractC165607oQ.A1b(list)), AbstractC22353AkE.A00(), zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        return AbstractC165607oQ.A0Y(new C25098BqR(AbstractC22362AkN.A0V(c29xA0G, AbstractC165607oQ.A0s(num2, 1, jA04), 1, jA04), c29v, dsiA01, EnumC94054aj.A02, migColorScheme2, strA08, null, null, null, zA1b2), c41681s6, c2h4A0V, c29xA01);
    }
}
