package p000X;

import android.app.Dialog;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;

/* renamed from: X.ISf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38613ISf extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Dialog A00;

    public C38613ISf() {
        super("SurveyOutroComponent");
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
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1482731150) {
            ((Dialog) AbstractC22354AkF.A0v(c89744Gn)).dismiss();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Dialog dialog = this.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1J(AbstractC22358AkJ.A0J(c41681s6).widthPixels);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        c26uA0h.A2V();
        c26uA0h.A2U();
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2R(C01914.surveytools_rapid_feedback_outro_thumb_up);
        c49312FhA05.A0p(146.0f);
        c49312FhA05.A0a(140.0f);
        c26uA0h.A2P(c49312FhA05.A2N());
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2r(2132031370);
        c2imA05.A2t(C01882._name_removed__res_0x7f19005f);
        c2imA05.A2W();
        c2imA05.A0s(34.0f);
        c2imA05.A2p(EnumC41571rt.A1X.attr);
        c26uA0h.A2P(c2imA05.A2N());
        C2IM c2imA052 = C2IK.A05(c41681s6, 0);
        c2imA052.A2r(2132031358);
        c2imA052.A2t(C01882._name_removed__res_0x7f190030);
        c2imA052.A2W();
        c2imA052.A0s(6.0f);
        c2imA052.A2p(EnumC41571rt.A20.attr);
        AbstractC22355AkG.A1C(c26uA0h, c26uA01, c2imA052.A2N());
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        c94094anA05.A00.A0G = c94094anA05.A02.A0C(2132031369);
        c94094anA05.A2Q(C01882._name_removed__res_0x7f190017);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c94094anA05.A1s(anonymousClass277, 19.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
        c94094anA05.A1s(anonymousClass2772, 48.0f);
        c94094anA05.A2P(EnumC41571rt.A01.attr);
        c94094anA05.A0R();
        c94094anA05.A1v(anonymousClass277, 0.0f);
        c94094anA05.A1v(anonymousClass2772, 0.0f);
        c94094anA05.A1a(c41681s6.A0G(C38613ISf.class, "SurveyOutroComponent", new Object[]{dialog}, 1482731150));
        c94094anA05.A0D();
        return AbstractC165607oQ.A0X(c26uA01, c94094anA05.A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null};
    }
}
