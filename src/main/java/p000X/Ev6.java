package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes7.dex */
public final class Ev6 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC22362AkN.A0S(null, new C61672qw(C0RG.A00, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C1071951t c1071951tA05 = C1071851s.A05(c41681s62, zA1b ? 1 : 0);
        c1071951tA05.A1K(C01882._name_removed__res_0x7f190015);
        c1071951tA05.A1A(C01882._name_removed__res_0x7f190015);
        c1071951tA05.A0D();
        c2h4A00.A00(c1071951tA05.A01);
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2p(this.A01);
        c2heA05.A2h(2132020781);
        c2heA05.A2c();
        c2heA05.A2U();
        c2heA05.A2t(zA1b);
        c2heA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f19001b);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        return C2H5.A0Z(c41681s6, c2h4A00, c29xA0S);
    }
}
