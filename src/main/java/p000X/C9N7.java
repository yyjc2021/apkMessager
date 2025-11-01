package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9N7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9N7 extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC22181AhA A01;
    public final InterfaceC21908AcS A02;
    public final C1GB A03;

    public C9N7(FbUserSession fbUserSession, C1GB c1gb, InterfaceC22181AhA interfaceC22181AhA, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = c1gb;
        this.A00 = fbUserSession;
        this.A02 = interfaceC21908AcS;
        this.A01 = interfaceC22181AhA;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2GO c2goA00 = C2GL.A00(AbstractC165617oR.A0I(c479229a));
        AbstractC165617oR.A1L(c2goA00, C187128rE.A00(this, c479229a, 6));
        c2goA00.A2P(this.A03);
        return c2goA00.A2N();
    }
}
