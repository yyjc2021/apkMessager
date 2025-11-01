package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BhY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24547BhY extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public CJ5 A02;
    public MigColorScheme A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        int iOrdinal = this.A02.ordinal();
        if (iOrdinal == 0) {
            i = 2132030412;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 2132030410;
        }
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V, i);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2P();
        C28260DSg.A01(c93934aXA05, this, 36);
        c93934aXA05.A0q(100.0f);
        c93934aXA05.A2a(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(AbstractC22362AkN.A0I(AbstractC22362AkN.A0M(null, AbstractC165607oQ.A02(enumC45451zD) + 40.0f, 0), AbstractC165607oQ.A02(enumC45451zD), 0), C0RG.A03, 0, AbstractC22359AkK.A08(EnumC45451zD.A05)), C0RG.A00, 100.0f, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        BZF bzfA05 = C25484BxM.A05(c2h4A0V2.A00);
        bzfA05.A2P(this.A00);
        bzfA05.A2Q(migColorScheme);
        bzfA05.A01.A0C = true;
        bzfA05.A0q(100.0f);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132030411);
        C25484BxM c25484BxM = bzfA05.A01;
        c25484BxM.A0A = strA08;
        c25484BxM.A04 = this.A01;
        return AbstractC165617oR.A0H(AbstractC22354AkF.A0Z(bzfA05.A2N(), c41681s6, c2h4A0V2, c29xA00, enumC49622Gn), c41681s6A0N, c2h4A0V);
    }
}
