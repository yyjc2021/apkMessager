package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function3;

/* loaded from: classes7.dex */
public final class HCG implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerGqlRepositoryImpl$loadMontageBuckets$1";
    public final /* synthetic */ GJB A00;
    public final /* synthetic */ Function3 A01;

    public HCG(GJB gjb, Function3 function3) {
        this.A00 = gjb;
        this.A01 = function3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GJB gjb = this.A00;
        String str = GJB.A09;
        BT0 bt0 = gjb.A04;
        if (bt0 == null || bt0.A01) {
            FbUserSession fbUserSession = gjb.A01;
            C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("unified_stories_buckets_after_cursor", bt0 != null ? bt0.A00 : null);
            C273418w.A0G(gjb.A03);
            graphQlQueryParamSetA0U.A05("buckets_first_page_size", Integer.valueOf(C18N.A08(AbstractC93734aB.A0o(fbUserSession, 0), 72623168217875736L)));
            C84783ws c84783ws = new C84783ws(C31142Ehk.class, null, "FetchStoryBucketsQuery", null, "fbandroid", null, 774593183, 0, 2979021947L, 2979021947L, false, true);
            AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
            C273418w.A0J(gjb.A02, ED8.A00(gjb, this.A01, 39), c1obA0M.A06(AbstractC22354AkF.A07(c84783ws)));
        }
    }
}
