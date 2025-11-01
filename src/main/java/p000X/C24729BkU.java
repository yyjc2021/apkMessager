package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BkU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24729BkU extends C1H4 {
    public Drawable A00;
    public FbUserSession A01;
    public C57162hE A02;
    public C26864Cko A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A04;
        EnumC34121dP enumC34121dP = this.A06 ? EnumC34121dP.A02 : EnumC34121dP.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        MigColorScheme migColorScheme2 = this.A04;
        c93934aXA0X.A2T(migColorScheme2);
        c93934aXA0X.A2a(false);
        C28261DSh.A03(c93934aXA0X, this, 123);
        c93934aXA0X.A2U(enumC34121dP);
        c93934aXA0X.A2R(migColorScheme2.B7S());
        C93914aV c93914aVA2N = c93934aXA0X.A2N();
        E3Y e3yA00 = E3Y.A00(this, 24);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, AbstractC22359AkK.A06());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V.A00);
        c22934Au6A05.A2R(this.A04);
        c22934Au6A05.A0G();
        c22934Au6A05.A2P(2132031008);
        C22934Au6.A07(c2h4A0V, c22934Au6A05, this, 145);
        return D0V.A00(c93914aVA2N, C2H5.A0K(c41681s6, c2h4A0V, c29xA00, c28u, null, enumC49622Gn), c479229a, migColorScheme, e3yA00);
    }
}
