package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24339BeC extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2), C29799Dyg.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        c93934aXA0X.A2T(this.A02);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A03, zA1b);
        return AbstractC165607oQ.A0Y(this.A01, c41681s6, c2h4A0V, c29xA0W);
    }
}
