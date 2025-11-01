package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.BgL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24472BgL extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public C29X A02;
    public MigColorScheme A03;
    public CharSequence A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C94074al c94074alA05 = C94064ak.A05(AbstractC22352AkD.A0N(c479229a));
        c94074alA05.A2Y(this.A01);
        c94074alA05.A2V(C01882._name_removed__res_0x7f190015);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
        c94074alA05.A2b(this.A04);
        c94074alA05.A2Z(C2IH.A04);
        c94074alA05.A2a(C2I4.A02);
        c94074alA05.A2d(false);
        c94074alA05.A2M(true);
        c94074alA05.A01.A0E = this.A00;
        c94074alA05.A2X(C0DE.A05(AbstractC480329m.A00(c479229a), R.attr._name_removed__res_0x7f040bca, C01903.banner_notif_button_background));
        c94074alA05.A2W(this.A03.AjM());
        AbstractC49322Fi.A00(c94074alA05, this.A02);
        return c94074alA05.A2N();
    }
}
