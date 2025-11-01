package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.84i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1726184i extends C1H4 {
    public final InterfaceC875945w A00;
    public final InterfaceC21908AcS A01;
    public final FbUserSession A02;
    public final C1GB A03;

    public C1726184i(FbUserSession fbUserSession, C1GB c1gb, InterfaceC875945w interfaceC875945w, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = interfaceC875945w;
        this.A03 = c1gb;
        this.A01 = interfaceC21908AcS;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2GO c2goA00 = C2GL.A00(c479229a.A06);
        c2goA00.A2P(this.A03);
        c2goA00.A1d(new C49332Fj(new C186608qJ(this, 2)));
        return c2goA00.A2N();
    }
}
