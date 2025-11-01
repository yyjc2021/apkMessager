package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2m.invoicecreation.config.shared.P2mPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Icu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38950Icu extends N3y {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public SettableFuture A04;
    public P2pPaymentConfig A05;
    public P2pPaymentData A06;
    public ListenableFuture A07;

    @Override // p000X.N3y
    public ListenableFuture A0E(FbUserSession fbUserSession) {
        this.A04 = C18N.A0f();
        P2mPaymentConfig p2mPaymentConfig = (P2mPaymentConfig) this.A05.A09;
        InvoiceData invoiceData = this.A06.A02;
        Preconditions.checkNotNull(p2mPaymentConfig);
        Preconditions.checkNotNull(invoiceData);
        if (invoiceData.A08.equals("PAYMENT_REQUEST") || p2mPaymentConfig.A03) {
            this.A04.set(AnonymousClass001.A0K());
        } else {
            J3X j3x = (J3X) this.A01.get();
            String str = invoiceData.A0A;
            boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("id", str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I64.class, null, "MessengerP2mSellerPaymentCapabilityQuery", null, "fbandroid", null, 694285767, 0, 1969697924L, 1969697924L, false, zA0Q));
            C273418w.A0G(j3x.A01);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
            this.A07 = settableFutureA0T;
            C1E6.A0C(this.A02, new ED8(fbUserSession, this, 75), settableFutureA0T);
        }
        return this.A04;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A06 = p2pPaymentData;
        this.A05 = p2pPaymentConfig;
        this.A00 = context;
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A06 = p2pPaymentData;
    }
}
