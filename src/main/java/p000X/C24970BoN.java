package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoN */
/* loaded from: classes6.dex */
public final class C24970BoN extends C1H4 {
    public static final long A04 = AbstractC22358AkJ.A08();
    public long A00;
    public FbUserSession A01;
    public C27449CvI A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), num, new C22370AkW(this, 13));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, A04);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s63, zA1b);
        c2heA0j.A2h(2132017908);
        c2heA0j.A2Y();
        c2heA0j.A2V();
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s63, zA1b);
        AbstractC93744aC.A1E(c2heA0j2, EnumC45451zD.A05);
        AbstractC22356AkH.A1N(c2heA0j2, 2132017907);
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA0j2);
        long j = this.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        AbstractC22355AkG.A1H(c2heA05, new C29698Dwr(j, 1));
        c2heA05.A2v(zA1b);
        c2heA05.A2Q();
        AbstractC93744aC.A1E(c2heA05, EnumC45451zD.A03);
        c2heA05.A2h(2132017911);
        c2heA05.A2b();
        AbstractC22352AkD.A1N(c2heA05);
        c2heA05.A2p(this.A03);
        AbstractC165617oR.A1S(c2heA05, new C29705Dwy(j, this, 5));
        AbstractC22358AkJ.A1C(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0Y);
    }
}
