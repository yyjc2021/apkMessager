package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjC implements CallerContextable {
    public static final String __redex_internal_original_name = "P2PPaymentTransactionUtil";
    public Context A00;

    public static final NjC A00(Object obj) {
        NjC njC = new NjC();
        njC.A00 = (Context) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return njC;
    }

    public static void A01(FbUserSession fbUserSession, String str) {
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "transaction_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        ((C1OB) C1C7.A04(fbUserSession, 16586)).A04(AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C45677LiI.class, "P2pPaymentTransactionGiftMarkAsOpen", null, "input", "fbandroid", -1133169887, 384, 4144749676L, 4144749676L, false, true)));
    }
}
