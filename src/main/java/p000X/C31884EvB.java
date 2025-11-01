package p000X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.EvB */
/* loaded from: classes7.dex */
public final class C31884EvB extends C1H4 {
    public S2B A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C30389EKx c30389EKx = (C30389EKx) AbstractC22355AkG.A0q(c479229a, 82152);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        MigColorScheme migColorScheme2 = this.A01;
        if (migColorScheme2 != null) {
            migColorScheme = migColorScheme2;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(c30389EKx.A03(AbstractC22358AkJ.A0E(c41681s6), C01903.vcl_share_button_background));
        c2ggA05.A0a(40.0f);
        c2ggA05.A0p(40.0f);
        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
        c2ggA05.A2P(migColorScheme.B7P());
        c2ggA05.A2E(true);
        AbstractC165617oR.A1L(c2ggA05, new C22538AnI(1, c479229a, this));
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(2132024821);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
