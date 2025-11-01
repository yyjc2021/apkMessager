package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bax, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24138Bax extends C1H4 {
    public FbUserSession A00;
    public C109525Bv A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iAk8;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), 16.0f);
        C272118f.A01(68201);
        C29Y c29y = C29X.A02;
        C109525Bv c109525Bv = this.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A08, c109525Bv.A04));
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323002280922847L)) {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c479229a.A06);
            AbstractC49322Fi.A00(c24067BZoA05, c29xA0d);
            c24067BZoA05.A2R(c109525Bv.A01);
            c24067BZoA05.A2T(c109525Bv.A03);
            c24067BZoA05.A2L(c109525Bv.A02);
            c24067BZoA05.A2M(c109525Bv.A06);
            c1gbA2N = C24067BZo.A06(c109525Bv.A05 ? DFH.A01(this, 126) : null, c24067BZoA05);
        } else {
            C94074al c94074alA05 = C94064ak.A05(c479229a.A06);
            AbstractC49322Fi.A00(c94074alA05, c29xA0d);
            c94074alA05.A2Y(fbUserSession);
            c94074alA05.A01.A00 = iA00;
            c94074alA05.A2V(C01882._name_removed__res_0x7f19000b);
            AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
            c94074alA05.A2b(c109525Bv.A03);
            AbstractC22356AkH.A1G(c94074alA05, C2IH.A05);
            c94074alA05.A2d(false);
            c94074alA05.A2L(c109525Bv.A02);
            boolean z = c109525Bv.A06;
            c94074alA05.A2M(z || c109525Bv.A05);
            c94074alA05.A1a(c109525Bv.A05 ? C22538AnI.A00(c479229a, this, 49) : null);
            float f = iA00;
            MigColorScheme migColorScheme = c109525Bv.A01;
            if (z) {
                iAk8 = AbstractC22362AkN.A02(c94074alA05, migColorScheme, f);
            } else {
                c94074alA05.A2X(AbstractC50172Iv.A05(f, migColorScheme.Ak6()));
                iAk8 = migColorScheme.Ak8();
            }
            c94074alA05.A2W(iAk8);
            c1gbA2N = c94074alA05.A2N();
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }
}
