package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6W3 */
/* loaded from: classes4.dex */
public final class C6W3 extends C7LA {
    public EnumC113315Th A00;
    public Integer A01;
    public InterfaceC76673fl A02;
    public final Context A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;

    public C6W3(C45U c45u) {
        ((C7LA) this).A00 = 2132025199;
        this.A05 = new C271918d((InterfaceC76673fl) null, 65696);
        this.A06 = new C271918d((InterfaceC76673fl) null, 69316);
        this.A03 = (Context) AbstractC272018e.A09(null, 66026);
        this.A01 = C0RG.A00;
        this.A02 = c45u.BBz();
        this.A04 = new C271918d((InterfaceC76673fl) null, 68401);
    }

    public static void A00(FbUserSession fbUserSession, C6W3 c6w3) {
        C0X0 c0x0;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        MarketplaceThreadData marketplaceThreadData2;
        EnumC113315Th enumC113315Th = c6w3.A00;
        ThreadSummary threadSummary = ((C7LA) c6w3).A03;
        String str = (threadSummary == null || (marketplaceThreadData2 = threadSummary.A0l) == null) ? null : marketplaceThreadData2.A05;
        if (c6w3.A01 == C0RG.A00) {
            ((C135256Vv) c6w3.A06.get()).A03(C0RG.A0Y, str);
        }
        C58462jc c58462jc = ((AbstractC1518678r) c6w3).A00;
        ThreadSummary threadSummary2 = ((C7LA) c6w3).A03;
        if (threadSummary2 == null || (c0x0 = ((C7LA) c6w3).A01) == null || c0x0.A1S() || (marketplaceThreadData = threadSummary2.A0l) == null) {
            return;
        }
        if (((c58462jc == null || !c58462jc.getBooleanValue(-1146283270)) && marketplaceThreadData.A04 == null && ((C7LA) c6w3).A04 == null) || (marketplaceThreadUserData = marketplaceThreadData.A01) == null || marketplaceThreadUserData.A08 == null) {
            return;
        }
        Integer num = c6w3.A01;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            enumC113315Th = EnumC113315Th.A0R;
        }
        HRJ hrj = (HRJ) c6w3.A05.get();
        ThreadSummary threadSummary3 = ((C7LA) c6w3).A03;
        String str2 = threadSummary3.A0l.A01.A08;
        EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0W;
        C0X0 c0x02 = ((C7LA) c6w3).A01;
        AbstractC93764aE.A13(fbUserSession, str2, enumC113315Th);
        C24750yX.A0G(c0x02, 5);
        ThreadKey threadKey = threadSummary3.A0i;
        C24750yX.A0C(threadKey);
        C135276Vx.A04(c0x02, fbUserSession, enumC113335Tj, (C135276Vx) hrj, threadKey, threadSummary3, enumC113315Th, num2, str2);
    }

    public static void A01(FbUserSession fbUserSession, C6W3 c6w3, String str) {
        MarketplaceThreadData marketplaceThreadData;
        String str2;
        ThreadSummary threadSummary = ((C7LA) c6w3).A03;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (str2 = marketplaceThreadData.A05) == null) {
            return;
        }
        String str3 = c6w3.A01 == C0RG.A00 ? "MESSENGER_THREAD_VIEW" : "MESSENGER_RATE_SELLER_XMA";
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "for_sale_item_id");
        C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
        C06T.A00(c06tA0Q, str, "response");
        C06T.A00(c06tA0Q, str3, "referral_surface");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "RATE_SELLER", "action");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        AbstractC1518678r.A02(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C30932EeL.class, "MarketplaceBuyerTransactionSurveyResponseMutation", null, "input", "fbandroid", 1667224908, 384, 54328281L, 54328281L, false, true));
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "RATE_SELLER";
    }
}
