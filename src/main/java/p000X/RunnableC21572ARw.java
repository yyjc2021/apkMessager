package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ARw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21572ARw implements Runnable {
    public static final String __redex_internal_original_name = "KidThreadBannerNotificationsManager$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ KidThreadBannerNotificationsManager A01;

    @NeverInline
    public RunnableC21572ARw(FbUserSession fbUserSession, KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager) {
        this.A01 = kidThreadBannerNotificationsManager;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = this.A01;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = KidThreadBannerNotificationsManager.A0C;
        User user = kidThreadBannerNotificationsManager.A02;
        if (user != null) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            String str = user.A17;
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("userid", str);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GC.class, null, "NeoApprovedConnectionRequestsQuery", null, "fbandroid", null, -743560936, 0, 219287918L, 219287918L, false, true));
            AbstractC93754aD.A1B(c84793wtA0F, false);
            AbstractC93734aB.A1N(c84793wtA0F, 244031776685455L);
            C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
            C187268rU c187268rU = new C187268rU(kidThreadBannerNotificationsManager, 5);
            C0M4 c0m4 = kidThreadBannerNotificationsManager.A0A;
            C1E6.A0C(c0m4, new C99F(kidThreadBannerNotificationsManager, 1), C2AA.A02(c187268rU, c85303yDA03, C18N.A14(c0m4)));
        }
    }
}
