package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* loaded from: classes5.dex */
public final class AL0 implements InterfaceC22206Ahh {
    public static final AL0 A00 = new AL0();

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C18P.A1I(c41681s6, c1gb);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        Context context = c41681s6.A0C;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{context.getColor(C01872._name_removed__res_0x7f18007c), context.getColor(C01872._name_removed__res_0x7f18007b)});
        C26u c26uA00 = C26D.A00(c41681s6);
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        c2goA0e.A1Q(gradientDrawable);
        return AbstractC165607oQ.A0X(c26uA00, c2goA0e.A2N());
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C18P.A1I(c41681s6, c1gb);
        int iA04 = AbstractC165627oS.A04(c41681s6.A0C);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AL4 al4 = AL4.A00;
        C29Y c29y = C29X.A02;
        c26uA01.A2P(new C38540IPh(c1gb, C61682qx.A00(null, C0RG.A0u, 0, AbstractC165617oR.A04()), al4, "Fire", iA04, 0));
        c26uA01.A2R(C28u.FLEX_END);
        c26uA01.A2F(false);
        c26uA01.A2G(false);
        return new C24895BnA(c26uA01.A00);
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        return false;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
    }
}
