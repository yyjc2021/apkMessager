package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BbU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24171BbU extends C1H4 {
    public FbUserSession A00;
    public C27215Cqk A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0E(), C0RG.A01, 75.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C27215Cqk c27215Cqk = this.A01;
        C18Q.A0W(fbUserSession, migColorScheme, c27215Cqk);
        C24170BbT c24170BbT = new C24170BbT();
        c24170BbT.A00 = fbUserSession;
        c24170BbT.A02 = migColorScheme;
        c24170BbT.A01 = c27215Cqk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24170BbT);
        return C2H5.A08(c41681s6, c2h4A0V, c29xA00);
    }
}
