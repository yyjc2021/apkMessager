package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9KY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KY extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C181488gO c181488gO = this.A02;
        Integer num = c181488gO.A0F;
        C24750yX.A0B(num);
        C178458aD c178458aD = new C178458aD(c181488gO.A03.A0V, num, 0, false, c181488gO.A0a, false, false, false, false, false, false, false, false, false, false, false, false, C18O.A1W(c181488gO.A08, EnumC113175So.A04), false, false);
        C41681s6 c41681s6 = c479229a.A06;
        C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c178438aBA05.A2P(fbUserSession);
        c178438aBA05.A2R(c178458aD);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        c178438aBA05.A2Q(interfaceC187048r6);
        c178438aBA05.A2S(AbstractC480029j.A08(c479229a, 2132019835));
        c178438aBA05.A01.A01 = interfaceC187048r6.B0P().BCT();
        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
        c178478aFA05.A2P(fbUserSession);
        c178478aFA05.A2Q(c178438aBA05.A2N());
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A01.A00 = interfaceC187048r6.AcU(EnumC84603wV.A02, C0RG.A01);
        c178478aFA05.A2R(interfaceC187048r6);
        return c178478aFA05.A2N();
    }
}
