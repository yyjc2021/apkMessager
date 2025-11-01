package p000X;

import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01925;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38695IVk extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39300Ile A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44361KvP A04;
    public static final CallerContext A05 = CallerContext.A0B("ZeroOptinInterstitialComponentSpec");
    public static final C0M4 A07 = AbstractC36436HSr.A0b();
    public static final C0M4 A06 = AbstractC36436HSr.A0X();

    public C38695IVk() {
        super("ZeroOptinInterstitialComponent");
    }

    public static C1GB A05(SY2 sy2, C41681s6 c41681s6, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C37917I0k c37917I0kA06 = AbstractC42040JuP.A06(c41681s6);
        C24750yX.A0G(c41681s6, 0);
        I1S i1s = new I1S(c41681s6);
        i1s.A0s(sy2);
        i1s.A0r();
        i1s.A0t(EnumC40079Izt.SIZE_20);
        i1s.A0v(EnumC41571rt.A1A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40120J1j c40120J1j = new C40120J1j();
        c40120J1j.A00 = i1s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37917I0kA06.A00 = c40120J1j;
        C24750yX.A0G(str, 0);
        C37935I1f c37935I1f = c37917I0kA06.A01;
        c37935I1f.A02 = str;
        ((JSV) c37935I1f).A00 = 10;
        return c37917I0kA06.A0T(A05);
    }

    public static void A06(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC44361KvP interfaceC44361KvP, String str, int i) {
        A07(str, i);
        JY0 jy0 = (JY0) AbstractC272018e.A05(115149);
        ((C40943JYy) C272118f.A01(115178)).A02("optin_clicked");
        jy0.A00(c41681s6.A0C, fbUserSession, i);
        interfaceC44361KvP.onDismiss();
    }

    public static void A07(String str, int i) {
        C18N.A0V(A06).markerPoint(238954909, i, str);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -764388441:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C38695IVk c38695IVk = (C38695IVk) c4aq;
                FbUserSession fbUserSession = c38695IVk.A02;
                InterfaceC44361KvP interfaceC44361KvP = c38695IVk.A04;
                i = c38695IVk.A00;
                A06(fbUserSession, c41681s6, interfaceC44361KvP, "optin_button_from_reconsider_clicked", i);
                A07("reconsider_dialog_dismissed", i);
                break;
            case -411249613:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C38695IVk c38695IVk2 = (C38695IVk) c4aq2;
                FbUserSession fbUserSession2 = c38695IVk2.A02;
                InterfaceC44361KvP interfaceC44361KvP2 = c38695IVk2.A04;
                C39300Ile c39300Ile = c38695IVk2.A03;
                int i2 = c38695IVk2.A00;
                C18N.A0V(A06).markerPoint(238954909, i2, "not_now_button_clicked");
                C2IO.A01(new KZ7(fbUserSession2, c41681s62, c39300Ile, interfaceC44361KvP2, i2));
                return null;
            case -80085504:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C38695IVk c38695IVk3 = (C38695IVk) c4aq3;
                FbUserSession fbUserSession3 = c38695IVk3.A02;
                InterfaceC44361KvP interfaceC44361KvP3 = c38695IVk3.A04;
                int i3 = c38695IVk3.A00;
                JY0 jy0 = (JY0) AbstractC272018e.A05(115149);
                ((C40943JYy) C272118f.A01(115178)).A02("optout_clicked");
                A07("not_now_then_continue_button_clicked", i3);
                jy0.A01(c41681s63.A0C, fbUserSession3, i3);
                A07("reconsider_dialog_dismissed", i3);
                interfaceC44361KvP3.onDismiss();
                A07("optin_screen_dismissed", i3);
                return null;
            case 826983461:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                C38695IVk c38695IVk4 = (C38695IVk) c4aq4;
                FbUserSession fbUserSession4 = c38695IVk4.A02;
                InterfaceC44361KvP interfaceC44361KvP4 = c38695IVk4.A04;
                i = c38695IVk4.A00;
                A06(fbUserSession4, c41681s64, interfaceC44361KvP4, "optin_button_clicked", i);
                break;
            default:
                return null;
        }
        C18N.A0V(A06).markerPoint(238954909, i, "optin_screen_dismissed");
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        SY2 sy2;
        SY2 sy22;
        C39300Ile c39300Ile = this.A03;
        int i2 = this.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String str = c39300Ile.A0C;
        if (str.equals("ZeroAutoFlexOptin")) {
            i = C01925.f3750xc858b4e1;
        } else {
            boolean zEquals = str.equals("ZeroOlympusOptin");
            i = C01925.f3751xff5c599b;
            if (!zEquals) {
                i = 0;
                ((C40943JYy) C272118f.A01(115178)).A02("optin_banner_image_failed_to_load");
            }
        }
        C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s6);
        c24070BZrA05.A2O(i);
        c24070BZrA05.A2P(new C38276IEl(2));
        c24070BZrA05.A0V(2.57f);
        c24070BZrA05.A0T();
        c26uA01.A2O(c24070BZrA05);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        String str2 = c39300Ile.A0C;
        String str3 = c39300Ile.A05;
        if (str2.equals("ZeroAutoFlexOptin")) {
            sy2 = SY2.AFG;
            sy22 = SY2.AF2;
        } else if (str2.equals("ZeroOlympusOptin")) {
            sy2 = SY2.AF2;
            sy22 = SY2.AF7;
            str3 = c39300Ile.A06;
        } else {
            sy2 = null;
            sy22 = null;
        }
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        String str4 = c39300Ile.A0B;
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        if (str4 == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = str4;
        i14A08.A04 = EnumC40022Iym.A0F;
        i14A08.A0o(true);
        AbstractC42040JuP.A0N(i14A08, C41921Jrm.A00());
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        i14A08.A0s(anonymousClass277, 16.0f);
        i14A08.A0s(AnonymousClass277.TOP, 24.0f);
        i14A08.A0t(AnonymousClass277.HORIZONTAL, 16.0f);
        AbstractC42040JuP.A0B(CallerContext.A08, i14A08, c26uA013);
        C26T c26tA0X = c26uA013.A00;
        if (sy2 != null && sy22 != null) {
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A2P(c26tA0X);
            c26uA014.A2P(A05(sy2, c41681s6, c39300Ile.A04));
            c26tA0X = AbstractC165607oQ.A0X(c26uA014, A05(sy22, c41681s6, str3));
        }
        c26uA012.A2P(c26tA0X);
        C26u c26uA015 = C26D.A01(c41681s6, null, 0);
        String strReplace = c39300Ile.A0A;
        String str5 = c39300Ile.A03;
        boolean zContains = strReplace.contains(AbstractC10760Rg.A0Z(" ", str5));
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A1s(anonymousClass277, 16.0f);
        if (zContains) {
            strReplace = strReplace.replace(AbstractC10760Rg.A0Z(" ", str5), "");
        }
        I14 i14A082 = AbstractC42040JuP.A08(c41681s6, 0);
        String strA0Z = AbstractC10760Rg.A0Z(strReplace, " ");
        if (strA0Z == null) {
            ((AbstractC42040JuP) i14A082).A00 = true;
        }
        i14A082.A06 = strA0Z;
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A082, EnumC40022Iym.A06);
        c41921JrmA09.A06(EnumC41571rt.A20);
        AbstractC42040JuP.A0N(i14A082, c41921JrmA09);
        CallerContext callerContext = A05;
        AbstractC42040JuP.A0D(callerContext, i14A082, anonymousClass273A01);
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(str5);
        spannableStringA0d.setSpan(new C37175Hjt(1), 0, AbstractC22358AkJ.A06(str5), 33);
        I14 i14A083 = AbstractC42040JuP.A08(c41681s6, 0);
        i14A083.A06 = spannableStringA0d;
        AbstractC42040JuP.A0K(EnumC41571rt.A0B, i14A083, AbstractC42040JuP.A09(i14A083, EnumC40022Iym.A07));
        AbstractC22355AkG.A1D(c26uA015, i14A083.A0T(callerContext), anonymousClass273A01);
        String str6 = c39300Ile.A08;
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(str6);
        ((I1C) i0oA04).A03 = EnumC39945IxS.A02;
        i0oA04.A0e(anonymousClass277, 8.0f);
        AbstractC42040JuP.A0G(i0oA04, c41681s6, C38695IVk.class, "ZeroOptinInterstitialComponent", 826983461);
        AbstractC42040JuP.A0B(callerContext, i0oA04, c26uA015);
        String str7 = c39300Ile.A02;
        I0O i0o = new I0O(c41681s6);
        i0o.A0t(str7);
        ((I1C) i0o).A03 = EnumC39945IxS.A06;
        AbstractC42040JuP.A0G(i0o, c41681s6, C38695IVk.class, "ZeroOptinInterstitialComponent", -411249613);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA015);
        c26uA015.A1t(AnonymousClass277.ALL, 16.0f);
        AbstractC22352AkD.A1G(c26uA015, c26uA012);
        c26uA012.A0K();
        c26uA012.A2S(EnumC49622Gn.SPACE_BETWEEN);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        C26T c26t = c26uA01.A00;
        if (i2 != 2) {
            return c26t;
        }
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26t);
        c22826AsKA05.A2S(true);
        return c22826AsKA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, Integer.valueOf(this.A00), this.A03, Integer.valueOf(this.A01)};
    }
}
