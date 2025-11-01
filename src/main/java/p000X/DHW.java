package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public final class DHW implements CallerContextable {
    public static final String __redex_internal_original_name = "GQLProfileContextHelper";
    public final C27227Cqw A03;
    public final ExecutorService A04;
    public final C273418w A00 = C273318u.A00(147739);
    public final C26353Cc5 A05 = (C26353Cc5) AbstractC272018e.A05(82779);
    public final C273418w A01 = C273518x.A00(67028);
    public final C273418w A02 = C273518x.A00(16469);

    public DHW() {
        ExecutorService executorService = (ExecutorService) C272118f.A01(16422);
        C27227Cqw c27227Cqw = (C27227Cqw) AbstractC272018e.A05(82780);
        this.A04 = executorService;
        this.A03 = c27227Cqw;
    }

    public final SettableFuture A00(FbUserSession fbUserSession, String str) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("profile_id", str);
        graphQlQueryParamSetA0U.A06("render_location", "messenger");
        C273418w.A0G(this.A02);
        graphQlQueryParamSetA0U.A06(C18M.A00(43), Locale.getDefault().toString());
        graphQlQueryParamSetA0U.A05("num_mutual_friends", AbstractC165607oQ.A11());
        ImmutableList immutableListM421of = ImmutableList.m421of("friends", AbstractC44809L6o.A00(472), "account_age", "work", "education", AbstractC93724aA.A00(1086), "group_admin_of_common_group", "messenger_only_country", "account_recency", "different_from_fb_friend", "sunstone_matched_for_thread");
        C24750yX.A0C(immutableListM421of);
        graphQlQueryParamSetA0U.A07("specific_item_types", immutableListM421of);
        c1i7.A01 = new RunnableC28851Dho(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23518BBj.class, null, "ProfileContextQuery", null, "fbandroid", null, 1303052871, 0, 4082213618L, 4082213618L, false, true)), this, settableFutureA0f);
        c1i7.A03("ProfileContextQuery");
        c1i7.A03 = C18M.A00(286);
        ((C1IT) C273418w.A0D(this.A01)).A03(c1i7.A01(), "None");
        return settableFutureA0f;
    }
}
