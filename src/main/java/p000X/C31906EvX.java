package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.EvX */
/* loaded from: classes7.dex */
public final class C31906EvX extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawableA04;
        C24750yX.A0G(c479229a, 0);
        C30389EKx c30389EKx = (C30389EKx) AbstractC22355AkG.A0q(c479229a, 82152);
        C41681s6 c41681s6 = c479229a.A06;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        boolean z = this.A03;
        Context context = c41681s6.A0C;
        if (z) {
            Resources resourcesA0F = C18N.A0F(context);
            C36562HYp c36562HYp = new C36562HYp(C01903.m4_call_control_button_red, 0);
            C36562HYp c36562HYp2 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx.A02).A05(EnumC34131dQ.A5Z, EnumC45771zl.SIZE_28), 0);
            drawableA04 = AbstractC36561HYo.A04(resourcesA0F, null, c36562HYp, c36562HYp, c36562HYp, c36562HYp, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, true, true);
        } else {
            Resources resourcesA0F2 = C18N.A0F(context);
            C36562HYp c36562HYp3 = new C36562HYp(C01903.m4_call_control_button_default, 0);
            C36562HYp c36562HYp4 = new C36562HYp(C01903.m4_call_control_button_pressed, 0);
            C36562HYp c36562HYp5 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx.A02).A00(), 0);
            drawableA04 = AbstractC36561HYo.A04(resourcesA0F2, null, c36562HYp3, c36562HYp4, c36562HYp3, c36562HYp4, c36562HYp5, c36562HYp5, c36562HYp5, c36562HYp5, true, false);
        }
        c2ggA05.A2T(drawableA04);
        c2ggA05.A0a(40.0f);
        c2ggA05.A0p(40.0f);
        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
        c2ggA05.A2E(true);
        AbstractC165617oR.A1L(c2ggA05, new C22538AnI(0, c479229a, this));
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(2132024815);
        c2ggA05.A2A("lobby_leave_button");
        if (!z) {
            c2ggA05.A2P(this.A02.B7P());
        }
        c2ggA05.A0D();
        return c2ggA05.A00;
    }
}
