package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Fdp */
/* loaded from: classes7.dex */
public final class C32876Fdp {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(FbUserSession fbUserSession, InterfaceC36277HMd interfaceC36277HMd, String str) {
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        C5LB c5lbA0d = ECH.A0d(this.A02);
        C273418w.A0G(this.A01);
        c5lbA0d.A04(new ED5(interfaceC36277HMd, 2), AbstractC119455kA.A00(C1O9.A02(fbUserSession).A06(C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30814EcR.class, null, "MessengerPageRTCEntrypointQuery", null, "fbandroid", null, 300596912, 0, 4213234129L, 4213234129L, false, true)).A0N))), "biz_rtc_entrypoint_setting_query");
    }
}
