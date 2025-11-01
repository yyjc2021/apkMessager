package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Box, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25006Box extends C1H4 {
    public static final int A05 = AbstractC22353AkE.A02();
    public FbUserSession A00;
    public ThreadSummary A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        InterfaceC78183kB interfaceC78183kBA0P = ((C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670)).A0P(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A01.A0G = false;
        MigColorScheme migColorScheme = this.A02;
        c93994adA05.A2R(migColorScheme);
        C24750yX.A0F(interfaceC78183kBA0P);
        String str = this.A04;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession2 = this.A00;
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V.A00(new C53312Zh(fbUserSession2, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kBA0P, null, null, null));
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2q(str);
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A2v(true);
        c2heA0p.A1s(AnonymousClass277.LEFT, A05);
        c2heA0p.A2d();
        c2heA0p.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        c93994adA05.A2Q(C2H5.A0V(c41681s6, c2h4A0V));
        c93994adA05.A2T(this.A03);
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A2W(true);
        return c93994adA05.A2N();
    }
}
