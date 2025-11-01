package p000X;

import android.content.Intent;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.invoice.protocol.InvoiceConfigParams;
import com.facebook.payments.invoice.protocol.InvoiceConfigResult;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nu0 implements OYQ {
    public C49690Ntz A00;
    public LxB A01;
    public InvoiceConfigResult A02;
    public C47951Mr2 A03;
    public C5LB A04;

    public static void A00(Nu0 nu0) {
        InvoiceConfigResult invoiceConfigResult = nu0.A02;
        SimpleCartScreenConfig simpleCartScreenConfig = invoiceConfigResult.A01;
        if (simpleCartScreenConfig != null) {
            Iterator it = nu0.A00.A00.iterator();
            while (it.hasNext()) {
                ((OYP) it.next()).Bx2(simpleCartScreenConfig);
            }
        } else if (invoiceConfigResult.A00 != null) {
            C49690Ntz c49690Ntz = nu0.A00;
            Intent data = AbstractC93734aB.A0C().setData(nu0.A02.A00);
            Iterator it2 = c49690Ntz.A00.iterator();
            while (it2.hasNext()) {
                ((OYP) it2.next()).Clk(data);
            }
        }
    }

    @Override // p000X.OYQ
    public void A5d(OYP oyp) {
        this.A00.A5d(oyp);
    }

    @Override // p000X.OYQ
    public void ATp(PaymentsCartParams paymentsCartParams, String str) {
        LWn lWnA00 = LWn.A00(this, 14);
        C5LB c5lb = this.A04;
        C47951Mr2 c47951Mr2 = this.A03;
        SY0 sy0A00 = paymentsCartParams.A03.A00();
        ViewerContext viewerContext = c47951Mr2.A01;
        Preconditions.checkArgument(viewerContext.mIsPageContext);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, sy0A00.toString(), "client");
        C06T.A00(c06tA0Q, viewerContext.mUserId, "seller_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "text");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "query_params");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C45664Lhy.class, null, "PaymentsInvoiceItemSearchQuery", null, "fbandroid", null, -1905792338, 0, 1733575497L, 1733575497L, false, true));
        c84793wtA0F.A0C(3600L);
        c84793wtA0F.A0B(3600L);
        c84793wtA0F.A00 = viewerContext;
        C1OB c1obA02 = C1O9.A02(C18O.A0C().A06(viewerContext));
        AbstractC93734aB.A1N(c84793wtA0F, 515262072463507L);
        c5lb.A03(lWnA00, L7T.A00(c1obA02.A06(c84793wtA0F), c47951Mr2, 22), str);
    }

    @Override // p000X.OYQ
    public boolean BRC() {
        return this.A04.A07();
    }

    @Override // p000X.OYQ
    public void CoS(OYP oyp) {
        this.A00.CoS(oyp);
    }

    @Override // p000X.OYQ
    public void DBw(PaymentsCartParams paymentsCartParams) {
        if (this.A02 != null) {
            A00(this);
            return;
        }
        C5LB c5lb = this.A04;
        if (c5lb.A09("fetch_config_task_key")) {
            return;
        }
        LWn lWnA00 = LWn.A00(this, 13);
        long j = paymentsCartParams.A01.A00;
        SY0 sy0A00 = paymentsCartParams.A03.A00();
        C2N6.A07(sy0A00, "paymentModulesClient");
        InvoiceConfigParams invoiceConfigParams = new InvoiceConfigParams();
        invoiceConfigParams.A00 = j;
        C2N6.A07(sy0A00, "paymentModulesClient");
        invoiceConfigParams.A01 = sy0A00;
        invoiceConfigParams.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5lb.A03(lWnA00, this.A01.A00(invoiceConfigParams), "fetch_config_task_key");
    }
}
