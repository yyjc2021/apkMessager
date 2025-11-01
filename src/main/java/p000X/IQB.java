package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLTextWithEntities;

/* loaded from: classes8.dex */
public final class IQB extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("QuicksilverFDSError");
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public GraphQLTextWithEntities A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0T;
        String strA0T2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA07 = AbstractC22356AkH.A07();
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 1, jA07);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        EnumC41571rt enumC41571rt = EnumC41571rt.A29;
        C41611rx c41611rx = C41601rw.A02;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA002, num3, c41611rx.A03(contextA00, enumC41571rt));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s62);
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 8.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        I1T i1tA01 = AbstractC41831JpM.A01(c2h4A0V2.A00);
        i1tA01.A0s(AbstractC49292Ff.A00(AbstractC480329m.A00(c2h4A0V2)) ? SY2.A2V : SY2.A2S);
        i1tA01.A0r();
        i1tA01.A0q();
        i1tA01.A0v(EnumC41571rt.A1U);
        CallerContext callerContext = A08;
        AbstractC42040JuP.A0C(callerContext, i1tA01, c2h4A0V2);
        AbstractC37926I0w abstractC37926I0wA0q = i1nA00.A0q(C2H5.A0Z(c41681s62, c2h4A0V2, c29xA0P));
        abstractC37926I0wA0q.A06 = AbstractC165607oQ.A0b(new C29976E3r(this, 32));
        abstractC37926I0wA0q.A08 = AbstractC480029j.A08(c2h4A0V, 2132023188);
        C37911I0e c37911I0eA03 = AbstractC41931Jrw.A03(c41681s62);
        c37911I0eA03.A02 = EnumC39736Iu5.A02;
        abstractC37926I0wA0q.A0s(c37911I0eA03);
        abstractC37926I0wA0q.A09 = "android.widget.Button";
        CallerContext callerContext2 = CallerContext.A08;
        C1GB c1gbA0T = abstractC37926I0wA0q.A0T(callerContext2);
        long jA0O = AbstractC36437HSs.A0O();
        C29X c29xA003 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0O);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gbA0T, c41681s62);
        C29X c29xA004 = C61682qx.A00(AbstractC165647oU.A0Q(AbstractC22362AkN.A0U(null, AbstractC22353AkE.A0m(zA1b ? 1 : 0, AbstractC22356AkH.A05()), zA1b ? 1 : 0, jA0O), num, num2, 1.0f, 1), num3, 1, jA07);
        C41681s6 c41681s63 = c2h4A0O.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        I14 i14A08 = AbstractC42040JuP.A08(c2h4A0V3.A00, zA1b ? 1 : 0);
        i14A08.A06 = AbstractC480029j.A08(c2h4A0V3, 2132023193);
        i14A08.A04 = EnumC40022Iym.A0I;
        i14A08.A0o(true);
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V3);
        AbstractC165627oS.A1H(C2H5.A0a(c41681s63, c2h4A0V3, c29xA004), c41681s62, c2h4A0O, c2h4A0V, c29xA003);
        I1H i1h = HTO.A00;
        EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A0v;
        c2h4A0V.A00(new C38571IQn((HTO) I1I.A05(i1h, AbstractC22352AkD.A0f(AbstractC41930Jrv.A03(enumC40031Iyv, c41681s62))), EnumC39868IwD.A03, num3, zA1b ? 1 : 0));
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A07;
        C1GB c38565IQg = null;
        k7e = null;
        K7E k7e = null;
        c38565IQg = null;
        if (str != null && str.length() != 0) {
            JWT jwt = new JWT(str, null, num3);
            JW1 jw1 = (str2 == null || str2.length() == 0) ? null : new JW1(str2, null);
            if (str3 != null && str3.length() != 0) {
                EnumC39734Iu3 enumC39734Iu3 = EnumC39734Iu3.A03;
                EnumC40083Izx enumC40083Izx = EnumC40083Izx.A0C;
                C24750yX.A0D(callerContext);
                k7e = new K7E(null, callerContext, enumC40083Izx, enumC39734Iu3, str3, "FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME");
            }
            c38565IQg = new C38565IQg(callerContext2, enumC41571rt, null, EnumC39869IwE.A03, k7e, null, jw1, jwt, null, null, num3, num3, num3, num3, null, null, true);
        }
        c2h4A0V.A00(c38565IQg);
        I14 i14A082 = AbstractC42040JuP.A08(c41681s62, zA1b ? 1 : 0);
        GraphQLTextWithEntities graphQLTextWithEntities = this.A03;
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
        if (graphQLTextWithEntities != null && (strA0T = graphQLTextWithEntities.A0T(3556653)) != null && strA0T.length() != 0) {
            c0dkA0H.A03(strA0T);
            C4GG c4ggA0e = C18N.A0e(graphQLTextWithEntities.A0X());
            while (c4ggA0e.hasNext()) {
                C56524SCg c56524SCg = (C56524SCg) c4ggA0e.next();
                int iA0F = c56524SCg.A0F(-1019779949);
                String strA05 = C24750yX.A05(strA0T, iA0F, c56524SCg.A0F(-1106363674) + iA0F);
                GraphQLEntity graphQLEntityA0W = c56524SCg.A0W();
                if (graphQLEntityA0W != null && (strA0T2 = graphQLEntityA0W.A0T(116079)) != null) {
                    C99o c99o = new C99o(strA0T2);
                    c99o.A03 = zA1b;
                    c99o.A00 = c41611rx.A03(AbstractC480329m.A00(c2h4A0V), EnumC41571rt.A0B);
                    c0dkA0H.A06(c99o, strA05, strA05, 33);
                }
            }
        }
        i14A082.A06 = c0dkA0H.A00();
        AbstractC42040JuP.A0K(EnumC41571rt.A20, i14A082, AbstractC42040JuP.A09(i14A082, EnumC40022Iym.A04));
        i14A082.A0t(AnonymousClass277.ALL, 16.0f);
        i14A082.A0s(AnonymousClass277.HORIZONTAL, AbstractC41930Jrv.A02(enumC40031Iyv, c41681s62));
        AbstractC42040JuP.A0C(callerContext2, i14A082, c2h4A0V);
        String str4 = this.A04;
        C26T c26tA05 = null;
        if (this.A01 != null && str4 != null && str4.length() != 0) {
            C29X c29xA005 = C61682qx.A00(AbstractC165647oU.A0Q(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC165627oS.A0G()), zA1b ? 1 : 0, AbstractC22358AkJ.A08()), num, num2, 1.0f, 1), num3, 1, jA07);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V4.A00(new C38567IQi(null, null, EnumC39762IuV.A02, EnumC39829Iva.A03, num3, str4, new C29976E3r(this, 31), true));
            c26tA05 = C2H5.A05(c41681s62, c2h4A0V4, c29xA005);
        }
        return AbstractC165607oQ.A0Y(c26tA05, c41681s6, c2h4A0V, c29xA0f);
    }
}
