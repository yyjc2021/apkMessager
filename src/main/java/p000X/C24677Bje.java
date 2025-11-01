package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bje, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24677Bje extends C1H4 {
    public long A00;
    public long A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C22833AsR A04;
    public C21D A05;
    public MigColorScheme A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        DND dnd = new DND(C273318u.A00(82503), c479229a, this);
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A06;
        return new C25083BqC(fbUserSession, new DNS(this), migColorScheme, C29313Dqc.A00, new C29102DnB(this, 40), C29691Dwk.A01(this, dnd, 3), true, true);
    }
}
