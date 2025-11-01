package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;
import java.util.List;

/* loaded from: classes8.dex */
public final class IST extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IST() {
        super("SurveyIconScaleResponseOptionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        List list = this.A03;
        int i2 = this.A00;
        boolean z = this.A04;
        C89744Gn c89744Gn = this.A02;
        JS4 js4 = (JS4) list.get(i2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A0K();
        c26uA01.A2V();
        c26uA01.A1r(AnonymousClass277.ALL);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A1A(C01882._name_removed__res_0x7f19000f);
        c2ggA05.A1K(C01882._name_removed__res_0x7f19000f);
        if (i2 == 0) {
            i = C01914.surveytools_rapid_feedback_facehappy;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    i = C01914.surveytools_rapid_feedback_faceunhappy;
                }
                c2ggA05.A2Q((!z ? EnumC41571rt.A01 : EnumC41571rt.A20).attr);
                c26uA01.A2P(AbstractC22352AkD.A0E(c2ggA05));
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A2V();
                c26uA012.A2U();
                c26uA012.A1N(2132344832);
                c26uA012.A21(AnonymousClass277.BOTTOM, 2132344832);
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A34(!z ? js4.A01 : " ");
                c2imA05.A2t(C01882._name_removed__res_0x7f190017);
                c2imA05.A2p(EnumC41571rt.A20.attr);
                AbstractC22355AkG.A1C(c26uA012, c26uA01, c2imA05.A2N());
                c26uA01.A1a(c89744Gn);
                return c26uA01.A00;
            }
            i = C01914.surveytools_rapid_feedback_faceneutral;
        }
        c2ggA05.A2S(i);
        c2ggA05.A2Q((!z ? EnumC41571rt.A01 : EnumC41571rt.A20).attr);
        c26uA01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C26u c26uA0122 = C26D.A01(c41681s6, null, 0);
        c26uA0122.A2V();
        c26uA0122.A2U();
        c26uA0122.A1N(2132344832);
        c26uA0122.A21(AnonymousClass277.BOTTOM, 2132344832);
        C2IM c2imA052 = C2IK.A05(c41681s6, 0);
        c2imA052.A34(!z ? js4.A01 : " ");
        c2imA052.A2t(C01882._name_removed__res_0x7f190017);
        c2imA052.A2p(EnumC41571rt.A20.attr);
        AbstractC22355AkG.A1C(c26uA0122, c26uA01, c2imA052.A2N());
        c26uA01.A1a(c89744Gn);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A04), this.A02, this.A03};
    }
}
