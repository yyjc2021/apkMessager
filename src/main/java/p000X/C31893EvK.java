package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvK */
/* loaded from: classes7.dex */
public final class C31893EvK extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C30389EKx c30389EKx = (C30389EKx) AbstractC22355AkG.A0q(c479229a, 82152);
        C41681s6 c41681s6 = c479229a.A06;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(c30389EKx.A02(AbstractC22358AkJ.A0E(c41681s6)));
        c2ggA05.A0a(40.0f);
        c2ggA05.A0p(40.0f);
        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
        c2ggA05.A2P(this.A02.B7P());
        c2ggA05.A2E(true);
        AbstractC165617oR.A1L(c2ggA05, new C29707Dx0(49, c479229a, this));
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A0I();
        c2ggA05.A17(2132032446);
        c2ggA05.A2A("lobby_back_button");
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
