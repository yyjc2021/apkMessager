package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.locale.Country;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.payments.p2p.service.model.cards.SetPrimaryCardParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.transactions.DeclinePaymentParams;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjN implements CallerContextable {
    public static final C28051Cd A0H = AbstractC28041Cc.A0B.A06("fetch_clean_config/");
    public static final String __redex_internal_original_name = "PaymentProtocolUtil";
    public ListenableFuture A00;
    public ListenableFuture A01;
    public ListenableFuture A02;
    public ListenableFuture A04;
    public ListenableFuture A05;
    public String A06;
    public String A07;
    public final BlueServiceOperationFactory A09;
    public final Executor A0E;
    public final C1CI A0F;
    public final HashMap A0G = AnonymousClass001.A0w();
    public String A03 = null;
    public final C0M4 A0B = AbstractC44811L6q.A0C();
    public final C0M4 A0A = C271818c.A00(65736);
    public final C0M4 A0D = AbstractC93744aC.A0I(132100);
    public final C0M4 A0C = AbstractC93744aC.A0F();
    public final Context A08 = FbInjector.A00();

    public NjN() {
        BlueServiceOperationFactory blueServiceOperationFactoryA09 = AbstractC44811L6q.A09();
        C1CI c1ci = (C1CI) C272118f.A01(16424);
        Executor executorA17 = ECH.A17();
        this.A09 = blueServiceOperationFactoryA09;
        this.A0F = c1ci;
        this.A0E = executorA17;
    }

    public static Country A00(GraphQLResult graphQLResult) {
        Object obj;
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null) {
            return null;
        }
        C45877Llh c45877Llh = (C45877Llh) obj;
        if (c45877Llh.A0w() == null || AbstractC44811L6q.A0L(c45877Llh) == null || AbstractC44812L6r.A0k(c45877Llh) == null || AbstractC44812L6r.A0k(c45877Llh).A0t(1481071862) == null) {
            return null;
        }
        return Country.A00(null, AbstractC44812L6r.A0k(c45877Llh).A0t(1481071862));
    }

    public static C1EZ A01(Bundle bundle, FbUserSession fbUserSession, NjN njN, String str) {
        return AbstractC44810L6p.A0E(C1EO.A01(bundle, fbUserSession, CallerContext.A06(NjN.class), njN.A09, str, 0, 9159054));
    }

    public static C45672LiD A02(GraphQLResult graphQLResult) {
        Object obj;
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null) {
            return null;
        }
        C45877Llh c45877Llh = (C45877Llh) obj;
        if (c45877Llh.A0w() == null || AbstractC44811L6q.A0L(c45877Llh) == null || AbstractC44812L6r.A0k(c45877Llh) == null || AbstractC44812L6r.A0k(c45877Llh).A0L(1162421364, Li4.class, 1342081050) == null) {
            return null;
        }
        return (C45672LiD) AbstractC165607oQ.A0H(C18N.A0J(AbstractC44812L6r.A0k(c45877Llh), Li4.class, 1162421364, 1342081050), C45672LiD.class, 1156650721, 1006746700);
    }

    public static ListenableFuture A03(FbUserSession fbUserSession, NjN njN, String str, String str2) {
        if (AbstractC85763z2.A02(njN.A04) && str2 != null && str2.equals(njN.A06) && str.equals(njN.A07)) {
            return njN.A04;
        }
        if (AbstractC85763z2.A02(njN.A04)) {
            njN.A04.cancel(true);
        }
        njN.A07 = str;
        njN.A06 = str2;
        C64352vo c64352voA00 = C64352vo.A00(94);
        c64352voA00.A08("recipient_id", str);
        c64352voA00.A08("payment_method_credential_id", str2);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        c84793wtA00.A0C(120L);
        c84793wtA00.A0B(120L);
        C85303yD c85303yDA0A = ECG.A0A(fbUserSession, c84793wtA00);
        njN.A04 = c85303yDA0A;
        return c85303yDA0A;
    }

    public C47g A04(FbUserSession fbUserSession, String str, String str2) {
        Bundle bundleA0G = C18N.A0G();
        SetPrimaryCardParams setPrimaryCardParams = new SetPrimaryCardParams();
        setPrimaryCardParams.A00 = str;
        setPrimaryCardParams.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("setPrimaryCardParams", setPrimaryCardParams);
        return A01(bundleA0G, fbUserSession, this, C18M.A00(2117));
    }

    public C1EZ A05(Context context, FbUserSession fbUserSession, String str, String str2, String str3) {
        Bundle bundleA0G = C18N.A0G();
        DeclinePaymentParams declinePaymentParams = new DeclinePaymentParams();
        declinePaymentParams.A01 = str;
        declinePaymentParams.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("declinePaymentParams", declinePaymentParams);
        return AbstractC44810L6p.A0E(C1EO.A01(bundleA0G, fbUserSession, AbstractC93744aC.A0C(this), this.A09, "decline_payment", 0, 575183436).A05(new C34820Gfu(context, str3)));
    }

    public C2AH A06(FbUserSession fbUserSession, MFS mfs) {
        FetchPaymentRequestsParams fetchPaymentRequestsParams = new FetchPaymentRequestsParams();
        fetchPaymentRequestsParams.A00 = mfs;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("FetchPaymentRequestsParams", fetchPaymentRequestsParams);
        return L7T.A00(A01(bundleA07, fbUserSession, this, C18M.A00(1314)), this, 41);
    }

    public ListenableFuture A07(FbUserSession fbUserSession, String str) {
        if (!AbstractC85763z2.A02(this.A05)) {
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A03("log_exposure_for_qe");
            graphQlQueryParamSetA0U.A06("campaign_entrypoint", str);
            C0M4 c0m4 = this.A0C;
            C48c c48cA0V = C18P.A0V(c0m4);
            C28051Cd c28051Cd = A0H;
            C18N.A1I(c48cA0V, c28051Cd, false);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45877Llh.class, null, "P2pPaymentConfigQuery", null, "fbandroid", null, 2098310970, 0, 2404697532L, 2404697532L, false, true));
            c84793wtA0F.A0C(86400L);
            if (!C18N.A0Q(c0m4).Ac7(c28051Cd, false)) {
                c84793wtA0F.A0B(86400L);
            }
            C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
            this.A05 = c85303yDA03;
            C1E6.A0D(L9u.A00(fbUserSession, this, 32), c85303yDA03);
        }
        return this.A05;
    }
}
