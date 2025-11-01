package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KF4 implements InterfaceC50841OfB {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6K(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        ThreadKey threadKey;
        ListenableFuture listenableFutureA04;
        Function function;
        C0M4 c0m4;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, context, p2pPaymentData, p2pPaymentConfig);
        if (p2pPaymentConfig.A09 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InvoiceData invoiceData = p2pPaymentData.A02;
        if (invoiceData == null) {
            C273418w.A06(this.A01).DBR("MessengerP2mInvoiceFlowLifecycleController", "No invoice data found");
            threadKey = null;
        } else {
            threadKey = invoiceData.A01;
        }
        if (threadKey == null) {
            C273418w.A06(this.A01).DBR("MessengerP2mInvoiceFlowLifecycleController", "No thread key set");
            return null;
        }
        InvoiceData invoiceData2 = p2pPaymentData.A02;
        if (invoiceData2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (invoiceData2.A06 == null) {
            C273418w.A06(this.A01).DBR("MessengerP2mInvoiceFlowLifecycleController", "No entry point set");
        }
        C32721Fa6 c32721Fa6 = (C32721Fa6) AbstractC272018e.A07(context, 98841);
        InvoiceData invoiceData3 = p2pPaymentData.A02;
        C24750yX.A0K(invoiceData3, "null cannot be cast to non-null type com.facebook.payments.invoice.creation.v2.model.InvoiceData");
        ThreadKey threadKey2 = invoiceData3.A01;
        if (threadKey2 == null) {
            C273418w.A06(c32721Fa6.A01).DBR("MessengerP2mBuyerInitiatedPaymentUtil", "No thread key found");
            return null;
        }
        C24750yX.A0C(invoiceData3.A0A);
        if (ThreadKey.A0q(threadKey2)) {
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            CurrencyAmount currencyAmountA00 = p2pPaymentData.A00();
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, currencyAmountA00.A01.toString(), "amount");
            C06T.A00(c06tA0Q, currencyAmountA00.A00, "currency");
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(81);
            AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, AbstractC93724aA.A00(13));
            c58472jeA0H.A0A("title", context.getString(2132030270));
            c58472jeA0H.A0A("quantity", ConstantsKt.CAMERA_ID_BACK);
            c58472jeA0H.A0A("type", "CUSTOMIZED");
            EZI ezi = new EZI(52);
            ezi.A0A("invoice_type", "BUYER_REQUEST");
            ezi.A0B("items", ImmutableList.m411of((Object) c58472jeA0H));
            ezi.A07("is_buyer_initialized", true);
            ezi.A0A("notes", p2pPaymentData.A0B);
            ezi.A0A("client", AbstractC165597oP.A00(366));
            ezi.A0A("seller_id", String.valueOf(threadKey2.A02));
            ezi.A0A(AbstractC93724aA.A00(308), String.valueOf(threadKey2.A05));
            J4X j4x = (J4X) C273418w.A0D(c32721Fa6.A02);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(I69.class, "PageCommerceInvoiceCreationMutation", null, "input", "fbandroid", -411852218, 192, 578275771L, 578275771L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 545759736138515L);
            listenableFutureA04 = c1obA02.A04(c99824lLA02);
            function = KJ5.A00;
            c0m4 = j4x.A01;
        } else {
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(80);
            CurrencyAmount currencyAmountA002 = p2pPaymentData.A00();
            c58472jeA0H2.A0A("amount", currencyAmountA002.A01.toString());
            c58472jeA0H2.A0A("currency", currencyAmountA002.A00);
            C06T c06tA0H = ECI.A0H(GraphQlCallInput.A02, c58472jeA0H2, AbstractC93724aA.A00(13));
            C06T.A00(c06tA0H, C18O.A0g(threadKey2), AbstractC93724aA.A00(172));
            C06T.A00(c06tA0H, "BUYER_REQUEST", AbstractC165597oP.A00(198));
            C06T.A00(c06tA0H, String.valueOf(invoiceData3.A06), "entrypoint");
            String str = p2pPaymentData.A0B;
            if (str != null) {
                C06T.A00(c06tA0H, str, "invoice_notes");
            }
            J4Y j4y = (J4Y) C273418w.A0D(c32721Fa6.A03);
            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0H, graphQlQueryParamSetA0U2, "input");
            C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(I6A.class, "ProfileCommerceInvoiceCreationMutation", null, "input", "fbandroid", -1776259979, 384, 2335528995L, 2335528995L, false, true));
            C1OB c1obA022 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA022, 545759736138515L);
            listenableFutureA04 = c1obA022.A04(c99824lLA022);
            function = C35914H7e.A00;
            c0m4 = j4y.A01;
        }
        return C2AA.A01(new KJ7((Function1) C43837Km9.A00, 6), ECI.A0o(c0m4, function, listenableFutureA04));
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6L(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        ThreadKey threadKey;
        AbstractC93754aD.A1K(fbUserSession, p2pPaymentData);
        C40772JRr c40772JRr = (C40772JRr) C273418w.A0D(this.A02);
        InvoiceData invoiceData = p2pPaymentData.A02;
        if (invoiceData == null || (threadKey = invoiceData.A01) == null) {
            C18N.A0I(c40772JRr.A00).DBR("P2mPaymentConfigBuilder", "No invoice data or thread key found");
            return C1FJ.A01;
        }
        J3X j3x = (J3X) c40772JRr.A01.get();
        String strA0g = C18O.A0g(threadKey);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("id", strA0g);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I67.class, null, "MessengerP2mThreadDataQuery", null, "fbandroid", null, -71929531, 0, 4269305066L, 4269305066L, false, true));
        C273418w.A0G(j3x.A01);
        return C2AA.A01(new KJ7(c40772JRr, 5), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
    }

    @Override // p000X.OUG
    public void D12(N2Z n2z) {
    }
}
