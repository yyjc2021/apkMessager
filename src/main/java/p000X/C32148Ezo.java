package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Ezo */
/* loaded from: classes7.dex */
public final class C32148Ezo extends C4C0 {
    public int A00;
    public FbUserSession A01;
    public C95214d3 A02;
    public C273418w A03;
    public C35222Gnh A04;
    public D38 A05;

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(68103);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("pageID", ((FbUserSessionImpl) fbUserSession).A00);
        graphQlQueryParamSetA0U.A06("commType", C18O.A0k(C1CO.A08(), 36888743961298739L));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31243EjP.class, null, "PrivateReplyBadgeQuery", null, "fbandroid", null, 1940755783, 0, 3348774822L, 3348774822L, false, true));
        this.A02.A09(fbUserSession, C34861Ggc.A00, new C34864Ggf(this, 3), c84793wtA0F, "PrivateReplyTabBadgeControllerQuery", C273418w.A0E(this.A03));
        D38 d38 = this.A05;
        C35222Gnh c35222Gnh = this.A04;
        C24750yX.A0G(c35222Gnh, 0);
        d38.A00.add(c35222Gnh);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        this.A02.A0E("PrivateReplyTabBadgeControllerQuery");
        D38 d38 = this.A05;
        C35222Gnh c35222Gnh = this.A04;
        C24750yX.A0G(c35222Gnh, 0);
        d38.A00.remove(c35222Gnh);
    }
}
