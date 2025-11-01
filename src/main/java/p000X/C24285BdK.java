package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BdK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24285BdK extends C1H4 {
    public FbUserSession A00;
    public CXp A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List<BQQ> listA0f = AbstractC22364AkP.A0f(this.A01.A03, c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (BQQ bqq : listA0f) {
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
            MigColorScheme migColorScheme = this.A02;
            C18P.A1I(migColorScheme, bqq);
            C1089959u c1089959u = new C1089959u();
            c1089959u.A01 = migColorScheme;
            c1089959u.A00 = bqq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22359AkK.A1L(c2h4A0V, c1089959u, c58hA0X);
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
