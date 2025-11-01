package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes7.dex */
public final class GK4 {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = C273518x.A00(99260);
    public final C273418w A02 = C273318u.A00(115117);

    public static final void A00(FbUserSession fbUserSession, GK4 gk4, boolean z) {
        if (C18N.A1X(C1CO.A08(), 36321610709354214L)) {
            C33988FzR c33988FzR = (C33988FzR) C273418w.A0D(gk4.A00);
            if (z) {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C273418w.A0G(c33988FzR.A00);
                graphQlQueryParamSetA0U.A06("page_id", String.valueOf(-1L));
                ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31443Emi.class, null, "AdsEventSharingSettingsExperimentExposureLoggingQuery", null, "fbandroid", null, 1746011847, 0, 2382344584L, 2382344584L, false, true)));
            }
            C273418w.A0G(c33988FzR.A00);
        }
    }

    public final void A01(FbUserSession fbUserSession) {
        if (C18N.A1X(C1CO.A08(), 36321610709419751L)) {
            return;
        }
        C273418w.A0G(this.A02);
        String strValueOf = String.valueOf(-1L);
        C48c c48cA0A = C273418w.A0A(this.A01);
        A00(fbUserSession, this, false);
        AbstractC22359AkK.A1Q(c48cA0A, C18O.A0K(AbstractC33642Ft3.A0R.A06("reported_outcomes_permissions_opt_in_decision_complete"), strValueOf));
    }
}
