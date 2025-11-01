package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fos.headers.transparency.HeaderTransparencyInterstitialActivity;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes8.dex */
public final class IU1 extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("HeaderTransparencyInterstitialComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40713JPg A01;

    public IU1() {
        super("HeaderTransparencyInterstitialComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        HeaderTransparencyInterstitialActivity headerTransparencyInterstitialActivity;
        C48648NEk c48648NEk;
        boolean zA1X;
        int iA08;
        EnumC40074Izo enumC40074Izo;
        switch (c89744Gn.A01) {
            case -1443582610:
                headerTransparencyInterstitialActivity = ((IU1) c89744Gn.A00.A01).A01.A00;
                C18N.A1I(C18P.A0V(headerTransparencyInterstitialActivity.A01), JK7.A0A, false);
                headerTransparencyInterstitialActivity.finish();
                C0M4 c0m4 = headerTransparencyInterstitialActivity.A05;
                if (AbstractC36440HSv.A1X(c0m4)) {
                    C41758Jn3 c41758Jn3 = (C41758Jn3) headerTransparencyInterstitialActivity.A03.get();
                    FbUserSession fbUserSession = headerTransparencyInterstitialActivity.A00;
                    AnonymousClass066.A00(fbUserSession);
                    c41758Jn3.A03(EnumC40074Izo.A02, fbUserSession, C0RG.A01, C02P.A0Q == headerTransparencyInterstitialActivity.A04.get() ? "msgr_opt_in_page" : "fb4a_opt_in_page");
                }
                c48648NEk = (C48648NEk) headerTransparencyInterstitialActivity.A02.get();
                zA1X = AbstractC36440HSv.A1X(c0m4);
                iA08 = AbstractC36440HSv.A08(c0m4);
                enumC40074Izo = EnumC40074Izo.A09;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -891136947:
                HeaderTransparencyInterstitialActivity headerTransparencyInterstitialActivity2 = ((IU1) c89744Gn.A00.A01).A01.A00;
                C18N.A1I(C18P.A0V(headerTransparencyInterstitialActivity2.A01), JK7.A0A, true);
                headerTransparencyInterstitialActivity2.finish();
                C0M4 c0m42 = headerTransparencyInterstitialActivity2.A05;
                C50e c50eA13 = AbstractC36435HSq.A13(c0m42);
                FbUserSession fbUserSession2 = headerTransparencyInterstitialActivity2.A00;
                AnonymousClass066.A00(fbUserSession2);
                c50eA13.A0C(fbUserSession2, "transparency_opt_out_confirmed");
                if (AbstractC36440HSv.A1X(c0m42)) {
                    C41758Jn3 c41758Jn32 = (C41758Jn3) headerTransparencyInterstitialActivity2.A03.get();
                    FbUserSession fbUserSession3 = headerTransparencyInterstitialActivity2.A00;
                    AnonymousClass066.A00(fbUserSession3);
                    c41758Jn32.A03(EnumC40074Izo.A02, fbUserSession3, C0RG.A0C, C02P.A0Q == headerTransparencyInterstitialActivity2.A04.get() ? "msgr_opt_in_page" : "fb4a_opt_in_page");
                }
                ((C48648NEk) headerTransparencyInterstitialActivity2.A02.get()).A01(EnumC40074Izo.A0A, "", null, AbstractC36440HSv.A08(c0m42), AbstractC36438HSt.A0L(((C41758Jn3) headerTransparencyInterstitialActivity2.A03.get()).A04), true, AbstractC36440HSv.A1X(c0m42));
                return null;
            case 618860028:
                headerTransparencyInterstitialActivity = ((IU1) c89744Gn.A00.A01).A01.A00;
                headerTransparencyInterstitialActivity.finish();
                c48648NEk = (C48648NEk) headerTransparencyInterstitialActivity.A02.get();
                C0M4 c0m43 = headerTransparencyInterstitialActivity.A05;
                zA1X = AbstractC36440HSv.A1X(c0m43);
                iA08 = AbstractC36440HSv.A08(c0m43);
                enumC40074Izo = EnumC40074Izo.A05;
                break;
            default:
                return null;
        }
        c48648NEk.A01(enumC40074Izo, "", null, iA08, AbstractC36438HSt.A0L(((C41758Jn3) headerTransparencyInterstitialActivity.A03.get()).A04), true, zA1X);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C40920JXz c40920JXz = (C40920JXz) AbstractC272018e.A05(115239);
        C58517TKn c58517TKn = (C58517TKn) C272118f.A01(163954);
        C41758Jn3 c41758Jn3 = (C41758Jn3) C272118f.A01(115238);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2Q(c28u);
        c26uA01.A2R(c28u);
        c26uA01.A1o(c28u);
        c26uA01.A14(R.attr._name_removed__res_0x7f040534);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0H();
        AbstractC22354AkF.A1H(c2ggA05, c41681s6, IU1.class, "HeaderTransparencyInterstitialComponent", 618860028);
        c2ggA05.A2Q(R.attr._name_removed__res_0x7f040523);
        c2ggA05.A2S(C01892.fb_ic_cross_filled_16);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c2ggA05.A1t(anonymousClass277, 12.0f);
        c2ggA05.A1t(AnonymousClass277.RIGHT, 12.0f);
        c2ggA05.A0R();
        c26uA01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        I1A i1a = new I1A(c41681s6);
        i1a.A00 = EnumC39791Iuy.A03;
        i1a.A0J.A2Q(c28u);
        i1a.A89(c28u);
        i1a.A0e(anonymousClass277, 96.0f);
        i1a.A09 = C58517TKn.A00(c58517TKn, "title");
        i1a.A08 = C58517TKn.A00(c58517TKn, "sub_title");
        EnumC39737Iu6 enumC39737Iu6 = EnumC39737Iu6.A02;
        String strA00 = C58517TKn.A00(c58517TKn, "description");
        i1a.A04 = enumC39737Iu6;
        i1a.A0A = strA00;
        CallerContext callerContext = A02;
        AbstractC42040JuP.A0B(callerContext, i1a, c26uA012);
        c22826AsKA05.A2Q(c26uA012);
        c22826AsKA05.A0K();
        c22826AsKA05.A2S(true);
        c26uA01.A2O(c22826AsKA05);
        c26uA01.A2O(AbstractC36436HSr.A0h(c41681s6, null, 0));
        boolean zA01 = c40920JXz.A01(AbstractC36438HSt.A0L(c41758Jn3.A04), AbstractC36435HSq.A13(c58517TKn.A00).A0A(), AbstractC36440HSv.A1X(c41758Jn3.A04));
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        i0r.A0t(C58517TKn.A00(c58517TKn, zA01 ? ECE.A00(448) : "cancel_button_text_consent_required"));
        AbstractC42040JuP.A0G(i0r, c41681s6, IU1.class, "HeaderTransparencyInterstitialComponent", -891136947);
        ((I1C) i0r).A03 = EnumC39945IxS.A06;
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6);
        i0r2.A0t(C58517TKn.A00(c58517TKn, zA01 ? AbstractC44809L6o.A00(47) : "confirm_button_text_consent_required"));
        AbstractC42040JuP.A0G(i0r2, c41681s6, IU1.class, "HeaderTransparencyInterstitialComponent", -1443582610);
        ((I1C) i0r2).A03 = EnumC39945IxS.A02;
        i12.A0r(i0r2);
        AbstractC42040JuP.A0B(callerContext, i12, c26uA01);
        c26uA01.A0x(12.0f);
        c26uA01.A10(20.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
