package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.payments.CanMakePaymentJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.NhK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49137NhK implements OW3 {
    public C1Ae A00;
    public C57135SgK A01;

    @Override // p000X.OW3
    public String Auo() {
        return "canMakePayment";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        CanMakePaymentJSBridgeCall canMakePaymentJSBridgeCall = (CanMakePaymentJSBridgeCall) businessExtensionJSBridgeCall;
        C24750yX.A0H(canMakePaymentJSBridgeCall, 0, fbUserSession);
        String str = (String) canMakePaymentJSBridgeCall.A03("JS_BRIDGE_PAGE_ID");
        if (str == null || str.length() == 0) {
            AbstractC47182Mdp.A00(canMakePaymentJSBridgeCall, false);
            return;
        }
        C57135SgK c57135SgK = this.A01;
        C47925Mqa c47925Mqa = new C47925Mqa(fbUserSession, canMakePaymentJSBridgeCall);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45619Lh6.class, null, "MessengerExtensionPaymentQuery", null, "fbandroid", null, -1314497607, 0, 3394914268L, 3394914268L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        AbstractC93734aB.A1N(c84793wtA0F, 606440390061697L);
        C1E6.A0D(new C45184LWe(c57135SgK, c47925Mqa, 4), c1obA02.A03(c84793wtA0F));
    }
}
