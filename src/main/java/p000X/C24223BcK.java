package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24223BcK extends C1H4 {
    public FbUserSession A00;
    public C26868Cks A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        MigColorScheme migColorScheme2 = this.A02;
        c93934aXA05.A2T(migColorScheme2);
        c93934aXA05.A2a(false);
        C28261DSh.A02(migColorScheme2, c93934aXA05, this, StringTreeSet.OFFSET_BASE_ENCODING);
        C93914aV c93914aVA2N = c93934aXA05.A2N();
        E3Y e3yA00 = E3Y.A00(this, 29);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, c28u, 1));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA0d, AbstractC22353AkE.A0n(0, jA05), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        U9Q u9q = C25172Brd.A06;
        return D0V.A00(c93914aVA2N, AbstractC165607oQ.A0a(new C25172Brd(DFG.A00(this, 148), this.A02, AbstractC480029j.A08(c2h4A0V, 2132031771), null, false, true), c41681s6, c2h4A0V, c29xA0Y), c479229a, migColorScheme, e3yA00);
    }
}
