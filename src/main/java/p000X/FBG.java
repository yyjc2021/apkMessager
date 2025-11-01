package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class FBG extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        ImmutableMap immutableMap;
        String strA1A;
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null || (immutableMap = interstitialTriggerContext.A00) == null || (strA1A = AbstractC165607oQ.A1A(immutableMap, "target_user_id")) == null) {
            return false;
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A02);
        C32764FbA c32764FbA = (C32764FbA) C273418w.A0D(this.A01);
        String str = contextualFilter._value;
        C24750yX.A0H(fbUserSessionA04, 0, str);
        C28051Cd c28051CdA0K = C18O.A0K(((C29051Hk) C273418w.A0D(c32764FbA.A04)).A06(AbstractC28041Cc.A0B, "mib_inbox/thread_view_client_qp_filters/", false).A06("has_expected_friendship_status/").A06(strA1A).A06("/"), str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("id", strA1A);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31434EmZ.class, null, "MiBUserFriendshipStatusQuery", null, "fbandroid", null, -1220612124, 0, 637962211L, 637962211L, false, true));
        C273418w.A0G(c32764FbA.A02);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSessionA04, c84793wtA0F);
        C273418w.A0J(c32764FbA.A03, new EWl(c28051CdA0K, settableFutureA0T, c32764FbA, str, 1), settableFutureA0T);
        return C273418w.A0B(c32764FbA.A01).Ac7(c28051CdA0K, false);
    }
}
