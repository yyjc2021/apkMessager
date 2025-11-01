package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiL */
/* loaded from: classes6.dex */
public final class C24596BiL extends C1H4 {
    public FbUserSession A00;
    public C26992Cmu A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA03 = AbstractC165617oR.A03();
        C2H9 c2h9A2N = null;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA03), zA1b ? 1 : 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, zA1b);
        c2heA0o.A2q(this.A03);
        c2heA0o.A2L(this.A04);
        c2heA0o.A2D(true);
        c2heA0o.A2H(true);
        c2heA0o.A2b();
        c2heA0o.A2V();
        MigColorScheme migColorScheme = this.A02;
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0o);
        if (this.A05) {
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s62, zA1b);
            c2heA0o2.A2h(2132026154);
            c2heA0o2.A17(2132026153);
            AbstractC165607oQ.A1M(c2heA0o2);
            c2heA0o2.A2b();
            AbstractC22352AkD.A1N(c2heA0o2);
            c2heA0o2.A2p(migColorScheme);
            c2heA0o2.A0K();
            AbstractC165617oR.A1S(c2heA0o2, new C29706Dwz(39, c2h4A0V, this));
            c2heA0o2.A2l(C29W.A07);
            C18O.A13(c2heA0o2, EnumC45451zD.A03, AnonymousClass277.END);
            c2h9A2N = c2heA0o2.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0L);
    }
}
