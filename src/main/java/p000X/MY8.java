package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MY8 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    public final SettableFuture A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws JSONException {
        C24750yX.A0G(fbUserSession, 0);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("action_type", str2);
        jSONObjectA15.put("promise_id", str);
        jSONObjectA15.put("sdk_version", str3);
        if (str5 != null) {
            jSONObjectA15.put("game_id", str5);
        }
        if (str8 != null) {
            jSONObjectA15.put("environment_type", str8);
        }
        jSONObjectA15.put("context_token_id", str6);
        jSONObjectA15.put("game_session_id", str7);
        if (C273418w.A0D(this.A05) != null) {
            jSONObjectA15.put("user_id", ((User) C273418w.A0D(this.A05)).A17);
        }
        C273418w.A0G(this.A06);
        jSONObjectA15.put("should_use_armadillo_custom_update_e2ee", NPR.A06());
        jSONObjectA15.put("additional_payload", str4);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, this.A07);
        graphQlQueryParamSetA0U.A06("payload", jSONObjectA15.toString());
        C84783ws c84783ws = new C84783ws(C45772Ljr.class, null, "InstantGamesGenericActionQuery", null, "fbandroid", null, -1440802190, 0, 2127817257L, 2127817257L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C273418w.A0G(this.A04);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC36438HSt.A1N(c84793wtA07);
        return c1obA02.A06(c84793wtA07);
    }
}
