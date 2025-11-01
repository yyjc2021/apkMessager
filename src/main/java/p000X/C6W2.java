package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6W2 */
/* loaded from: classes4.dex */
public final class C6W2 extends C7LA {
    public InterfaceC76673fl A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final Context A05;

    public C6W2(C45U c45u) {
        ((C7LA) this).A00 = 2132025198;
        this.A03 = new C271918d((InterfaceC76673fl) null, 100093);
        this.A02 = new C271918d((InterfaceC76673fl) null, 65696);
        this.A04 = new C271918d((InterfaceC76673fl) null, 69316);
        this.A05 = (Context) AbstractC272018e.A09(null, 66026);
        this.A00 = c45u.BBz();
        this.A01 = new C271918d((InterfaceC76673fl) null, 68401);
    }

    public static void A00(FbUserSession fbUserSession, C6W2 c6w2, String str, String str2) {
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str3;
        ThreadSummary threadSummary = ((C7LA) c6w2).A03;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || (str3 = marketplaceThreadData.A05) == null) {
            return;
        }
        String str4 = marketplaceThreadUserData.A08;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "RATE_BUYER", "action");
        C06T.A00(c06tA0Q, str, "event");
        C06T.A00(c06tA0Q, str3, "for_sale_item_id");
        C06T.A00(c06tA0Q, str4, "buyer_id");
        C06T.A00(c06tA0Q, str2, "response");
        C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "MESSENGER_THREAD_VIEW", "referral_surface");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        AbstractC1518678r.A02(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C7HV.class, "MarketplaceC2CTransactionSellerCompactSurveyMutation", null, "input", "fbandroid", -203774764, 384, 3084288108L, 3084288108L, false, true));
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "RATE_BUYER";
    }
}
