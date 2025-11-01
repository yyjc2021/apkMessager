package p000X;

import android.content.res.TypedArray;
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

/* renamed from: X.ISy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38632ISy extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public KH2 A03;

    public C38632ISy() {
        super("SurveyIntroComponent");
        this.A00 = C01892.fb_ic_app_facebook_circle_filled_20;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1601594140) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        ((C38632ISy) c4aq).A01.onClick(((C4b5) obj).A00);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        KH2 kh2 = this.A03;
        int i = this.A00;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0H();
        anonymousClass273A012.A2U();
        anonymousClass273A012.A14(EnumC41571rt.A01.attr);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0R();
        c2ggA05.A2S(i);
        c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404fa);
        c2ggA05.A0a(16.0f);
        c2ggA05.A0p(16.0f);
        c2ggA05.A23(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001b);
        c2ggA05.A23(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001b);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c2ggA05.A1s(anonymousClass277, 1.0f);
        anonymousClass273A012.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0408);
        c2imA05.A21(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        c2imA05.A34(AbstractC10760Rg.A0Z("       ", kh2.A00));
        AbstractC36436HSr.A1Q(anonymousClass273A012, c2imA05);
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0i(AnonymousClass277.RIGHT, 2132344837);
        i0oA04.A0t(c41681s6.A0P(2132031374));
        ((I1C) i0oA04).A03 = EnumC39945IxS.A08;
        ((I1C) i0oA04).A02 = EnumC39935IxI.A03;
        AbstractC42040JuP.A0G(i0oA04, c41681s6, C38632ISy.class, "SurveyIntroComponent", -1601594140);
        AbstractC42040JuP.A0D(CallerContext.A08, i0oA04, anonymousClass273A012);
        AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(anonymousClass273A012.A00, anonymousClass273A01);
        quickPerformanceLogger.markerPoint(20774913, "Survey Intro Shown");
        quickPerformanceLogger.markerAnnotate(20774913, "Status", "Default UI Rendered");
        quickPerformanceLogger.markerEnd(20774913, (short) 2);
        return anonymousClass271A0S;
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 14) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01892.fb_ic_app_facebook_circle_filled_20);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A00 = numA0a.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, Integer.valueOf(this.A00), this.A03, this.A01};
    }
}
