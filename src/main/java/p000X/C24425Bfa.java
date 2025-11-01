package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24425Bfa extends C1H4 {
    public FbUserSession A00;
    public C27001CnD A01;
    public BQU A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0L = AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BQU bqu = this.A02;
        C18P.A1J(fbUserSession, bqu);
        C24281BdG c24281BdG = new C24281BdG();
        c24281BdG.A00 = fbUserSession;
        c24281BdG.A02 = migColorScheme;
        c24281BdG.A01 = bqu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Z(c24281BdG, c41681s6, c2h4A0V, c29xA0L);
    }
}
