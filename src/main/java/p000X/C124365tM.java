package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5tM */
/* loaded from: classes4.dex */
public final class C124365tM extends C4C0 {
    public FbUserSession A00;
    public C4EB A01;

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A05(new C42271tO(!C18P.A0W().Ac7(C1DM.A14, false) ? 1 : 0, "RED_WITH_TEXT"));
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(C18N.A0D())), new C30203ECw(fbUserSession, this, 1), AbstractC22351AkC.A00(136));
        this.A01 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C4EB c4eb;
        C4EB c4eb2 = this.A01;
        if (c4eb2 == null || !c4eb2.BaV() || (c4eb = this.A01) == null) {
            return;
        }
        c4eb.DGl();
    }
}
