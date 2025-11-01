package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Fdk */
/* loaded from: classes7.dex */
public final class C32872Fdk {
    public Context A00;
    public C1Ae A01;

    public final C2AH A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        return C2AA.A01(ECW.A01(HLF.A00, 70), AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31540EoR.class, null, "BizDefinitionQuery", null, "fbandroid", null, -1473030148, 0, 1240034272L, 1240034272L, false, true)))));
    }
}
