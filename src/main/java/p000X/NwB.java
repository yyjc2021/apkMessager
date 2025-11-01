package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.model.AdditionalFields;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.PaymentOption;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NwB implements InterfaceC50842OfC {
    public Context A00;
    public C5RA A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public N2J A07;
    public NMB A08;
    public LaZ A09;
    public C45245Lab A0A;
    public C46842MSk A0B;
    public AbstractC48678NGv A0C;
    public AnonymousClass469 A0D;

    public static void A00(FbUserSession fbUserSession, CardFormAnalyticsParams cardFormAnalyticsParams, NwB nwB, String str, String str2) {
        nwB.A08.A04(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_success");
        if (nwB.A0C != null) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("encoded_credential_id", str);
            ((C47815Moi) C1C7.A03(nwB.A06, fbUserSession, 132005)).A00.put(str, str2);
            nwB.A0C.A05(new C47959MrA(AbstractC44812L6r.A0F(intentA03), C0RG.A00));
        }
    }

    public static void A01(GraphQlCallInput graphQlCallInput, C48200Mvp c48200Mvp, int i) {
        if (i != 0) {
            String str = c48200Mvp.A06;
            if (AbstractC29281Ij.A0A(str)) {
                return;
            }
            String str2 = c48200Mvp.A04;
            if (AbstractC29281Ij.A0A(str2)) {
                return;
            }
            String str3 = c48200Mvp.A05;
            if (AbstractC29281Ij.A0A(str3)) {
                return;
            }
            graphQlCallInput.A0A("street1", str);
            graphQlCallInput.A0A(ServerW3CShippingAddressConstants.CITY, str2);
            graphQlCallInput.A0A("state", str3);
        }
    }

    private void A02(CardFormParams cardFormParams) {
        NMB nmb = this.A08;
        CardFormAnalyticsParams cardFormAnalyticsParams = cardFormParams.AeC().cardFormAnalyticsParams;
        nmb.A04(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_api_init");
    }

    public void A03(CardFormAnalyticsParams cardFormAnalyticsParams, Throwable th) {
        this.A08.A05(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, th);
        if (AbstractC059703u.A01(C79183m8.class, th) != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("extra_failure", th);
            this.A0C.A05(new C47959MrA(bundleA0G, C0RG.A0u));
        }
    }

    public void A04(CardFormParams cardFormParams) {
        C46842MSk c46842MSk = this.A0B;
        CardFormCommonParams cardFormCommonParamsAeC = cardFormParams.AeC();
        CardFormStyle cardFormStyle = cardFormCommonParamsAeC.cardFormStyle;
        ImmutableMap immutableMap = c46842MSk.A02;
        if (!immutableMap.containsKey(cardFormStyle)) {
            cardFormStyle = CardFormStyle.SIMPLE;
        }
        String strAjR = ((OUN) ((MVB) immutableMap.get(cardFormStyle)).A00.get()).AjR();
        if (TextUtils.isEmpty(strAjR)) {
            return;
        }
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(this.A05);
        if (C45059LNc.A00 == null) {
            synchronized (C45059LNc.class) {
                if (C45059LNc.A00 == null) {
                    C45059LNc.A00 = new C45059LNc(c35291fiA09);
                }
            }
        }
        C45059LNc c45059LNc = C45059LNc.A00;
        String str = cardFormCommonParamsAeC.cardFormAnalyticsParams.A00;
        C45073LNq c45073LNq = new C45073LNq(strAjR);
        c45073LNq.A0E("pigeon_reserved_keyword_module", str);
        c45059LNc.A03(c45073LNq);
    }

    public void A05(CardFormParams cardFormParams, Throwable th) {
        C18N.A0I(this.A03).softReport("SimpleCardFormMutator", "Attempted to delete a fbpaymentcard, but received a response with an error", th);
        CardFormAnalyticsParams cardFormAnalyticsParams = cardFormParams.AeC().cardFormAnalyticsParams;
        this.A08.A05(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, th);
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture CXW(FbUserSession fbUserSession, C48200Mvp c48200Mvp, CardFormParams cardFormParams) {
        ListenableFuture listenableFutureA00;
        CardFormParams cardFormParams2;
        int i;
        String strA01;
        AdditionalFields additionalFields;
        CardFormCommonParams cardFormCommonParamsAeC = cardFormParams.AeC();
        if (cardFormCommonParamsAeC.fbPaymentCard == null) {
            String str = cardFormCommonParamsAeC.cardFormAnalyticsParams.paymentsLoggingSessionData.sessionId;
            String string = cardFormCommonParamsAeC.paymentItemType.toString();
            ((MXO) this.A02.get()).A00(str).A02(string);
            EZI ezi = new EZI(0);
            String strValueOf = String.valueOf(c48200Mvp.A01);
            C24750yX.A0G(strValueOf, 0);
            String strA0Z = AbstractC10760Rg.A0Z("20", strValueOf);
            String str2 = c48200Mvp.A08;
            Preconditions.checkNotNull(str2);
            Country country = c48200Mvp.A02;
            Preconditions.checkNotNull(country);
            String str3 = c48200Mvp.A07;
            Preconditions.checkNotNull(str3);
            String str4 = c48200Mvp.A0A;
            Preconditions.checkNotNull(str4);
            C24750yX.A0G(str2, 0);
            String strA15 = AbstractC44812L6r.A15(str2, "\\s+");
            String strA05 = strA15.length() < 6 ? null : C24750yX.A05(strA15, 0, 6);
            String strA152 = AbstractC44812L6r.A15(str2, "\\s+");
            int length = strA152.length();
            String strA18 = length < 4 ? null : AbstractC93734aB.A18(strA152, length - 4);
            String strA153 = AbstractC44812L6r.A15(str2, "\\s+");
            Preconditions.checkNotNull(strA05);
            Preconditions.checkNotNull(strA18);
            Preconditions.checkNotNull(strA153);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
            c58472jeA0H.A0A("sensitive_string_value", strA153);
            ezi.A06(c58472jeA0H, "credit_card_number");
            ezi.A0A("expiry_month", String.valueOf(c48200Mvp.A00));
            ezi.A0A("expiry_year", strA0Z);
            ezi.A0A("logging_id", str);
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
            c58472jeA0H2.A0A("sensitive_string_value", strA18);
            ezi.A06(c58472jeA0H2, "credit_card_last_4");
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(97);
            c58472jeA0H3.A0A("sensitive_string_value", strA05);
            ezi.A06(c58472jeA0H3, "credit_card_first_6");
            C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(97);
            c58472jeA0H4.A0A("sensitive_string_value", str4);
            ezi.A06(c58472jeA0H4, "csc");
            AbstractC44813L6s.A11(ezi, string);
            String str5 = c48200Mvp.A09;
            if (!TextUtils.isEmpty(str5)) {
                ezi.A0A("cardholder_name", str5);
            }
            NewCreditCardOption newCreditCardOption = cardFormCommonParamsAeC.newCreditCardOption;
            C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(18);
            if (newCreditCardOption == null || (additionalFields = newCreditCardOption.A01) == null) {
                strA01 = LocaleMember.A01(country);
            } else {
                if (additionalFields.A00(country, VerifyField.ZIP)) {
                    c58472jeA0H5.A0A(ServerW3CShippingAddressConstants.POSTAL_CODE, str3);
                }
                A01(c58472jeA0H5, c48200Mvp, newCreditCardOption.A01.A00(country, VerifyField.ADDRESS) ? 1 : 0);
                strA01 = LocaleMember.A01(country);
            }
            c58472jeA0H5.A0A("country_code", strA01);
            ezi.A06(c58472jeA0H5, "billing_address");
            ((Lag) this.A09).A00 = AbstractC47330MgI.A00();
            listenableFutureA00 = L7R.A00(this.A0D, ezi, this, 25);
            cardFormParams2 = cardFormParams;
            A02(cardFormParams2);
            i = 6;
        } else {
            EZI ezi2 = new EZI(66);
            String str6 = c48200Mvp.A08;
            Preconditions.checkNotNull(str6);
            Country country2 = c48200Mvp.A02;
            Preconditions.checkNotNull(country2);
            String str7 = c48200Mvp.A07;
            Preconditions.checkNotNull(str7);
            String str8 = c48200Mvp.A0A;
            Preconditions.checkNotNull(str8);
            String strValueOf2 = String.valueOf(c48200Mvp.A01);
            C24750yX.A0G(strValueOf2, 0);
            String strA0Z2 = AbstractC10760Rg.A0Z("20", strValueOf2);
            C24750yX.A0G(str6, 0);
            String strA154 = AbstractC44812L6r.A15(str6, "\\s+");
            int length2 = strA154.length();
            String strA182 = length2 < 4 ? null : AbstractC93734aB.A18(strA154, length2 - 4);
            String strA155 = AbstractC44812L6r.A15(str6, "\\s+");
            Preconditions.checkNotNull(strA182);
            Preconditions.checkNotNull(strA155);
            CardFormCommonParams cardFormCommonParamsAeC2 = cardFormParams.AeC();
            FbPaymentCard fbPaymentCard = cardFormCommonParamsAeC2.fbPaymentCard;
            C58472je c58472jeA0H6 = AbstractC22352AkD.A0H(18);
            c58472jeA0H6.A0A("country_code", LocaleMember.A01(country2));
            if (!AbstractC29281Ij.A0A(str7)) {
                c58472jeA0H6.A0A(ServerW3CShippingAddressConstants.POSTAL_CODE, str7);
            }
            if (fbPaymentCard != null) {
                A01(c58472jeA0H6, c48200Mvp, fbPaymentCard.BN0().contains(VerifyField.ADDRESS) ? 1 : 0);
            }
            ezi2.A0A("credit_card_id", fbPaymentCard.getId());
            ezi2.A0A("expiry_month", String.valueOf(c48200Mvp.A00));
            ezi2.A0A("expiry_year", strA0Z2);
            ezi2.A0A("logging_id", cardFormCommonParamsAeC2.cardFormAnalyticsParams.paymentsLoggingSessionData.sessionId);
            ezi2.A06(c58472jeA0H6, "billing_address");
            C58472je c58472jeA0H7 = AbstractC22352AkD.A0H(97);
            c58472jeA0H7.A0A("sensitive_string_value", str8);
            ezi2.A06(c58472jeA0H7, "csc");
            AbstractC44813L6s.A11(ezi2, cardFormCommonParamsAeC2.paymentItemType.toString());
            String str9 = c48200Mvp.A09;
            if (!TextUtils.isEmpty(str9)) {
                ezi2.A0A("cardholder_name", str9);
            }
            ((Lag) this.A0A).A00 = AbstractC47330MgI.A00();
            listenableFutureA00 = L7R.A00(this.A0D, ezi2, this, 26);
            cardFormParams2 = cardFormParams;
            A02(cardFormParams2);
            i = 7;
        }
        C1E6.A0C(this.A04, new C45193LWo(i, cardFormParams2, c48200Mvp, fbUserSession, this), listenableFutureA00);
        return listenableFutureA00;
    }

    @Override // p000X.InterfaceC50842OfC
    public ListenableFuture Ch6(CardFormParams cardFormParams, C47959MrA c47959MrA) {
        Bundle bundle = c47959MrA.A00;
        if (!"action_delete_payment_card".equals(bundle.getString("extra_mutation", null))) {
            return AbstractC76803hP.A0E(true);
        }
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
        A04(cardFormParams);
        PaymentOption paymentOption = (PaymentOption) bundle.getParcelable("extra_fb_payment_card");
        Preconditions.checkNotNull(paymentOption);
        C45421Lde c45421Lde = new C45421Lde();
        EZI ezi = new EZI(16);
        AbstractC44813L6s.A11(ezi, cardFormParams.AeC().paymentItemType.toString());
        ezi.A0A("credit_card_id", paymentOption.getId());
        c45421Lde.A02(ezi, "data");
        ListenableFuture listenableFutureA0T = AbstractC44813L6s.A0T(fbUserSessionA0N, new C99824lL(c45421Lde));
        A02(cardFormParams);
        C1E6.A0C(this.A04, new C45193LWo(5, paymentOption, cardFormParams, fbUserSessionA0N, this), listenableFutureA0T);
        return listenableFutureA0T;
    }

    @Override // p000X.OUO
    public final void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A0C = abstractC48678NGv;
    }
}
