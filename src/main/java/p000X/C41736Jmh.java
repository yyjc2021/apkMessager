package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Jmh */
/* loaded from: classes8.dex */
public final class C41736Jmh {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public final C0M4 A00 = AbstractC93744aC.A0F();

    static {
        C28051Cd c28051Cd = C1DM.A2T;
        A01 = C18N.A0S(c28051Cd, "business_suggested_reply_enabled");
        A02 = C18N.A0S(c28051Cd, "business_suggested_reply_snooze");
    }

    public void A00(FbUserSession fbUserSession, boolean z) {
        JLW jlw = (JLW) AbstractC272018e.A05(115324);
        JLV jlv = new JLV(this);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(z), AbstractC93724aA.A00(155));
        C06T.A00(c06tA0Q, str, "page_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "SUGGESTED_REPLY", "suggestion_type");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(I55.class, "SuggestedReplyIsEnabledConfigMutation", null, "input", "fbandroid", -768532229, 384, 4016169583L, 4016169583L, false, true));
        C5LB c5lbA0b = AbstractC36439HSu.A0b(jlw.A00);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lLA02, 367103207806489L);
        c5lbA0b.A04(new C30618EWk(1, jlw, jlv, z), AbstractC119455kA.A00(c1obA02.A04(c99824lLA02)), "snooze_suggested_reply_config_mutation");
    }

    public void A01(boolean z, long j) {
        C0M4 c0m4 = this.A00;
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.CkB(A02, j);
        c48cA0V.commit();
        C18N.A1I(C18P.A0V(c0m4), A01, z);
    }

    public boolean A02() {
        C0M4 c0m4 = this.A00;
        return C18N.A0Q(c0m4).Ac7(A01, false) && !AbstractC93754aD.A1S((System.currentTimeMillis() > C18O.A06(C18N.A0Q(c0m4), A02) ? 1 : (System.currentTimeMillis() == C18O.A06(C18N.A0Q(c0m4), A02) ? 0 : -1)));
    }
}
