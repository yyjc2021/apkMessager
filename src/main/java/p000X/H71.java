package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController;

/* loaded from: classes7.dex */
public final class H71 implements InterfaceC60105U8f {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ZeroBalanceResultForPreFetchRecommendationsController A01;
    public final /* synthetic */ String A02;

    public H71(FbUserSession fbUserSession, ZeroBalanceResultForPreFetchRecommendationsController zeroBalanceResultForPreFetchRecommendationsController, String str) {
        this.A01 = zeroBalanceResultForPreFetchRecommendationsController;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC60105U8f
    public void CQN(C57261Sjt c57261Sjt, boolean z) {
        if (c57261Sjt != null) {
            String str = c57261Sjt.A02;
            if (str.isEmpty()) {
                return;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("encrypted_subno", str);
            graphQlQueryParamSetA0U.A06("trigger", this.A02);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31620Epj.class, null, "PrefetchRecommendationsQuery", null, "fbandroid", null, 536573525, 0, 2209818982L, 2209818982L, false, true));
            ED5 ed5 = new ED5(this, 13);
            ((C95214d3) this.A01.A00.get()).A08(this.A00, new C49368Nms(this, ed5, 2), new C30363EJv(ed5, this, 3), c84793wtA0F);
        }
    }
}
