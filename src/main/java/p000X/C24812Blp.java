package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Blp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24812Blp extends C1H4 {
    public Drawable A00;
    public FbUserSession A01;
    public C57162hE A02;
    public C27135CpR A03;
    public AbstractC26031CPa A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A05;
        C41681s6 c41681s6 = c479229a.A06;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        MigColorScheme migColorScheme2 = this.A05;
        c93934aXA0X.A2T(migColorScheme2);
        c93934aXA0X.A2a(false);
        C28261DSh.A03(c93934aXA0X, this, 129);
        c93934aXA0X.A2U(this.A07 ? EnumC34121dP.A02 : EnumC34121dP.A06);
        c93934aXA0X.A2R(migColorScheme2.B7S());
        if (this.A09) {
            DBA dbaA00 = DBA.A00();
            DBA.A06(dbaA00, c479229a, 2132031489);
            dbaA00.A0B(this.A05);
            DBA.A05(c93934aXA0X, dbaA00, this, 60);
        }
        C93914aV c93914aVA2N = c93934aXA0X.A2N();
        E3Y e3yA00 = E3Y.A00(this, 31);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, AbstractC22359AkK.A07());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A0V.A00);
        c22934Au6A05.A2M(!this.A08);
        c22934Au6A05.A2L("");
        c22934Au6A05.A2R(this.A05);
        c22934Au6A05.A0G();
        AbstractC26031CPa abstractC26031CPa = this.A04;
        if (C24750yX.areEqual(abstractC26031CPa, C25680C3n.A00)) {
            i = 2132031791;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25681C3o.A00)) {
            i = 2132031792;
        } else if (C24750yX.areEqual(abstractC26031CPa, C3p.A00)) {
            i = 2132031794;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25679C3m.A00)) {
            i = 2132031790;
        } else {
            if (!(abstractC26031CPa instanceof C25678C3l)) {
                throw C18N.A16();
            }
            i = 2132031793;
        }
        c22934Au6A05.A2P(i);
        C22934Au6.A07(c2h4A0V, c22934Au6A05, this, 151);
        return D0V.A00(c93914aVA2N, C2H5.A0K(c41681s6, c2h4A0V, c29xA00, c28u, null, enumC49622Gn), c479229a, migColorScheme, e3yA00);
    }
}
