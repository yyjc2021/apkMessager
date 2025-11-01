package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bar, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24132Bar extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0p(80.0f);
        c49312FhA05.A0a(80.0f);
        c49312FhA05.A2S(AbstractC47244Mer.A00(C41681s6.A00(c41681s62), this.A01));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c49312FhA05.A1s(anonymousClass277, 16.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2h(2132033762);
        c2heA05.A1o(c28u);
        c2heA05.A2Q();
        c2heA05.A2d();
        c2heA05.A2U();
        c2heA05.A2p(this.A01);
        c2heA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0E);
    }
}
