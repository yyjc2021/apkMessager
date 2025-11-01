package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.JmR */
/* loaded from: classes8.dex */
public final class C41721JmR {
    public Context A00;
    public C1CI A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public NH0 A05;

    public static final void A00(FbUserSession fbUserSession, J6Y j6y, String str, boolean z) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String str3 = j6y.A05;
        if (str3 == null || (str2 = j6y.A0B) == null) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, j6y.A01, "context_token_id");
        C06T.A00(c06tA0Q, str3, "game_id");
        C06T.A00(c06tA0Q, j6y.A02, "cta");
        C06T.A00(c06tA0Q, str2, "text");
        C06T.A00(c06tA0Q, j6y.A06, "image");
        C06T.A00(c06tA0Q, j6y.A03, "data");
        C06T.A00(c06tA0Q, j6y.A04, "extra");
        C06T.A00(c06tA0Q, j6y.A0A, "session_id");
        C06T.A00(c06tA0Q, Boolean.valueOf(z), "client_enable_e2ee");
        C06T.A00(c06tA0Q, j6y.A07, "additional_message_text");
        C06T.A00(c06tA0Q, str, "update_trigger");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, j6y.A09, "play_style");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38067I6i.class, "InstantGameCustomUpdateMutation", null, "input", "fbandroid", -228588794, 192, 738531636L, 738531636L, false, true));
        AbstractC36438HSt.A1N(c99824lLA02);
        c1obA0f.A04(c99824lLA02);
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2) {
        boolean zA1Z = AbstractC22357AkI.A1Z(str2);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "link_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, AbstractC93724aA.A00(196));
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(I72.class, "XFBGamingUpdatePlayLinkImageMutation", null, "input", "fbandroid", 1385661768, 128, 1243516661L, 1243516661L, false, zA1Z));
        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
        AbstractC36438HSt.A1N(c99824lLA02);
        c1obA0f.A06(c99824lLA02);
    }

    public final void A02() {
        String str;
        C48215Mw4 c48215Mw4 = this.A05.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null || str.length() == 0) {
            throw AnonymousClass001.A0P("No game information or game id found");
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "app_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "android_v0", AbstractC44809L6o.A00(390));
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38069I6k.class, "InstantGamePlayedMutation", null, "input", "fbandroid", 2086810192, 384, 3625647870L, 3625647870L, false, true));
        C1OB c1ob = (C1OB) AbstractC29061Hl.A06(AbstractC93754aD.A0M(this.A00), 16586);
        AbstractC36438HSt.A1N(c99824lLA02);
        c1ob.A04(c99824lLA02);
    }

    public final void A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        NH0 nh0 = this.A05;
        N36 n36 = nh0.A0B;
        J3Y j3y = (J3Y) C273418w.A0D(this.A04);
        String str = (n36 == null || MJ1.THREAD != n36.A00()) ? null : n36.A00;
        C48215Mw4 c48215Mw4 = nh0.A09;
        String str2 = c48215Mw4 != null ? c48215Mw4.A0f : null;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "CLICKED", "status_type");
        if (str2 != null && str2.length() != 0) {
            C06T.A00(c06tA0Q, str2, "game_id");
        }
        if (str != null && str.length() != 0) {
            C06T.A00(c06tA0Q, str, C18M.A00(247));
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, false, "dismiss_suggestions_for_you_section");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(I6H.class, "InstantGameClearBadgeMutation", null, "input", "fbandroid", 842182345, 384, 918058060L, 918058060L, false, true));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC36438HSt.A1N(c99824lLA02);
        C273418w.A0J(j3y.A01, new H8A(13), c1obA02.A04(c99824lLA02));
    }
}
