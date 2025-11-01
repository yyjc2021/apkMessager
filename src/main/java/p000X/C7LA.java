package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.HashMap;

/* renamed from: X.7LA, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7LA extends AbstractC1518678r {
    public int A00;
    public C0X0 A01;
    public InterfaceC50419ORu A02;
    public ThreadSummary A03;
    public String A04;
    public String A05;

    public void A02(Context context, FbUserSession fbUserSession, EnumC113315Th enumC113315Th) {
        String str;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str2;
        MarketplaceThreadData marketplaceThreadData2;
        String str3;
        MarketplaceThreadData marketplaceThreadData3;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        C58462jc c58462jc = super.A01;
        ThreadSummary threadSummary = this.A03;
        if (threadSummary == null || c58462jc == null || (str = this.A05) == null) {
            return;
        }
        boolean zA00 = AbstractC157357Zr.A00(threadSummary, str);
        boolean zA01 = AbstractC157357Zr.A01(threadSummary, str);
        C58462jc c58462jcA0y = c58462jc.A0y();
        if ((zA00 || zA01) && c58462jcA0y != null) {
            if (!(this instanceof C6W3)) {
                C6W2 c6w2 = (C6W2) this;
                String str4 = (String) AbstractC93764aE.A0B(C0CW.A01.A00(((C7LA) c6w2).A03), 3).A00(new C187488rs(4)).A00;
                ((C135256Vv) c6w2.A04.get()).A03(C0RG.A0N, str4);
                C58462jc c58462jc2 = ((AbstractC1518678r) c6w2).A00;
                ThreadSummary threadSummary2 = ((C7LA) c6w2).A03;
                if (threadSummary2 == null || ((C7LA) c6w2).A01 == null || (marketplaceThreadData = threadSummary2.A0l) == null) {
                    return;
                }
                if (((c58462jc2 == null || !c58462jc2.getBooleanValue(-1146283270)) && marketplaceThreadData.A04 == null && ((C7LA) c6w2).A04 == null) || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || marketplaceThreadUserData.A08 == null) {
                    return;
                }
                C0M4 c0m4 = c6w2.A02;
                HRJ hrj = (HRJ) c0m4.get();
                ThreadSummary threadSummary3 = ((C7LA) c6w2).A03;
                hrj.D9v(((C7LA) c6w2).A01, fbUserSession, EnumC113335Tj.A0U, threadSummary3, enumC113315Th, threadSummary3.A0l.A00.A08);
                if (enumC113315Th != EnumC113315Th.A0E || str4 == null) {
                    return;
                }
                ((HRJ) c0m4.get()).A5R(new C35163Gld(context, fbUserSession, (C32884Fdy) c6w2.A03.get(), str4));
                return;
            }
            C6W3 c6w3 = (C6W3) this;
            if (C18N.A1X(C1CO.A08(), 36316469633559724L)) {
                LEM lem = (LEM) C272118f.A01(131715);
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("is_rate_seller", Boolean.toString(true));
                mapA0w.put("messenger_thread_key", AbstractC42030JuA.A05(((C7LA) c6w3).A03));
                mapA0w.put(AbstractC165597oP.A00(12), c6w3.A01 == C0RG.A01 ? "messenger_xma_rate_seller_button" : "messenger_banner_rate_seller_button");
                LEO leo = new LEO("com.bloks.www.commerce.crt.rate_user.async", mapA0w, false);
                C37792HxZ c37792HxZ = new C37792HxZ(c6w3);
                AbstractC93764aE.A13(fbUserSession, context, leo);
                LEM.A00(context, fbUserSession, c37792HxZ, lem, leo, C05A.A0E());
                return;
            }
            c6w3.A00 = enumC113315Th;
            C58462jc c58462jc3 = ((AbstractC1518678r) c6w3).A00;
            if (c58462jc3 == null || !c58462jc3.getBooleanValue(1493797969)) {
                C6W3.A00(fbUserSession, c6w3);
                return;
            }
            ThreadSummary threadSummary4 = ((C7LA) c6w3).A03;
            if (threadSummary4 == null || (marketplaceThreadData3 = threadSummary4.A0l) == null || (marketplaceThreadUserData2 = marketplaceThreadData3.A01) == null || (str2 = marketplaceThreadUserData2.A07) == null) {
                str2 = null;
            }
            C23061AwO c23061AwOA04 = ((C93784aG) c6w3.A04.get()).A04(context);
            c23061AwOA04.A0P(C18O.A0f(context, str2, 2132025201));
            c23061AwOA04.A05(2132025200);
            c23061AwOA04.A0D(new A6d(fbUserSession, c6w3, 1), 2132021635);
            c23061AwOA04.A0B(new A6d(fbUserSession, c6w3, 2), 2132021610);
            c23061AwOA04.A0K(false);
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
            dialogInterfaceC37358HogA0L.setCanceledOnTouchOutside(false);
            dialogInterfaceC37358HogA0L.show();
            ThreadSummary threadSummary5 = ((C7LA) c6w3).A03;
            if (threadSummary5 == null || (marketplaceThreadData2 = threadSummary5.A0l) == null || (str3 = marketplaceThreadData2.A05) == null) {
                return;
            }
            String str5 = c6w3.A01 == C0RG.A00 ? "MESSENGER_THREAD_VIEW" : "MESSENGER_RATE_SELLER_XMA";
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str3, "for_sale_item_id");
            C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
            C06T.A00(c06tA0Q, str5, "referral_surface");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "RATE_SELLER", "action");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            AbstractC1518678r.A02(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C7HS.class, "MarketplaceBuyerTransactionSurveyImpressionMutation", null, "input", "fbandroid", 168767696, 384, 377406363L, 377406363L, false, true));
        }
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        if (!(this instanceof C6W2)) {
            A02(context, fbUserSession, EnumC113315Th.A08);
            return;
        }
        C6W2 c6w2 = (C6W2) this;
        C0CW c0cwA00 = AbstractC93764aE.A0B(C0CW.A01.A00(((AbstractC1518678r) c6w2).A01), 2).A00(new C187488rs(3));
        Object obj = Boolean.FALSE;
        Object obj2 = c0cwA00.A00;
        if (obj2 != null) {
            obj = obj2;
        }
        if (!AnonymousClass001.A1U(obj)) {
            c6w2.A02(context, fbUserSession, EnumC113315Th.A08);
            return;
        }
        String strA04 = AbstractC42030JuA.A04(((C7LA) c6w2).A03);
        C23061AwO c23061AwOA04 = ((C93784aG) c6w2.A01.get()).A04(context);
        c23061AwOA04.A0P(C18O.A0f(context, strA04, 2132025210));
        c23061AwOA04.A05(2132025155);
        c23061AwOA04.A0D(new DialogInterfaceOnClickListenerC42082JvB(context, fbUserSession, c6w2, 1), 2132021635);
        c23061AwOA04.A0B(new DialogInterfaceOnClickListenerC42082JvB(context, fbUserSession, c6w2, 0), 2132021610);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
        dialogInterfaceC37358HogA0L.setCanceledOnTouchOutside(false);
        C6W2.A00(fbUserSession, c6w2, "IMPRESSION", null);
        dialogInterfaceC37358HogA0L.show();
    }
}
