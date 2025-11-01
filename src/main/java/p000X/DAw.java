package p000X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.tee.data.TEEMessageForRequest;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* loaded from: classes6.dex */
public final class DAw {
    public final long A00;
    public final Application A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C40933JYn A04;
    public final String A05;
    public final C2AU A06;

    public DAw(Application application, FbUserSession fbUserSession, C2AU c2au, String str, long j) {
        C24750yX.A0G(c2au, 3);
        this.A01 = application;
        this.A02 = fbUserSession;
        this.A06 = c2au;
        this.A05 = str;
        this.A00 = j;
        this.A03 = AbstractC22354AkF.A0Q();
        this.A04 = JHM.A00(fbUserSession, new MetaAILoggingParams(EnumC40066Izg.AI_SUMMARY_SHEET, null, str, null, null, C140686i6.A01(j), null, null, null, null, null));
    }

    public static final C58472je A00() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(138);
        AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(GraphQlCallInput.A02, 100, "max_messages"), c58472jeA0H, "limit_clause");
        c58472jeA0H.A0A("surface_type", "MESSENGER");
        c58472jeA0H.A0A("usecase_name", "UNREAD_MESSAGES");
        return c58472jeA0H;
    }

    public static final C58472je A01(TEEMessageForRequest tEEMessageForRequest) {
        String strAMf = C6BA.A00.AMf(tEEMessageForRequest.A03);
        C24750yX.A0C(strAMf);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(129);
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
        c58472jeA0H2.A0A("sensitive_string_value", strAMf);
        c58472jeA0H.A06(c58472jeA0H2, "body");
        C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(97);
        c58472jeA0H3.A0A("sensitive_string_value", tEEMessageForRequest.A01);
        c58472jeA0H.A06(c58472jeA0H3, "sender_full_name");
        C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(97);
        String str = tEEMessageForRequest.A02;
        if (str == null) {
            str = "";
        }
        c58472jeA0H4.A0A("sensitive_string_value", str);
        c58472jeA0H.A06(c58472jeA0H4, "sender_short_name");
        c58472jeA0H.A0A("timestamp_ms", String.valueOf(tEEMessageForRequest.A00 * 1000));
        return c58472jeA0H;
    }

    public static final C58472je A02(Double d) {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(139);
        c58472jeA0H.A0A("clause_type", "RANGE_OF_TIMESTAMP_MS");
        AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(GraphQlCallInput.A02, d, "start_timestamp_ms"), c58472jeA0H, "range_of_timestamp_ms");
        return c58472jeA0H;
    }

    public static final JGU A03(JGU jgu) {
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0N;
        HT4 ht4A0J2;
        if (!(jgu instanceof C25860CHg)) {
            if (jgu instanceof C39433Iox) {
                return jgu;
            }
            throw C18N.A16();
        }
        HT4 ht42 = (HT4) JGU.A01(jgu);
        C25876CHw c25876CHwA00 = null;
        if (ht42 != null && (ht4A0J = C18N.A0J(ht42, C23831BNk.class, -2102734868, 1958105245)) != null && (ht4 = (HT4) AbstractC12100Xa.A0W(AbstractC22354AkF.A0q(ht4A0J, C23830BNj.class, -1697759110))) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4, C23829BNi.class, -422517439)) != null && (ht4A0J2 = C18N.A0J(ht4A0N, C23828BNh.class, -340323263, -382226223)) != null) {
            HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, C23827BNg.class, 1313030311, 1928437806, 1475574445);
            if (ht4A0O != null) {
                String strA0t = ht4A0O.A0t(-1857640538);
                if (strA0t != null) {
                    String strA0t2 = ht4A0O.A0t(1847552473);
                    return new C25860CHg(new BTO(strA0t2 != null ? AbstractC18180ln.A0g(strA0t2) : null, strA0t, ht4A0O.A0t(762863301)));
                }
            }
            HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C23826BNf.class, -1846203315, 751331622, 1342503139);
            if (ht4A0O2 != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("code: ");
                c25876CHwA00 = C25876CHw.A00(ht4A0O2, AbstractC22363AkO.A0i(ht4A0O2, C23825BNe.class, -1944349990), sbA0k);
            }
        }
        return new C39433Iox(c25876CHwA00);
    }

    public static C0G7 A04(InterfaceC89604Fx interfaceC89604Fx, DAw dAw) {
        C1OB c1obA02 = C1O9.A02(dAw.A02);
        C24750yX.A0C(c1obA02);
        return AbstractC41827JoK.A02(c1obA02, interfaceC89604Fx);
    }

    public static void A05(AnonymousClass067 anonymousClass067, GraphQlCallInput graphQlCallInput, ThreadKey threadKey, Object obj) {
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, obj, "thread_id");
        C06T.A00(c06tA02, threadKey.A1L() ? "GROUP" : threadKey.A1H() ? "COMMUNITY_GROUP" : "ONE_TO_ONE", "thread_type");
        graphQlCallInput.A03().A0I(c06tA02, "from_clause");
    }

    public final void A06(InterfaceC30061E6y interfaceC30061E6y, String str, String str2, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "response_id");
        C06T.A00(c06tA0Q, Boolean.valueOf(z), "is_bad_feedback");
        C06T.A00(c06tA0Q, str2, "bad_feedback_reason");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23844BNx.class, "GenAIThreadSummaryTriggerFrxMutation", null, null, "fbandroid", -2116466328, 0, 2159489045L, 2159489045L, false, true));
        C1O9.A02(this.A02).ASc(new C28014DIl(interfaceC30061E6y, 24), new C28018DIp(interfaceC30061E6y, 24), c99824lLA02, C4aJ.A00);
    }
}
