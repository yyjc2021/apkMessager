package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24550Bhb extends C1H4 {
    public FbUserSession A00;
    public C109135Ai A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A01, true, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZU bzuA05 = C25388Bvo.A05(c2h4A0V.A00);
        bzuA05.A2Q(this.A00);
        bzuA05.A2R(this.A02);
        bzuA05.A2S(this.A03);
        bzuA05.A01.A03 = this.A04;
        bzuA05.A02.set(3);
        c2h4A0V.A00(bzuA05.A2N());
        C109135Ai c109135Ai = this.A01;
        C24750yX.A0G(c109135Ai, 1);
        C24088Ba9 c24088Ba9 = new C24088Ba9();
        c24088Ba9.A00 = c109135Ai;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22355AkG.A0I(c24088Ba9, c41681s6, c2h4A0V, c29xA0V);
    }
}
