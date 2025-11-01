package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.GDt */
/* loaded from: classes7.dex */
public final class C34231GDt {
    public final C273418w A02 = AbstractC165607oQ.A0K();
    public final C273418w A00 = ECF.A0a();
    public final C273418w A01 = C273518x.A00(16426);

    public final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "thread_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        SettableFuture settableFutureA0a = ECJ.A0a(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31292EkC.class, "MarketplaceSendCallingRequestXMA", null, null, "fbandroid", -914508623, 0, 495291077L, 495291077L, false, true)), fbUserSession);
        C273418w.A0J(this.A00, new H8E(str, 0), settableFutureA0a);
    }

    public final void A01(FbUserSession fbUserSession, String str, Function0 function0, Function0 function02, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null) {
            function02.invoke();
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("id", str);
        SettableFuture settableFutureA0a = ECJ.A0a(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31291EkB.class, null, "GetMarketplaceConversation", null, "fbandroid", null, -1641745534, 0, 713544796L, 713544796L, false, true)), fbUserSession);
        long jA0B = C18N.A0B(C1CO.A03(), 72624993577535217L);
        ListenableFuture listenableFutureA08 = C1E6.A08(settableFutureA0a, AbstractC93754aD.A0z(this.A01), TimeUnit.MILLISECONDS, jA0B);
        C273418w.A0J(this.A02, new C35937H8b(fbUserSession, this, str, function0, function02, jA0B, z), listenableFutureA08);
    }

    public final void A02(FbUserSession fbUserSession, boolean z, String str) {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "marketplace_conversation_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z), "has_buyer_allowed_calling");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
        SettableFuture settableFutureA0a = ECJ.A0a(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31293EkD.class, "SetBuyerCallingSettingPermittedMarketplaceConversation", null, "data", "fbandroid", -1203520586, 384, 2070518831L, 2070518831L, false, true)), fbUserSession);
        C273418w.A0J(this.A00, new H8A(8), settableFutureA0a);
    }

    public final void A03(FbUserSession fbUserSession, boolean z, String str) {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "marketplace_conversation_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z), "has_seller_allowed_calling");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
        SettableFuture settableFutureA0a = ECJ.A0a(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31294EkE.class, "SetSellerCallingSettingPermittedMarketplaceConversation", null, "data", "fbandroid", -1985842458, 384, 2981502505L, 2981502505L, false, true)), fbUserSession);
        C273418w.A0J(this.A00, new H8A(9), settableFutureA0a);
    }
}
