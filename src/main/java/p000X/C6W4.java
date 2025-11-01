package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6W4 */
/* loaded from: classes4.dex */
public final class C6W4 extends AbstractC1518678r {
    public ThreadSummary A00;
    public InterfaceC76673fl A01;
    public final Context A04 = (Context) AbstractC272018e.A09(null, 66026);
    public final C135256Vv A03 = (C135256Vv) AbstractC272018e.A09(null, 69316);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 68401);

    public C6W4(C45U c45u) {
        this.A01 = c45u.BBz();
    }

    public static void A00(FbUserSession fbUserSession, C6W4 c6w4) {
        ThreadSummary threadSummary = c6w4.A00;
        if (threadSummary != null) {
            MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
            String str = marketplaceThreadData != null ? marketplaceThreadData.A05 : null;
            String strA0g = C18O.A0g(threadSummary.A0i);
            if (str == null || strA0g == null) {
                return;
            }
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, marketplaceThreadData.A00.A08, "buyer_id");
            C06T.A00(c06tA0Q, str, "for_sale_item_id");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, strA0g, "thread_id");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            AbstractC1518678r.A02(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C7HT.class, "MarketplaceC2CSendRatingRequestMutation", null, "input", "fbandroid", -922108311, 384, 3529948459L, 3529948459L, false, true));
        }
    }

    public static void A01(FbUserSession fbUserSession, C6W4 c6w4, String str, String str2, String str3) {
        MarketplaceThreadData marketplaceThreadData;
        String str4;
        ThreadSummary threadSummary = c6w4.A00;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (str4 = marketplaceThreadData.A05) == null) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str4, "for_sale_item_id");
        C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
        C06T.A00(c06tA0Q, "MESSENGER_THREAD_VIEW", "referral_surface");
        C06T.A00(c06tA0Q, "REQUEST_RATING", "action");
        C06T.A00(c06tA0Q, str, "buyer_id");
        C06T.A00(c06tA0Q, str2, "event");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str3, "response");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        AbstractC1518678r.A02(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C7HV.class, "MarketplaceC2CTransactionSellerCompactSurveyMutation", null, "input", "fbandroid", -203774764, 384, 3084288108L, 3084288108L, false, true));
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025208;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "REQUEST_BUYER_RATING";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        MarketplaceThreadData marketplaceThreadData;
        if (AbstractC42030JuA.A08(super.A00)) {
            A01(fbUserSession, this, null, "IMPRESSION", null);
            String strA04 = AbstractC42030JuA.A04(this.A00);
            C23061AwO c23061AwOA04 = ((C93784aG) this.A02.get()).A04(context);
            c23061AwOA04.A0P(C18O.A0f(context, strA04, 2132025210));
            c23061AwOA04.A05(2132025155);
            c23061AwOA04.A0D(new DialogInterfaceOnClickListenerC42080Jv9(fbUserSession, this, 0), 2132021635);
            c23061AwOA04.A0B(new DialogInterfaceOnClickListenerC42080Jv9(fbUserSession, this, 1), 2132021610);
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
            dialogInterfaceC37358HogA0L.setCanceledOnTouchOutside(false);
            dialogInterfaceC37358HogA0L.show();
        } else {
            A00(fbUserSession, this);
        }
        ThreadSummary threadSummary = this.A00;
        this.A03.A03(C0RG.A0G, (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null) ? null : marketplaceThreadData.A05);
    }
}
