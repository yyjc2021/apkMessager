package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Boj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24992Boj extends C1H4 {
    public final int A00;
    public final int A01;
    public final E7Z A02;
    public final MigColorScheme A03;
    public final FbUserSession A04;

    public C24992Boj(FbUserSession fbUserSession, E7Z e7z, MigColorScheme migColorScheme, int i) {
        C18Q.A0W(fbUserSession, migColorScheme, e7z);
        this.A04 = fbUserSession;
        this.A03 = migColorScheme;
        this.A02 = e7z;
        this.A01 = i;
        this.A00 = 2132023817;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA00 = C61672qw.A00(AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(migColorScheme)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, zA1b);
        c2heA0j.A2h(this.A01);
        c2heA0j.A2W();
        c2heA0j.A2U();
        c2heA0j.A2p(migColorScheme);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1C(c2heA0j, enumC45451zD);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0j, zA1b ? 1 : 0);
        c2heA0e.A2v(zA1b);
        c2heA0e.A2Q();
        c2heA0e.A2h(this.A00);
        AbstractC22352AkD.A1O(c2heA0e);
        AbstractC22352AkD.A1N(c2heA0e);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2E(true);
        AbstractC165617oR.A1S(c2heA0e, E3Y.A00(this, 43));
        AbstractC165617oR.A1C(c2heA0e, enumC45451zD);
        C18O.A13(c2heA0e, EnumC45451zD.A07, AnonymousClass277.START);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
