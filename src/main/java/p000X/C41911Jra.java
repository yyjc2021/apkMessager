package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jra */
/* loaded from: classes8.dex */
public final class C41911Jra {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public NH0 A05;
    public J6Y A06;
    public Map A07;
    public JSONObject A08;
    public J6Y A09;

    public static void A00(C56332fO c56332fO, C41911Jra c41911Jra, String str, String str2, Throwable th) {
        if (C0JZ.A00(c56332fO)) {
            NH0 nh0 = c41911Jra.A05;
            C48215Mw4 c48215Mw4 = nh0.A09;
            Boolean boolA0K = AnonymousClass001.A0K();
            c56332fO.A0A("client_enable_e2ee", boolA0K);
            c56332fO.A0C("custom_update_event", str);
            c56332fO.A0C("game_id", c48215Mw4 == null ? null : c48215Mw4.A0f);
            c56332fO.A0A("is_e2ee", boolA0K);
            c56332fO.A0C("media_type", "IMAGE");
            c56332fO.A0C("session_id", nh0.A0K);
            AbstractC36441HSw.A0T(EnumC40051IzR.CUSTOM_UPDATE, c56332fO, th);
        }
        ((NP2) c41911Jra.A04.get()).A0L("armadillo_custom_update_error", str2, th);
    }

    public static void A01(FbUserSession fbUserSession, C41911Jra c41911Jra, J6Y j6y) {
        c41911Jra.A02.get();
        c41911Jra.A03.get();
        C41721JmR.A00(fbUserSession, j6y, "CUSTOM_UPDATE", NPR.A06());
    }

    private void A02(FbUserSession fbUserSession, J6Y j6y) {
        this.A09 = j6y;
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "games_custom_updates"), 63);
        this.A03.get();
        if (!NPR.A06()) {
            A01(fbUserSession, this, j6y);
            return;
        }
        String str = j6y.A01;
        if (str != null) {
            C41721JmR c41721JmR = (C41721JmR) this.A02.get();
            C40794JSq c40794JSq = new C40794JSq(c56332fO, fbUserSession, this, j6y);
            C24750yX.A0G(fbUserSession, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("context_token_id", str);
            C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38072I6n.class, null, "InstantGamesArmadilloCutoverStatusQuery", null, "fbandroid", null, 48423187, 0, 1214961720L, 1214961720L, false, true));
            AbstractC36438HSt.A1N(c84793wtA0F);
            c41721JmR.A01.A04(new RunnableC43070KWs(c40794JSq, c41721JmR, c1obA0f.A06(c84793wtA0F)));
        }
    }

    public void A03(FbUserSession fbUserSession) {
        J6Y j6y = this.A06;
        if (j6y != null) {
            A02(fbUserSession, j6y);
        }
        this.A06 = null;
    }

    public void A04(FbUserSession fbUserSession, JSONObject jSONObject) throws JSONException {
        NP2 np2;
        String str;
        String strA0Z;
        String str2;
        try {
            String lowerCase = jSONObject.getString("action").toLowerCase(Locale.US);
            if (lowerCase.hashCode() == -1349088399 && lowerCase.equals("custom")) {
                try {
                    NH0 nh0 = this.A05;
                    QuicksilverIntentExtras quicksilverIntentExtras = nh0.A0A;
                    if (quicksilverIntentExtras == null || (str2 = quicksilverIntentExtras.A0L) == null) {
                        str2 = "BASIC";
                    }
                    C48215Mw4 c48215Mw4 = nh0.A09;
                    String str3 = nh0.A0G;
                    String str4 = c48215Mw4 == null ? null : c48215Mw4.A0f;
                    String string = jSONObject.getString("text");
                    String string2 = jSONObject.getString("image");
                    String strOptString = jSONObject.optString("cta");
                    String strOptString2 = jSONObject.optString("data");
                    String strOptString3 = jSONObject.optString("extra");
                    Integer numA00 = JF8.A00(jSONObject.optString("strategy"));
                    String str5 = nh0.A0K;
                    String strOptString4 = jSONObject.optString("notificationText");
                    J6Y j6y = new J6Y();
                    j6y.A01 = str3;
                    j6y.A05 = str4;
                    j6y.A0B = string;
                    j6y.A06 = string2;
                    j6y.A02 = strOptString;
                    j6y.A03 = strOptString2;
                    j6y.A04 = strOptString3;
                    j6y.A0A = str5;
                    j6y.A08 = strOptString4;
                    j6y.A00 = numA00;
                    j6y.A07 = null;
                    j6y.A09 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (numA00 == C0RG.A01) {
                        this.A06 = j6y;
                        return;
                    }
                    if (numA00 == C0RG.A0C) {
                        this.A06 = null;
                    }
                    A02(fbUserSession, j6y);
                    return;
                } catch (JSONException unused) {
                    np2 = (NP2) this.A04.get();
                    str = "update_decode_error";
                    strA0Z = "Invalid JSON content provided for custom update.";
                }
            } else {
                np2 = (NP2) this.A04.get();
                str = "invalid_update_type";
                strA0Z = AbstractC10760Rg.A0Z("Invalid game update type specified: ", lowerCase);
            }
            np2.A0J(str, strA0Z);
        } catch (JSONException unused2) {
            ((NP2) this.A04.get()).A0J("update_decode_error", "Invalid JSON content provided to game update.");
        }
    }

    public void A05(String str) {
        JSONObject jSONObjectA18;
        if (str != null) {
            try {
                jSONObjectA18 = C18N.A18(str);
            } catch (JSONException unused) {
                ((NP2) this.A04.get()).A0J("client_preview_render_error", "Invalid JSON content provided to preview data.");
            }
        } else {
            jSONObjectA18 = null;
        }
        this.A08 = jSONObjectA18;
    }
}
