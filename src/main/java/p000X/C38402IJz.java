package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IJz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38402IJz extends C1H4 {
    public View.OnClickListener A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        AbstractC36436HSr.A0x(AbstractC480329m.A00(c479229a), c62oA0T, EnumC41571rt.A0I, C41601rw.A02);
        c62oA0T.setCornerRadius(AbstractC81593qX.A01());
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, c62oA0T, 2);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC22362AkN.A0Y(C61682qx.A00(c29xA01, C0RG.A0G, 0, jA0G), AbstractC22353AkE.A0m(0, AbstractC165627oS.A0B()), 0, jA0G), C0RG.A08, "north_star_overflow_menu_privacy_policy_component", 2), new C43769Kkr(this, 6), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(fbUserSessionA0G, 1);
        ILO ilo = new ILO();
        ilo.A01 = fbUserSessionA0G;
        ilo.A00 = onClickListener;
        ilo.A02 = true;
        return AbstractC22358AkJ.A0S(ilo, c41681s6, c2h4A0V, c29xA0W);
    }
}
