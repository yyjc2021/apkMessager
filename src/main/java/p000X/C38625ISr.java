package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.ISr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38625ISr extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public KH2 A03;

    public C38625ISr() {
        super("SearchSurveyIntroWithDismissButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        int i = c89744Gn.A01;
        if (i == -1601594140) {
            C4AQ c4aq = c89744Gn.A00.A01;
            view = ((C4b5) obj).A00;
            onClickListener = ((C38625ISr) c4aq).A01;
        } else {
            if (i != -1254653778) {
                if (i == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                }
                return null;
            }
            C4AQ c4aq2 = c89744Gn.A00.A01;
            view = ((C4b5) obj).A00;
            onClickListener = ((C38625ISr) c4aq2).A00;
        }
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        KH2 kh2 = this.A03;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2U();
        anonymousClass273A012.A14(EnumC41571rt.A01.attr);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0R();
        c2ggA05.A2S(C01892.fb_ic_app_facebook_circle_filled_20);
        c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404fa);
        c2ggA05.A0a(16.0f);
        c2ggA05.A0p(16.0f);
        c2ggA05.A23(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001b);
        c2ggA05.A23(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19000e);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c2ggA05.A1s(anonymousClass277, 1.0f);
        anonymousClass273A012.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0408);
        c2imA05.A0Z(1.0f);
        c2imA05.A21(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        c2imA05.A34(AbstractC10760Rg.A0Z("       ", kh2.A00));
        AbstractC36436HSr.A1Q(anonymousClass273A012, c2imA05);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A1z(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(c41681s6.A0P(2132031366));
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A08;
        ((I1C) i0oA04).A03 = enumC39945IxS;
        EnumC39935IxI enumC39935IxI = EnumC39935IxI.A03;
        ((I1C) i0oA04).A02 = enumC39935IxI;
        AbstractC42040JuP.A0G(i0oA04, c41681s6, C38625ISr.class, "SearchSurveyIntroWithDismissButtonComponent", -1601594140);
        i0oA04.A0i(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19001b);
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0B(callerContext, i0oA04, c26uA01);
        I0O i0o = new I0O(c41681s6);
        i0o.A0t(c41681s6.A0P(2132031365));
        ((I1C) i0o).A03 = enumC39945IxS;
        ((I1C) i0o).A02 = enumC39935IxI;
        AbstractC42040JuP.A0G(i0o, c41681s6, C38625ISr.class, "SearchSurveyIntroWithDismissButtonComponent", -1254653778);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA01);
        AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(AbstractC22352AkD.A0S(c26uA01.A00, anonymousClass273A012), anonymousClass273A01);
        quickPerformanceLogger.markerPoint(20774913, "Survey Intro Shown");
        quickPerformanceLogger.markerAnnotate(20774913, "Status", "Default UI Rendered");
        quickPerformanceLogger.markerEnd(20774913, (short) 2);
        return anonymousClass271A0S;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, this.A01};
    }
}
