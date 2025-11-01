package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgW */
/* loaded from: classes6.dex */
public final class C24483BgW extends C1H4 {
    public FbUserSession A00;
    public CommunityCreationState A01;
    public C26793Cje A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25210BsN c25210BsN;
        int i;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        String strA0O = c41681s6A0N.A0O();
        C27092Coj c27092Coj = new C27092Coj();
        c27092Coj.A00 = strA0O;
        c27092Coj.A01 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        int iBHB = this.A03.BHB();
        Integer num = C0RG.A00;
        C26T c26tA05 = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        CommunityCreationState communityCreationState = this.A01;
        if (communityCreationState != null) {
            FbUserSession fbUserSession = this.A00;
            CTA ctaA00 = C27092Coj.A00(c27092Coj, 0);
            CTA ctaA002 = C27092Coj.A00(c27092Coj, 1);
            C26T c26tA0F = null;
            C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0C, true, 2));
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V2.A00;
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
            Integer num2 = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(null, num2, ctaA002, 0);
            Integer num3 = C0RG.A01;
            C29X c29xA012 = C61692qy.A01(c29xA01, num3, AbstractC36434HSp.A00(95), 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            String str = communityCreationState.A0C;
            if (str != null) {
                new BTP(DFG.A00(this, 54), EnumC34141dR.A0I, AbstractC480029j.A08(c2h4A0V3, 2132024938));
                MigColorScheme migColorScheme = this.A03;
                String str2 = communityCreationState.A09;
                String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132024939);
                String str3 = communityCreationState.A08;
                String str4 = str3;
                if (str3 == null) {
                    str4 = "";
                }
                c25210BsN = new C25210BsN(null, new C06(str2, str, strA08, str4), migColorScheme);
            } else {
                c25210BsN = null;
            }
            c2h4A0V3.A00(c25210BsN);
            List<ChatTemplate> list = communityCreationState.A0D;
            if (!list.isEmpty()) {
                C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22355AkG.A0d(num3), num, 0);
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
                c2heA0p.A2p(this.A03);
                c2heA0p.A2h(2132024940);
                c2heA0p.A2V();
                c2heA0p.A2b();
                c2heA0p.A2l(C29W.A04);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC165617oR.A1F(c2heA0p, enumC45451zD);
                AbstractC165617oR.A1H(c2heA0p, enumC45451zD);
                AbstractC93744aC.A1H(c2h4A0V4, c2heA0p);
                for (ChatTemplate chatTemplate : list) {
                    MigColorScheme migColorScheme2 = this.A03;
                    C26793Cje c26793Cje = this.A02;
                    C24750yX.A0G(fbUserSession, 1);
                    AbstractC93764aE.A0k(2, migColorScheme2, chatTemplate, c26793Cje);
                    C24340BeD c24340BeD = new C24340BeD();
                    c24340BeD.A00 = fbUserSession;
                    c24340BeD.A03 = migColorScheme2;
                    c24340BeD.A01 = chatTemplate;
                    c24340BeD.A02 = c26793Cje;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V4.A00(c24340BeD);
                }
                c26tA0F = C2H5.A0F(c41681s63, c2h4A0V4, c29xA0a);
            }
            C22826AsK.A07(AbstractC165607oQ.A0Y(c26tA0F, c41681s62, c2h4A0V3, c29xA012), c2h4A0V2, c22826AsKA05);
            C79063lu c79063luA05 = C79053lt.A05(c41681s62);
            c79063luA05.A2R(this.A00);
            c79063luA05.A2S(EnumC34141dR.A0I);
            AbstractC22353AkE.A1P(c79063luA05, c2h4A0V2, 2132024938);
            c79063luA05.A2P();
            c79063luA05.A2V(C29V.A09);
            c79063luA05.A2W(EnumC44601xd.A09);
            c79063luA05.A2Y(this.A03);
            C79053lt c79053ltA2O = c79063luA05.A2O();
            C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0a(C61682qx.A00(null, C0RG.A0N, 1, AbstractC165617oR.A04()), AbstractC165607oQ.A0t(num2, C2GD.ABSOLUTE, 1), num, 0), num3, 20.0f, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA002 = C61672qw.A00(AbstractC22363AkO.A0K(null, EnumC45451zD.A04, 0), num, 94.0f, 0);
            C41681s6 c41681s64 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
            C29X c29xA013 = C61692qy.A01(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(C0RG.A1G, C29961E3c.A00(this, 49), 2), num2, ctaA00, 0), num3, "android.widget.Button", 0);
            C41681s6 c41681s65 = c2h4A0V6.A00;
            AbstractC165627oS.A1H(C2H5.A0E(c41681s65, AbstractC22360AkL.A0O(c79053ltA2O, c41681s65), c29xA013), c41681s64, c2h4A0V6, c2h4A0V5, c29xA002);
            AbstractC22354AkF.A1K(c41681s62, c2h4A0V5, c2h4A0V2, c29xA00);
            AbstractC22356AkH.A1F(c2h4A0V2, null, this.A03, 0);
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            c2heA05.A2p(this.A03);
            C29V c29v = C29V.A0B;
            c2heA05.A2n(c29v);
            c2heA05.A2W();
            c2heA05.A2S();
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            AbstractC165617oR.A1C(c2heA05, enumC45451zD2);
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A03;
            AbstractC93744aC.A1D(c2heA05, enumC45451zD3);
            CommunityCreationState communityCreationState2 = this.A01;
            if (communityCreationState2 == null || communityCreationState2.A07 == null) {
                i = 2132024941;
            } else {
                C272118f.A01(82554);
                String strA0k = C18O.A0k(C1CO.A0B(fbUserSession, 0), 36887129053988562L);
                if (strA0k.length() == 0) {
                    i = 2132024953;
                } else {
                    c2heA05.A2q(strA0k);
                    AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
                    MigColorScheme migColorScheme3 = this.A03;
                    c2h4A0V2.A00(new C25098BqR(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD3)), 0, C18O.A05(enumC45451zD2)), c29v, DSI.A01(this, 38), EnumC94054aj.A02, migColorScheme3, AbstractC480029j.A08(c2h4A0V2, 2132024934), null, null, null, true));
                    c26tA05 = C2H5.A05(c41681s6, c2h4A0V2, c29xA0d2);
                }
            }
            c2heA05.A2h(i);
            AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
            MigColorScheme migColorScheme32 = this.A03;
            c2h4A0V2.A00(new C25098BqR(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, C18O.A05(enumC45451zD3)), 0, C18O.A05(enumC45451zD2)), c29v, DSI.A01(this, 38), EnumC94054aj.A02, migColorScheme32, AbstractC480029j.A08(c2h4A0V2, 2132024934), null, null, null, true));
            c26tA05 = C2H5.A05(c41681s6, c2h4A0V2, c29xA0d2);
        }
        return AbstractC165607oQ.A0Y(c26tA05, c41681s6A0N, c2h4A0V, c29xA0d);
    }
}
