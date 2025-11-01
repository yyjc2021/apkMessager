package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BpA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25019BpA extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final EAV A02;
    public final C22614AoY A03;
    public final C21D A04;
    public final MigColorScheme A05;

    public C25019BpA(FbUserSession fbUserSession, EAV eav, C22614AoY c22614AoY, C21D c21d, MigColorScheme migColorScheme, int i) {
        C18Q.A0W(fbUserSession, migColorScheme, c22614AoY);
        AbstractC93754aD.A1M(c21d, eav);
        this.A01 = fbUserSession;
        this.A05 = migColorScheme;
        this.A03 = c22614AoY;
        this.A00 = i;
        this.A04 = c21d;
        this.A02 = eav;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C21D c21d = this.A04;
        String strA0s = AbstractC22355AkG.A0s(c21d);
        DNT dnt = (DNT) C2J4.A00(c479229a, new C22410AlA(strA0s, this, 27), new Object[]{Integer.valueOf(this.A00), strA0s});
        return new C25219BsW(this.A01, this.A02, this.A03, c21d, dnt, this.A05, C0RG.A0u, -1);
    }
}
