package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bi9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24584Bi9 extends C1H4 {
    public long A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C29X A03;
    public C4P A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0C, zA1b ? 1 : 0, AbstractC22356AkH.A06());
        C28u c28u = C28u.CENTER;
        C29X c29xA00 = AbstractC165637oT.A0T(AbstractC165637oT.A0S(c29xA0Q, C0RG.A00, c28u), C0RG.A03, new C29971E3m(34, c479229a, this)).A00(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V.A00, zA1b);
        AbstractC22358AkJ.A1U(c2heA0o, this.A04.A01);
        c2heA0o.A2p(this.A05);
        c2heA0o.A1o(c28u);
        c2heA0o.A0w(16.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
