package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Html;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExO */
/* loaded from: classes7.dex */
public final class C32002ExO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HRK A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36379HQe A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34175GAv A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    public C32002ExO() {
        super("CallInfoLobbyLayout");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x002b, code lost:
    
        if (r1 != null) goto L36;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C2H9 c2h9A2N;
        View view;
        S2B s2b;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -514301919:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C32002ExO c32002ExO = (C32002ExO) c4aq;
                FbUserSession fbUserSession = c32002ExO.A00;
                HRK hrk = c32002ExO.A03;
                MigColorScheme migColorScheme = c32002ExO.A0A;
                int iA04 = AbstractC93754aD.A04(c41681s6, fbUserSession, 0);
                C24750yX.A0G(hrk, 3);
                C24750yX.A0G(migColorScheme, 4);
                C53532a3 c53532a3 = (C53532a3) C272118f.A01(65555);
                C8JM c8jm = (C8JM) C1C7.A02(null, fbUserSession, 68187);
                C42372K5a c42372K5a = new C42372K5a(c8jm, 3);
                String strAwg = hrk.Awg();
                String strAwi = hrk.Awi();
                String string = strAwi;
                string = strAwi;
                if (strAwg != null && strAwi != null) {
                    string = (c53532a3.A01() ? ECK.A1E(strAwi, strAwg, ' ') : ECK.A1E(strAwg, strAwi, ' ')).toString();
                }
                boolean zBYl = hrk.BYl();
                CharSequence charSequence = string;
                if (string != null) {
                    if (zBYl) {
                        CharSequence charSequenceFromHtml = Html.fromHtml(string);
                        C24750yX.A0F(charSequenceFromHtml);
                        charSequence = charSequenceFromHtml;
                    }
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    AbstractC22358AkJ.A1T(c2heA05, charSequence);
                    c2heA05.A2g(iA04);
                    c2heA05.A2Q();
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                    EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                    ECF.A1R(c2heA05, enumC45451zD, anonymousClass277);
                    c2heA05.A1L(EnumC45451zD.A06.sizeRes);
                    c2heA05.A1M(enumC45451zD.sizeRes);
                    c2heA05.A2p(migColorScheme);
                    c2h9A2N = c2heA05.A2N();
                } else {
                    c2h9A2N = null;
                }
                DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(C41681s6.A00(c41681s6), 0);
                Ex3 ex3 = new Ex3();
                C31844EuJ c31844EuJ = new C31844EuJ(ex3, c41681s6, 0, 0);
                String[] strArr = {"closeButtonClickListener", "colorScheme", "dataViewModel", "fbUserSession", "titleComponent"};
                c31844EuJ.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                c31844EuJ.A02 = bitSetA1D;
                c31844EuJ.A01 = ex3;
                c31844EuJ.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ex3.A01 = fbUserSession;
                bitSetA1D.set(3);
                ex3.A02 = hrk;
                bitSetA1D.set(iA04);
                ex3.A04 = c2h9A2N;
                bitSetA1D.set(4);
                ex3.A03 = migColorScheme;
                bitSetA1D.set(1);
                ex3.A00 = ViewOnClickListenerC34510Gai.A00(dialogC39082Ift, 123);
                bitSetA1D.set(0);
                c31844EuJ.A2A("lobby_details_bottom_sheet");
                AbstractC88894Cm.A05(bitSetA1D, strArr, 5);
                c31844EuJ.A0D();
                Ex3 ex32 = c31844EuJ.A01;
                C24750yX.A0C(ex32);
                LithoView lithoView = new LithoView(c41681s6);
                ECG.A1A(lithoView, -1, -2);
                lithoView.A10(ex32);
                dialogC39082Ift.setContentView(lithoView);
                dialogC39082Ift.A0C(true);
                dialogC39082Ift.A0B(true);
                dialogC39082Ift.A06 = c42372K5a;
                dialogC39082Ift.A0F(true, false);
                C8JM.A06(c8jm, "rooms_lobby_call_details_bottom_sheet_shown");
                return null;
            case -332941073:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C32002ExO) c4aq2).A06;
                C18P.A1I(view, s2b);
                break;
            case 1778863160:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C32002ExO) c4aq3).A08;
                C24750yX.A0G(view, 1);
                break;
            default:
                return null;
        }
        s2b.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C49312Fh c49312FhA05;
        C31855EuU c31855EuUA05;
        C31923Evp c31923Evp;
        C2HE c2heA0f;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        HRK hrk = this.A03;
        InterfaceC36379HQe interfaceC36379HQe = this.A04;
        C34175GAv c34175GAv = this.A05;
        S2B s2b = this.A08;
        S2B s2b2 = this.A09;
        MigColorScheme migColorScheme = this.A0A;
        C1GB c1gb = this.A02;
        C1GB c1gbA2N2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, hrk, interfaceC36379HQe);
        AbstractC22360AkL.A1Q(s2b2, migColorScheme);
        Context context = c41681s6.A0C;
        C30389EKx c30389EKx = (C30389EKx) AbstractC165607oQ.A13(context, 82152);
        C53532a3 c53532a3 = (C53532a3) C272118f.A01(65555);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(hrk.BbG() ? 2130706432 : 1442840576);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A01.A0T();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1J(anonymousClass273A01, enumC45451zD, anonymousClass277);
        anonymousClass273A01.A0Z(0.0f);
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
        Resources resourcesA0F = C18N.A0F(context);
        Drawable drawableA02 = AbstractC36561HYo.A02(resourcesA0F, (C45801zo) C273418w.A0D(c30389EKx.A00), new C36562HYp(AbstractC165617oR.A0D(c30389EKx.A02).A00(), 0));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableA02});
        C36498HVr c36498HVr = new C36498HVr();
        c36498HVr.A00(new LayerDrawable(new Drawable[]{drawableA02}), AbstractC36561HYo.A00, resourcesA0F.getColor(C01872._name_removed__res_0x7f180381, null), 0);
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{drawableA02, c36498HVr});
        int color = resourcesA0F.getColor(C01872._name_removed__res_0x7f180003, null);
        C36498HVr c36498HVr2 = new C36498HVr();
        c36498HVr2.A00(layerDrawable2, AbstractC33625Fsk.A01, color, 0);
        c36498HVr2.A00(layerDrawable, AbstractC33625Fsk.A00, color, 0);
        c49312FhA052.A2S(c36498HVr2);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        c49312FhA052.A0w(AbstractC165607oQ.A02(enumC45451zD2));
        c49312FhA052.A17(2132024803);
        c49312FhA052.A2A("lobby_leave_button");
        AbstractC22354AkF.A1H(c49312FhA052, c41681s6, C32002ExO.class, "CallInfoLobbyLayout", -332941073);
        anonymousClass273A01.A2O(c49312FhA052);
        if (s2b != null) {
            c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(c30389EKx.A03(resourcesA0F, C01872._name_removed__res_0x7f180057));
            c49312FhA05.A0t(AbstractC165607oQ.A02(enumC45451zD2));
            c49312FhA05.A2E(true);
            c49312FhA05.A17(2132024817);
            AbstractC165607oQ.A1M(c49312FhA05);
            c49312FhA05.A2A("lobby_report_button");
            AbstractC22354AkF.A1H(c49312FhA05, c41681s6, C32002ExO.class, "CallInfoLobbyLayout", 1778863160);
        } else {
            c49312FhA05 = null;
        }
        anonymousClass273A01.A2O(c49312FhA05);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A2V();
        c26uA0Q.A0Y(1.0f);
        c26uA0Q.A0Z(1.0f);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Z(1.0f);
        C26u c26uA0Q2 = AbstractC22353AkE.A0Q(c41681s6, 0);
        if (hrk.BbG()) {
            c31855EuUA05 = C32010ExW.A05(c41681s6);
            c31855EuUA05.A0R();
            c31855EuUA05.A1v(anonymousClass277, 0.0f);
            c31855EuUA05.A0p(400.0f);
            c31855EuUA05.A0a(400.0f);
            c31855EuUA05.A01.A00 = migColorScheme.BOc();
            c31855EuUA05.A02.set(0);
        } else {
            c31855EuUA05 = null;
        }
        c26uA0Q2.A2O(c31855EuUA05);
        C9PN c9pn = new C9PN();
        EuW euW = new EuW(c9pn, c41681s6, 0, 0);
        euW.A03 = new String[]{"aspectRatioFactor", "radiusSize"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        euW.A02 = bitSetA1D;
        euW.A01 = c9pn;
        euW.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pn.A00 = 0.5625f;
        bitSetA1D.set(0);
        c9pn.A01 = ((AbstractC88894Cm) euW).A02.A01(18.0f);
        euW.A02.set(1);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A06;
        AbstractC165617oR.A1J(euW, enumC45451zD3, anonymousClass2772);
        AbstractC165617oR.A1J(euW, enumC45451zD2, anonymousClass277);
        euW.A0Y(1.0f);
        euW.A0Z(1.0f);
        c26uA0Q2.A2O(euW);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0Z(0.0f);
        AbstractC165617oR.A1J(anonymousClass273A012, enumC45451zD, anonymousClass277);
        if (hrk.BVV()) {
            c31923Evp = null;
        } else {
            boolean zBYq = interfaceC36379HQe.BYq();
            EnumC174368Cd enumC174368CdAdb = interfaceC36379HQe.Adb();
            BTN btn = new BTN(16, (Object) null, false);
            c31923Evp = new C31923Evp();
            c31923Evp.A00 = fbUserSession;
            c31923Evp.A04 = zBYq;
            c31923Evp.A01 = enumC174368CdAdb;
            c31923Evp.A03 = c34175GAv;
            c31923Evp.A02 = btn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        anonymousClass273A012.A2P(c31923Evp);
        AbstractC165607oQ.A1K(c26uA0Q2, anonymousClass273A012);
        c26uA012.A2O(c26uA0Q2);
        c26uA0Q.A2P(c26uA012.A00);
        String strAwg = hrk.Awg();
        String strAwi = hrk.Awi();
        String string = strAwi;
        string = strAwi;
        if (strAwg != null && strAwi != null) {
            string = (c53532a3.A01() ? ECK.A1E(strAwi, strAwg, ' ') : ECK.A1E(strAwg, strAwi, ' ')).toString();
        }
        boolean zBYl = hrk.BYl();
        CharSequence charSequence = string;
        if (string != null) {
            if (zBYl) {
                CharSequence charSequenceFromHtml = Html.fromHtml(string);
                C24750yX.A0F(charSequenceFromHtml);
                charSequence = charSequenceFromHtml;
            }
            c2heA0f = AbstractC22353AkE.A0f(c41681s6, charSequence, 0);
            c2heA0f.A2a();
            c2heA0f.A2U();
            c2heA0f.A2g(1);
            c2heA0f.A2Q();
            AbstractC165617oR.A1J(c2heA0f, enumC45451zD3, anonymousClass277);
            AbstractC165617oR.A1J(c2heA0f, EnumC45451zD.A03, anonymousClass2772);
            AbstractC165617oR.A1G(c2heA0f, enumC45451zD2);
            c2heA0f.A2p(migColorScheme);
            c2heA0f.A0Z(0.0f);
        } else {
            c2heA0f = null;
        }
        c26uA0Q.A2O(c2heA0f);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0Z(0.0f);
        EnumC45451zD enumC45451zD4 = EnumC45451zD.A03;
        AbstractC165617oR.A1J(c26uA013, enumC45451zD4, anonymousClass2772);
        c26uA013.A2P(c1gb);
        c26uA0Q.A2O(c26uA013);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0Z(0.0f);
        if (hrk.BOt() != null && hrk.BW8() && hrk.BW9() && (hrk.AXQ() == null || hrk.AXP() <= 0)) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            Object objAh0 = hrk.Ah0();
            if (objAh0 == null) {
                objAh0 = 2132035553;
            }
            c2heA05.A2w(new Object[]{objAh0}, 2132035554);
            c2heA05.A2g(2);
            c2heA05.A2U();
            c2heA05.A2c();
            c2heA05.A2Q();
            c2heA05.A2p(migColorScheme);
            c2heA05.A0Z(0.0f);
            AbstractC165617oR.A1J(c2heA05, enumC45451zD2, anonymousClass277);
            AbstractC165617oR.A1J(c2heA05, enumC45451zD4, anonymousClass2772);
            AbstractC165617oR.A1G(c2heA05, enumC45451zD);
            c1gbA2N2 = c2heA05.A2N();
        }
        c26uA014.A2P(c1gbA2N2);
        c26uA0Q.A2O(c26uA014);
        C26u c26uA015 = C26D.A01(c41681s6, null, 0);
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6);
        c24068BZpA05.A2Q(fbUserSession);
        c24068BZpA05.A2M(true);
        c24068BZpA05.A2L("");
        AbstractC22354AkF.A1H(c24068BZpA05, c41681s6, C32002ExO.class, "CallInfoLobbyLayout", -514301919);
        c24068BZpA05.A2P(2132024824);
        c24068BZpA05.A2R(migColorScheme);
        c26uA015.A2O(c24068BZpA05);
        c26uA015.A0Z(0.0f);
        AbstractC165617oR.A1J(c26uA015, enumC45451zD2, anonymousClass277);
        AbstractC165617oR.A1J(c26uA015, enumC45451zD4, anonymousClass2772);
        C18O.A13(c26uA015, enumC45451zD4, anonymousClass2772);
        c26uA015.A2A("show_details_button_lobby");
        c26uA0Q.A2P(c26uA015.A00);
        if (hrk.BW8() || hrk.BW9()) {
            C32003ExP c32003ExP = new C32003ExP();
            EuX euX = new EuX(c32003ExP, c41681s6, 0, 0);
            String[] strArr = {"colorScheme", "fbUserSession"};
            euX.A03 = strArr;
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
            euX.A02 = bitSetA1D2;
            euX.A01 = c32003ExP;
            euX.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32003ExP.A00 = fbUserSession;
            bitSetA1D2.set(1);
            c32003ExP.A01 = migColorScheme;
            AbstractC93744aC.A1G(euX, bitSetA1D2, strArr, 0, 2);
            c1gbA2N = euX.A01;
        } else {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2h(2132035552);
            c2heA052.A2V();
            c2heA052.A2W();
            c2heA052.A2Q();
            c2heA052.A2p(migColorScheme);
            c2heA052.A0Z(0.0f);
            AbstractC165617oR.A1J(c2heA052, enumC45451zD, anonymousClass277);
            AbstractC165617oR.A1J(c2heA052, enumC45451zD4, anonymousClass2772);
            AbstractC165617oR.A1G(c2heA052, enumC45451zD);
            c1gbA2N = c2heA052.A2N();
        }
        C24750yX.A0F(c1gbA2N);
        c26uA0Q.A2P(c1gbA2N);
        c26uA01.A2O(c26uA0Q);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A0A, this.A03, this.A00, this.A06, this.A07, this.A08, this.A09, this.A05, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C32002ExO c32002ExO = (C32002ExO) super.makeShallowCopy();
        C1GB c1gb = c32002ExO.A01;
        c32002ExO.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c32002ExO.A02;
        c32002ExO.A02 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c32002ExO;
    }
}
