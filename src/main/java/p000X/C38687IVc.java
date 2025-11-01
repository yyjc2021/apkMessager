package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.cms.ZeroCmsUtil;

/* renamed from: X.IVc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38687IVc extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44361KvP A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44146Krq A03;
    public static final CallerContext A04 = CallerContext.A0B("AutoFlexReconsiderDialogComponentSpec");
    public static final C0M4 A06 = AbstractC36436HSr.A0b();
    public static final C0M4 A05 = AbstractC36436HSr.A0X();

    public C38687IVc() {
        super("AutoFlexReconsiderDialogComponent");
    }

    public static C1GB A05(C41681s6 c41681s6, String str) {
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A02;
        if (C18N.A1X(C1CO.A08(), 36310632785904642L)) {
            enumC39945IxS = EnumC39945IxS.A06;
        }
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(str);
        ((I1C) i0oA04).A03 = enumC39945IxS;
        AbstractC42040JuP.A0G(i0oA04, c41681s6, C38687IVc.class, "AutoFlexReconsiderDialogComponent", -1047175806);
        i0oA04.A0e(AnonymousClass277.VERTICAL, 5.0f);
        return i0oA04.A0T(A04);
    }

    public static C1GB A06(C41681s6 c41681s6, String str) {
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A06;
        if (C18N.A1X(C1CO.A08(), 36310632785904642L)) {
            enumC39945IxS = EnumC39945IxS.A02;
        }
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(str);
        ((I1C) i0oA04).A03 = enumC39945IxS;
        AbstractC42040JuP.A0G(i0oA04, c41681s6, C38687IVc.class, "AutoFlexReconsiderDialogComponent", -1243387526);
        i0oA04.A0e(AnonymousClass277.VERTICAL, 5.0f);
        return i0oA04.A0T(A04);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i;
        int i2;
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        String str;
        switch (c89744Gn.A01) {
            case -1243387526:
                C38687IVc c38687IVc = (C38687IVc) c89744Gn.A00.A01;
                Object obj2 = c38687IVc.A03;
                i = c38687IVc.A00;
                C0M4 c0m4 = A05;
                i2 = 238954909;
                C18N.A0V(c0m4).markerPoint(238954909, i, "back_button_clicked");
                ((Dialog) obj2).dismiss();
                quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                str = "reconsider_dialog_dismissed";
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -1047175806:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C38687IVc c38687IVc2 = (C38687IVc) c4aq;
                FbUserSession fbUserSession = c38687IVc2.A01;
                InterfaceC44361KvP interfaceC44361KvP = c38687IVc2.A02;
                Object obj3 = c38687IVc2.A03;
                i = c38687IVc2.A00;
                JY0 jy0 = (JY0) AbstractC272018e.A05(115149);
                ((C40943JYy) C272118f.A01(115178)).A02("optout_clicked");
                C0M4 c0m42 = A05;
                i2 = 238954909;
                C18N.A0V(c0m42).markerPoint(238954909, i, "not_now_then_continue_button_clicked");
                if (!C18N.A1X(C1CO.A08(), 36310632788788258L)) {
                    jy0.A01(c41681s6.A0C, fbUserSession, i);
                }
                ((Dialog) obj3).dismiss();
                C18N.A0V(c0m42).markerPoint(238954909, i, "reconsider_dialog_dismissed");
                interfaceC44361KvP.onDismiss();
                quickPerformanceLoggerA0V = C18N.A0V(c0m42);
                str = "optin_screen_dismissed";
                break;
            case 1611659444:
                C18N.A0V(A05).markerPoint(238954909, ((C38687IVc) c89744Gn.A00.A01).A00, "reconsider_dialog_interactable");
                return null;
            default:
                return null;
        }
        quickPerformanceLoggerA0V.markerPoint(i2, i, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        int i;
        FbUserSession fbUserSession = this.A01;
        C36881iW c36881iW = (C36881iW) AbstractC272018e.A05(65997);
        C0M4 c0m4 = A06;
        ZeroCmsUtil zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m4);
        Context context = c41681s6.A0C;
        c36881iW.A0G(C1O2.NORMAL, AbstractC36440HSv.A0f(context, fbUserSession, zeroCmsUtilA12, "dialtone_switcher_default_carrier", 2132021643));
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String strA0f = AbstractC36440HSv.A0f(context, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optin_reconsider_title_v3", 2132018924);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        if (strA0f == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = strA0f;
        i14A08.A04 = EnumC40022Iym.A0G;
        i14A08.A0o(true);
        i14A08.A89(C28u.FLEX_START);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        i14A08.A0t(anonymousClass277, 24.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        i14A08.A0t(anonymousClass2772, 16.0f);
        CallerContext callerContext = A04;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA01);
        String strA0f2 = AbstractC36440HSv.A0f(context, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optin_reconsider_description_v3", 2132018921);
        I14 i14A082 = AbstractC42040JuP.A08(c41681s6, 0);
        if (strA0f2 == null) {
            ((AbstractC42040JuP) i14A082).A00 = true;
        }
        i14A082.A06 = strA0f2;
        i14A082.A04 = EnumC40022Iym.A0O;
        i14A082.A89(C28u.CENTER);
        i14A082.A0t(anonymousClass277, 24.0f);
        i14A082.A0t(AnonymousClass277.VERTICAL, 10.0f);
        i14A082.A0t(anonymousClass2772, 16.0f);
        i14A082.A0s(anonymousClass2772, 4.0f);
        AbstractC42040JuP.A0K(EnumC41571rt.A1D, i14A082, C41921Jrm.A00());
        AbstractC42040JuP.A0B(callerContext, i14A082, c26uA01);
        String strA0f3 = AbstractC36440HSv.A0f(context, fbUserSession, AbstractC36435HSq.A12(c0m4), "autoflex_optout_secondary_button", 2132018919);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (mobileConfigUnsafeContext.Ac4(36310632785839105L)) {
            str = "ok";
            i = 2132029486;
        } else {
            str = "upsell_continue_button_text";
            i = 2132021644;
        }
        String strA0f4 = AbstractC36440HSv.A0f(context, fbUserSession, AbstractC36435HSq.A12(c0m4), str, i);
        C1GB c1gbA05 = A05(c41681s6, strA0f4);
        C1GB c1gbA06 = A06(c41681s6, strA0f3);
        if (C18N.A1X(C1CO.A08(), 36310632785904642L)) {
            c1gbA05 = A06(c41681s6, strA0f3);
            c1gbA06 = A05(c41681s6, strA0f4);
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2P(c1gbA05);
        c26uA012.A2P(c1gbA06);
        c26uA012.A1t(AnonymousClass277.ALL, 16.0f);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A2A("AutoFlexOptinDialogComponent");
        c26uA01.A1l(c41681s6.A0E(C38687IVc.class, "AutoFlexReconsiderDialogComponent", 1611659444));
        c26uA01.A15(mobileConfigUnsafeContext.Ac4(36310632785970179L) ? AbstractC36435HSq.A0H(context) : 0);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, Integer.valueOf(this.A00)};
    }
}
