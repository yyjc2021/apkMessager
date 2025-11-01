package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;

/* renamed from: X.JAj */
/* loaded from: classes8.dex */
public final class C40340JAj {
    public Context A00;
    public C124755u4 A01;
    public C124755u4 A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C37343HoH A07;

    public final void A00() {
        C37343HoH c37343HoH = this.A07;
        if (c37343HoH != null) {
            C273418w.A0G(this.A03);
            C41880Jr0.A01(c37343HoH, new C42633KFc(this, 1));
        }
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C37343HoH c37343HoH = this.A07;
        if (c37343HoH != null) {
            C124755u4 c124755u4 = this.A01;
            if (c124755u4 != null) {
                c37343HoH.A02(fbUserSession, c124755u4, null, null, (C36705Hbs) C273418w.A0D(this.A04), false);
            }
            LithoView lithoView = c37343HoH.A02;
            if (lithoView != null) {
                ((BaseMountingView) lithoView).A0J.A0E();
            }
            C273418w.A0G(this.A03);
            C41880Jr0.A00(c37343HoH, null);
        }
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC44330Kuq interfaceC44330Kuq, String str, String str2, String str3) {
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, this.A06);
        graphQlQueryParamSetA0U.A06("app_id", str);
        graphQlQueryParamSetA0U.A06("context_token_id", str2);
        graphQlQueryParamSetA0U.A06("custom_params", str3);
        C84783ws c84783ws = new C84783ws(I71.class, null, "InstantGamesTournamentNTViewsQuery", null, "fbandroid", null, 1726764075, 0, 3908627032L, 3908627032L, false, true);
        AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
        AbstractC36438HSt.A1N(c84793wtA07);
        C85303yD c85303yDA03 = c1obA0f.A03(c84793wtA07);
        C273418w.A0J(this.A05, new KJI(this, interfaceC44330Kuq, 13), c85303yDA03);
    }
}
