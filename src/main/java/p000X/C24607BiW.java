package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24607BiW extends C1H4 {
    public FbUserSession A00;
    public C23961BSy A01;
    public C23882BPj A02;
    public C26884Cl8 A03;
    public C26885Cl9 A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0U;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA0L = AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2S(2132022165);
        MigColorScheme migColorScheme2 = this.A05;
        c93934aXA05.A2T(migColorScheme2);
        c93934aXA05.A2a(zA1b);
        C28261DSh.A02(migColorScheme2, c93934aXA05, this, 144);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        if (this.A01.A00) {
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2P(25.0f);
            c22876At8A05.A2Q(this.A05);
            C22876At8.A06(c2h4A0V2, c22876At8A05);
            c1gbA0U = C2H5.A0U(c41681s62, c2h4A0V2);
        } else {
            C23882BPj c23882BPj = this.A02;
            C26884Cl8 c26884Cl8 = this.A03;
            AbstractC93764aE.A0k(1, fbUserSession, c23882BPj, c26884Cl8);
            C24368Bef c24368Bef = new C24368Bef();
            c24368Bef.A00 = fbUserSession;
            c24368Bef.A03 = migColorScheme;
            c24368Bef.A01 = c23882BPj;
            c24368Bef.A02 = c26884Cl8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0U = c24368Bef;
        }
        return AbstractC165607oQ.A0Y(c1gbA0U, c41681s6, c2h4A0V, c29xA0L);
    }
}
