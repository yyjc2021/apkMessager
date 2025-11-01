package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.google.common.collect.ImmutableMap;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwp implements InterfaceC50519OWn {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public NMB A03;
    public C49746Nwi A04;
    public C46843MSl A05;
    public MZG A06;
    public AbstractC48678NGv A07;
    public InterfaceC12750aj A08;
    public InterfaceC12750aj A09;

    public static void A00(FbUserSession fbUserSession, Nwp nwp, PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData, String str, int i) {
        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = (PaymentMethodsPickerScreenFetcherParams) paymentMethodsPickerRunTimeData.A02;
        JSONObject jSONObject = paymentMethodsPickerScreenFetcherParams.A02;
        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams2 = new PaymentMethodsPickerScreenFetcherParams(paymentMethodsPickerScreenFetcherParams.A00, paymentMethodsPickerScreenFetcherParams.A01, jSONObject);
        PickerScreenConfig pickerScreenConfig = paymentMethodsPickerRunTimeData.A01;
        CoreClientData coreClientData = paymentMethodsPickerRunTimeData.A00;
        ImmutableMap immutableMap = paymentMethodsPickerRunTimeData.A03;
        PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData2 = new PaymentMethodsPickerRunTimeData();
        paymentMethodsPickerRunTimeData2.A01 = pickerScreenConfig;
        paymentMethodsPickerRunTimeData2.A02 = paymentMethodsPickerScreenFetcherParams2;
        paymentMethodsPickerRunTimeData2.A00 = coreClientData;
        paymentMethodsPickerRunTimeData2.A03 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        nwp.A04.DC6(paymentMethodsPickerRunTimeData2, new C49745Nwh(fbUserSession, nwp, paymentMethodsPickerRunTimeData, str, i));
    }

    @Override // p000X.InterfaceC50519OWn
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public void Bo0(Intent intent, FbUserSession fbUserSession, PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData, int i, int i2) {
        String stringExtra;
        C4AW c45185LWf;
        C5LB c5lbA0b;
        C2AH c2ahA0o;
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    if (i2 == -1) {
                        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = (PaymentMethodsPickerScreenFetcherParams) paymentMethodsPickerRunTimeData.A02;
                        ((AbstractC46957MYb) this.A08.get()).A01(new PaymentMethodsPickerScreenFetcherParams(paymentMethodsPickerScreenFetcherParams.A00, paymentMethodsPickerScreenFetcherParams.A01, paymentMethodsPickerScreenFetcherParams.A02), MLH.SELECT_PAYMENT_METHOD, paymentMethodsPickerRunTimeData, intent.getStringExtra("encoded_credential_id"));
                        return;
                    }
                    return;
                }
                if (i == 201 && i2 == -1 && intent != null) {
                    A02((PaymentMethod) intent.getParcelableExtra("selected_payment_method"));
                    return;
                }
                return;
            }
            if (i2 != -1) {
                return;
            }
            CallerContext callerContext = NjI.A01;
            String stringExtra2 = intent.getStringExtra("success_uri");
            if (AbstractC29281Ij.A0A(stringExtra2 == null ? null : C0C4.A04(stringExtra2).getQueryParameter("paypal_ba_id"))) {
                if (!AbstractC29281Ij.A0A(intent.getStringExtra("ba_token"))) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A09.get(), "actor_id");
                    C06T.A00(c06tA0Q, intent.getStringExtra("ba_token"), "ba_token");
                    PickerScreenCommonConfig pickerScreenCommonConfig = ((PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01).A00;
                    C06T.A00(c06tA0Q, pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData.sessionId, "session_id");
                    C06T.A00(c06tA0Q, pickerScreenCommonConfig.paymentItemType.toString(), "payment_type");
                    c45185LWf = new C45190LWk(5, fbUserSession, paymentMethodsPickerRunTimeData, this);
                    this.A06.A01();
                    c5lbA0b = AbstractC36439HSu.A0b(this.A01);
                    C46843MSl c46843MSl = this.A05;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45682LiO.class, "CompletePaypalLinkingMutation", null, "input", "fbandroid", -624879294, 384, 2847458358L, 2847458358L, false, true));
                    c46843MSl.A00.get();
                    c2ahA0o = ECI.A0o(c46843MSl.A01, new L7T(c46843MSl, 52), AbstractC44813L6s.A0T(fbUserSession, c99824lLA02));
                    str = "complete_paypal_linking_key";
                } else {
                    if (AbstractC29281Ij.A0A(intent.getStringExtra("jwt_token"))) {
                        this.A03.A04(PaymentsFlowStep.A06, ((PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01).A00.analyticsParams.paymentsLoggingSessionData, "payflows_fail");
                        return;
                    }
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    String stringExtra3 = intent.getStringExtra("jwt_token");
                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, stringExtra3, "paypal_jwt_token");
                    PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                    C06T.A00(c06tA0Q2, paymentMethodsPickerScreenConfig.A00.analyticsParams.paymentsLoggingSessionData.sessionId, "session_id");
                    C06T.A00(c06tA0Q2, paymentMethodsPickerScreenConfig.A03, "transfer_id");
                    c45185LWf = new C45185LWf(stringExtra3, this, 1);
                    c5lbA0b = AbstractC36439HSu.A0b(this.A01);
                    C46843MSl c46843MSl2 = this.A05;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U2, "input");
                    C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C45687LiT.class, "SweepPayPalPaymentTransferMutation", null, "input", "fbandroid", -431679103, 384, 3697610262L, 3697610262L, false, true));
                    c46843MSl2.A00.get();
                    c2ahA0o = ECI.A0o(c46843MSl2.A01, new L7T(c46843MSl2, 53), AbstractC44813L6s.A0T(fbUserSession, c99824lLA022));
                    str = "sweep_paypal_payment_transaction_key";
                }
                c5lbA0b.A03(c45185LWf, c2ahA0o, str);
                return;
            }
            String stringExtra4 = intent.getStringExtra("success_uri");
            stringExtra = stringExtra4 == null ? null : C0C4.A04(stringExtra4).getQueryParameter("paypal_ba_id");
        } else if (i2 != -1) {
            return;
        } else {
            stringExtra = intent.getStringExtra("encoded_credential_id");
        }
        A00(fbUserSession, this, paymentMethodsPickerRunTimeData, stringExtra, i);
    }

    public void A02(PaymentMethod paymentMethod) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("selected_payment_method", paymentMethod);
        AbstractC48678NGv.A00(AbstractC44812L6r.A0F(intentA03), this.A07);
    }

    @Override // p000X.InterfaceC50519OWn
    public void ABg(MZG mzg, AbstractC48678NGv abstractC48678NGv) {
        this.A07 = abstractC48678NGv;
        this.A04.A03 = mzg;
        this.A06 = mzg;
    }
}
