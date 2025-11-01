package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bf7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24396Bf7 extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public C6HV A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0Q(C0RG.A0C, zA1b ? 1 : 0, Double.doubleToRawLongBits(64.0d)), C0RG.A0H, zA1b ? 1 : 0, AbstractC165617oR.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C57162hE c57162hE = this.A01;
        C6HV c6hv = this.A02;
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, c57162hE, c6hv);
        C24518Bh5 c24518Bh5 = new C24518Bh5();
        c24518Bh5.A00 = fbUserSession;
        c24518Bh5.A04 = migColorScheme;
        c24518Bh5.A02 = c57162hE;
        c24518Bh5.A03 = c6hv;
        c24518Bh5.A01 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Z(c24518Bh5, c41681s6, c2h4A0V, c29xA00);
    }
}
