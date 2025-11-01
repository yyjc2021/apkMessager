package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mm */
/* loaded from: classes5.dex */
public final class C196179Mm extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    public C196179Mm(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A00, 100.0f, 0), C0RG.A01, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2S(c45761zkA0O.A09(EnumC34131dQ.A4l));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2n(C29V.A0A);
        c2heA05.A2p(this.A01);
        c2heA05.A2b();
        c2heA05.A2Q();
        c2heA05.A2g(2);
        c2heA05.A2h(2132021879);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
