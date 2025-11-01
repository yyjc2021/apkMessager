package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class ISD extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A00;

    public ISD() {
        super("SurveyActionButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A00;
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A1s(AnonymousClass277.RIGHT, 28.0f);
        anonymousClass273A0S.A0s(15.0f);
        anonymousClass273A0S.A0r(15.0f);
        anonymousClass273A0S.A0L();
        anonymousClass273A0S.A0H();
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        c94094anA05.A1s(AnonymousClass277.ALL, 4.0f);
        c94094anA05.A00.A0G = c94094anA05.A02.A0C(2132031368);
        c94094anA05.A2Q(C01882._name_removed__res_0x7f190017);
        c94094anA05.A2P((z ? EnumC41571rt.A0B : EnumC41571rt.A0e).attr);
        c94094anA05.A0D();
        return AbstractC22352AkD.A0S(c94094anA05.A00, anonymousClass273A0S);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AbstractC36436HSr.A1b(C18N.A0g(), this.A00);
    }
}
