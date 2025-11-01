package p000X;

import android.text.Html;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Bc0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24203Bc0 extends C1H4 {
    public FbUserSession A00;
    public C26841CkR A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A02;
        d9fA0T.A03(CO9.A0O, migColorScheme);
        d9fA0T.A03(CO9.A0N, migColorScheme);
        CAW caw = new CAW(ImageView.ScaleType.CENTER_CROP, 250, C01903.ask_friend_qr);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029024);
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A03, new BW5(new BT7(DFG.A00(this, 113), null, AbstractC480029j.A08(c2h4A0V, 2132029122), null), caw, Html.fromHtml(AbstractC165617oR.A0u(c41681s62, AbstractC22360AkL.A0q(c41681s62.A0C), 2132029023), zA1b ? 1 : 0), null, strA08, null, zA1b, true), null, this.A02, zA1b));
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        MigColorScheme migColorScheme2 = this.A02;
        c93934aXA05.A2T(migColorScheme2);
        c93934aXA05.A2a(zA1b);
        c93934aXA05.A0R();
        c93934aXA05.A0T();
        c93934aXA05.A2Z(zA1b);
        c93934aXA05.A2P();
        C28261DSh.A03(c93934aXA05, this, 95);
        int i = AbstractC93944aY.A00;
        DBA dbaA02 = DBA.A02(c2h4A0V, 2132033181);
        dbaA02.A0B(migColorScheme2);
        DBA.A06(dbaA02, c2h4A0V, 2132033181);
        DBA.A05(c93934aXA05, dbaA02, this, 54);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
