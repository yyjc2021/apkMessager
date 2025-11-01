package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.JZu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40965JZu {
    public Activity A00;
    public String A01;
    public String A02;
    public boolean A03;
    public final Context A04;
    public final C0M4 A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C37342HoG A0C;
    public final FbUserSession A0D;

    public C40965JZu(FbUserSession fbUserSession, C37342HoG c37342HoG) {
        this.A0D = fbUserSession;
        this.A0C = c37342HoG;
        Context contextA0B = AbstractC93734aB.A0B(c37342HoG);
        this.A07 = C273318u.A01(contextA0B, 114841);
        this.A06 = AbstractC93734aB.A0W();
        this.A08 = AbstractC165607oQ.A0J();
        this.A09 = AbstractC165607oQ.A0O();
        this.A0B = C273518x.A00(81950);
        this.A0A = C273518x.A00(132785);
        this.A04 = contextA0B;
        this.A05 = C27791Ba.A00(contextA0B, 115310);
    }

    public final void A00() {
        boolean z = this.A03;
        C41708JmD c41708JmD = (C41708JmD) this.A05.get();
        boolean zA00 = C41708JmD.A00(c41708JmD);
        if (z) {
            if (zA00) {
                C273418w.A0C(c41708JmD.A00).markerPoint(57544077, "ShareDialogCloseAfterRenderedState");
            }
        } else if (zA00) {
            C273418w.A0C(c41708JmD.A00).markerEnd(57544077, (short) 4);
        }
        Activity activity = this.A00;
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            AbstractC22359AkK.A1A(this.A0C, inputMethodManager);
        }
        C273418w.A0G(this.A07);
        C41880Jr0.A01(this.A0C, new C42633KFc(this, 0));
    }

    public final void A01() {
        Context context = this.A04;
        AbstractC93754aD.A13(context);
        String str = this.A02;
        if (str != null && str.length() != 0) {
            ((N1m) C28231Dh.A01(context, 132816)).A01(this.A02, AbstractC44809L6o.A00(275), "USER_INPUT");
            this.A02 = null;
        }
        A00();
    }

    public final void A02(FbUserSession fbUserSession, AbstractC40275J7u abstractC40275J7u, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) throws JSONException {
        SettableFuture settableFutureA06;
        C4LW c4lwA01;
        this.A02 = str;
        C273418w.A07(this.A06).A06(new RunnableC42952KSe(this));
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (str6 != null) {
            try {
                jSONObjectA15.put("pollID", str6);
            } catch (JSONException unused) {
                C0NH c0nhA06 = C273418w.A06(this.A09);
                String strA00 = AbstractC22351AkC.A00(25);
                c0nhA06.DBI(strA00, "failed to create custom post data for nt custom share.");
                ((C40864JVq) AbstractC272018e.A05(115307)).A00(strA00, "failed to create custom post data", null);
            }
        }
        jSONObjectA15.put(AbstractC44809L6o.A00(384), this.A01);
        jSONObjectA15.put("promiseID", str);
        jSONObjectA15.put("shouldSwitchContext", z);
        jSONObjectA15.put("shareDestinations", str7);
        jSONObjectA15.put("text", str4);
        C273418w.A0G(this.A0A);
        jSONObjectA15.put("e2eeEnabled", NPR.A06());
        if (!C18N.A1X(C273418w.A09(this.A0A), 36311088086452914L) || str2 == null) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0F(str2);
            C24750yX.A0G(str2, 0);
            graphQlQueryParamSetA0U.A06("app_id", str2);
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, this.A0B);
            graphQlQueryParamSetA0U.A06("image_data", str3);
            graphQlQueryParamSetA0U.A06("custom_post_data", jSONObjectA15.toString());
            graphQlQueryParamSetA0U.A06("payload", str5);
            C84783ws c84783ws = new C84783ws(C38078I6t.class, null, "InstantGamesCustomShareNTViewQuery", null, "fbandroid", null, 1559565381, 0, 3373484583L, 3373484583L, false, true);
            AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
            C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
            AbstractC93754aD.A1B(c84793wtA07, false);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA07, 216762292783668L);
            settableFutureA06 = c1obA02.A06(c84793wtA07);
            c4lwA01 = KJX.A01(this, 19);
        } else {
            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U2.A06("app_id", str2);
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U2, this.A0B);
            graphQlQueryParamSetA0U2.A06("image_data", str3);
            graphQlQueryParamSetA0U2.A06("custom_post_data", jSONObjectA15.toString());
            graphQlQueryParamSetA0U2.A06("payload", str5);
            C84783ws c84783ws2 = new C84783ws(C38076I6r.class, null, "InstantGamesCustomShareBloksViewQuery", null, "fbandroid", null, 1744256913, 0, 3229299918L, 3229299918L, false, true);
            AbstractC36441HSw.A0b(graphQlQueryParamSetA0U2, c84783ws2);
            C84793wt c84793wtA072 = AbstractC22354AkF.A07(c84783ws2);
            AbstractC93754aD.A1B(c84793wtA072, false);
            C1OB c1obA022 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA072, 216762292783668L);
            settableFutureA06 = c1obA022.A06(c84793wtA072);
            c4lwA01 = new HXI(7, abstractC40275J7u, this, fbUserSession);
        }
        C273418w.A0J(this.A08, c4lwA01, settableFutureA06);
    }
}
