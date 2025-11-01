package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.7dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159477dp implements InterfaceC22206Ahh {
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public String A02;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C18P.A1I(c41681s6, c1gb);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        Context context = c41681s6.A0C;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{context.getColor(C01872._name_removed__res_0x7f18007c), context.getColor(C01872._name_removed__res_0x7f18007b)});
        C26u c26uA00 = C26D.A00(c41681s6);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        c2goA00.A1Q(gradientDrawable);
        c26uA00.A2P(c2goA00.A2N());
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) throws Resources.NotFoundException {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c1gb);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        Context contextA00 = C41681s6.A00(c41681s6);
        C7BO c7bo = (C7BO) AbstractC93744aC.A0e(abstractC90674Kz, 67627);
        int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String str = this.A02;
        C29Y c29y = C29X.A02;
        c26uA01.A2P(new C38540IPh(c1gb, C61682qx.A00(null, C0RG.A0u, 0, Double.doubleToRawLongBits(50.0d)), c7bo, str, dimensionPixelSize, 0));
        c26uA01.A2R(C28u.FLEX_END);
        return c26uA01.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        C24750yX.A0G(context, 0);
        return ((C7BO) AbstractC93744aC.A0e(this.A01, 67627)).A00(this.A02);
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
    }
}
