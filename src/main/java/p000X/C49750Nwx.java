package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.chromecustomtabs.CustomTabMainActivity;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.NewPayPalOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.simplescreen.PaymentsSimpleScreenActivity;
import com.facebook.payments.simplescreen.model.PayPalConsentScreenExtraData;
import com.facebook.payments.simplescreen.model.PaymentsSimpleScreenParams;
import com.facebook.payments.webview.PaymentsWebViewActivity;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwx */
/* loaded from: classes9.dex */
public final class C49750Nwx implements OUS {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public NjI A03;

    public Intent A00(NewPayPalOption newPayPalOption, PickerScreenCommonConfig pickerScreenCommonConfig) {
        if (AbstractC47329MgH.A00(C18N.A0v(C1CO.A08(), 36873462473818173L)).contains(pickerScreenCommonConfig.paymentItemType.toString())) {
            Context context = this.A00;
            String str = newPayPalOption.A01;
            Intent intentA0E = C18N.A0E(context, CustomTabMainActivity.class);
            intentA0E.putExtra("extra_url", str);
            return intentA0E;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Boolean boolA0K = AnonymousClass001.A0K();
        Boolean bool = Boolean.FALSE;
        NjI njI = this.A03;
        String str2 = newPayPalOption.A01;
        String str3 = njI.A00.equals(C02P.A0Q) ? "fb-messenger://" : C33651cP.A1C;
        C2N6.A07(str2, "redirectUrl");
        String strA00 = AbstractC93724aA.A00(1476);
        String strA0Z = AbstractC10760Rg.A0Z(str3, strA00);
        C2N6.A07(strA0Z, "failureDismissUrl");
        String strA0Z2 = AbstractC10760Rg.A0Z(str3, strA00);
        C2N6.A07(strA0Z2, "successDismissUrl");
        PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = new PaymentsWebViewOnlinePaymentParams(null, strA0Z, "", str2, strA0Z2, false);
        HashSet hashSetA0e = AbstractC93764aE.A0e("paymentsWebViewOnlinePaymentParams", hashSetA0x, hashSetA0x);
        PaymentsLoggingSessionData paymentsLoggingSessionData = pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData;
        HashSet hashSetA0p = AbstractC44815L6u.A0p(paymentsLoggingSessionData, "paymentsLoggingSessionData", hashSetA0e);
        PaymentItemType paymentItemType = pickerScreenCommonConfig.paymentItemType;
        HashSet hashSetA0p2 = AbstractC44815L6u.A0p(paymentItemType, "paymentItemType", hashSetA0p);
        String str4 = newPayPalOption.A02;
        C2N6.A07(str4, "titleBarTitle");
        PaymentsWebViewParams paymentsWebViewParams = new PaymentsWebViewParams(paymentsLoggingSessionData, paymentItemType, paymentsWebViewOnlinePaymentParams, boolA0K, bool, str4, hashSetA0p2);
        Intent intentA0E2 = C18N.A0E(this.A00, PaymentsWebViewActivity.class);
        intentA0E2.putExtra("payments_webview_params", paymentsWebViewParams);
        return intentA0E2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(NewPaymentOption newPaymentOption, PaymentMethodsInfo paymentMethodsInfo, PickerScreenCommonConfig pickerScreenCommonConfig, ImmutableList.Builder builder) {
        NxK nxK;
        ML8 ml8A01 = newPaymentOption.A01();
        int iOrdinal = ml8A01.ordinal();
        if (iOrdinal == 3) {
            NewCreditCardOption newCreditCardOption = (NewCreditCardOption) newPaymentOption;
            PaymentsDecoratorParams paymentsDecoratorParams = pickerScreenCommonConfig.styleParams.paymentsDecoratorParams;
            PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParams.paymentsTitleBarStyle;
            PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
            String str = paymentsDecoratorParams.paymentsTitleBarButtonText;
            Optional optional = paymentsDecoratorParams.A00;
            boolean z = paymentsDecoratorParams.isFullScreenModal;
            String str2 = paymentsDecoratorParams.paymentsPayBarButtonText;
            String str3 = str2 != null ? str2 : null;
            PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
            PaymentsDecoratorParams paymentsDecoratorParams2 = new PaymentsDecoratorParams(paymentsDecoratorAnimation, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str3, str, z);
            new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
            CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(paymentsDecoratorParams2, null, newCreditCardOption.mTitle, false, false, false, false, false);
            CardFormStyle cardFormStyle = CardFormStyle.SIMPLE;
            PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A03;
            PickerScreenAnalyticsParams pickerScreenAnalyticsParams = pickerScreenCommonConfig.analyticsParams;
            CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(paymentsFlowStep, pickerScreenAnalyticsParams.paymentsLoggingSessionData, pickerScreenAnalyticsParams.trigger);
            PaymentItemType paymentItemType = pickerScreenCommonConfig.paymentItemType;
            new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
            Parcelable.Creator creator = Country.CREATOR;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Country country = paymentMethodsInfo.A00;
            if (country == null) {
                country = Country.A01;
            }
            CardFormCommonParams cardFormCommonParams = new CardFormCommonParams(country, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, null, newCreditCardOption, false, false, false);
            Context context = this.A00;
            Preconditions.checkNotNull(context);
            Intent intentA0E = C18N.A0E(context, CardFormActivity.class);
            intentA0E.putExtra("card_form_params", cardFormCommonParams);
            ImmutableList<FbPaymentCardType> immutableList = newCreditCardOption.mAvailableFbPaymentCardTypes;
            String str4 = newCreditCardOption.mTitle;
            NxK nxK2 = new NxK();
            nxK2.A01 = intentA0E;
            nxK2.A02 = immutableList;
            nxK2.A00 = 1;
            nxK2.A03 = str4;
            nxK = nxK2;
        } else {
            if (iOrdinal != 6) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Type ");
                sbA0k.append(ml8A01);
                throw AnonymousClass001.A0M(" is not to add a Payment method", sbA0k);
            }
            NewPayPalOption newPayPalOption = (NewPayPalOption) newPaymentOption;
            Intent intentA00 = A00(newPayPalOption, pickerScreenCommonConfig);
            String str5 = newPayPalOption.A02;
            PaymentItemType paymentItemType2 = pickerScreenCommonConfig.paymentItemType;
            PaymentsLoggingSessionData paymentsLoggingSessionData = pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData;
            NxL nxL = new NxL();
            nxL.A01 = intentA00;
            nxL.A04 = str5;
            nxL.A03 = paymentItemType2;
            nxL.A02 = paymentsLoggingSessionData;
            nxL.A00 = 2;
            nxK = nxL;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) nxK);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData, MLH mlh, ImmutableList.Builder builder) {
        PaymentMethodsInfo paymentMethodsInfo;
        ImmutableList immutableList;
        PickerScreenCommonConfig pickerScreenCommonConfig;
        Object obj;
        ImmutableList immutableListA02;
        C4GG it;
        Object nxO;
        Object obj2;
        switch (mlh) {
            case COUNTRY_SELECTOR:
                PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = (PaymentMethodsPickerScreenFetcherParams) paymentMethodsPickerRunTimeData.A02;
                Country country = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00.A00;
                NxG nxG = new NxG();
                nxG.A01 = paymentMethodsPickerScreenFetcherParams;
                nxG.A00 = country;
                obj2 = nxG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nxO = obj2;
                builder.add(nxO);
                return;
            case SELECT_PAYMENT_METHOD:
                paymentMethodsInfo = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00;
                PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                immutableList = paymentMethodsPickerScreenConfig.A01;
                pickerScreenCommonConfig = paymentMethodsPickerScreenConfig.A00;
                obj = paymentMethodsPickerRunTimeData.A03.get(MLH.SELECT_PAYMENT_METHOD);
                immutableListA02 = paymentMethodsInfo.A03;
                it = immutableListA02.iterator();
                while (it.hasNext()) {
                    PaymentMethod paymentMethod = (PaymentMethod) it.next();
                    ML4 ml4BLQ = paymentMethod.BLQ();
                    if (!immutableList.contains(ml4BLQ.mNewPaymentOptionType)) {
                        Intent intentA0E = null;
                        String string = null;
                        int i = -1;
                        boolean zEquals = paymentMethod.getId().equals(obj);
                        PaymentsLoggingSessionData paymentsLoggingSessionData = pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData;
                        int iOrdinal = ml4BLQ.ordinal();
                        if (iOrdinal == 4) {
                            PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) paymentMethod;
                            if (payPalBillingAgreement.isCibConversionNeeded) {
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                PaymentItemType paymentItemType = pickerScreenCommonConfig.paymentItemType;
                                C2N6.A07(paymentItemType, "paymentItemType");
                                HashSet hashSetA0e = AbstractC93764aE.A0e("paymentItemType", hashSetA0x, hashSetA0x);
                                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A1e;
                                HashSet hashSetA13 = AbstractC22362AkN.A13("paymentsFlowStep", hashSetA0e);
                                PaymentsLoggingSessionData paymentsLoggingSessionData2 = pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData;
                                HashSet hashSetA0p = AbstractC44815L6u.A0p(paymentsLoggingSessionData2, "paymentsLoggingSessionData", hashSetA13);
                                PayPalConsentScreenExtraData payPalConsentScreenExtraData = new PayPalConsentScreenExtraData();
                                payPalConsentScreenExtraData.A00 = payPalBillingAgreement;
                                payPalConsentScreenExtraData.A01 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                HashSet hashSetA132 = AbstractC22362AkN.A13("simpleScreenExtraData", hashSetA0p);
                                PaymentsSimpleScreenParams paymentsSimpleScreenParams = new PaymentsSimpleScreenParams();
                                paymentsSimpleScreenParams.A07 = false;
                                paymentsSimpleScreenParams.A03 = paymentItemType;
                                paymentsSimpleScreenParams.A00 = null;
                                paymentsSimpleScreenParams.A01 = paymentsFlowStep;
                                paymentsSimpleScreenParams.A02 = paymentsLoggingSessionData2;
                                paymentsSimpleScreenParams.A04 = payPalBillingAgreement;
                                paymentsSimpleScreenParams.A05 = payPalConsentScreenExtraData;
                                paymentsSimpleScreenParams.A06 = Collections.unmodifiableSet(hashSetA132);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Context context = this.A00;
                                Preconditions.checkNotNull(context);
                                intentA0E = C18N.A0E(context, PaymentsSimpleScreenActivity.class);
                                intentA0E.putExtra("extra_screen_params", paymentsSimpleScreenParams);
                                i = 3;
                            }
                        } else if (iOrdinal == 2) {
                            CreditCard creditCard = (CreditCard) paymentMethod;
                            if (C0DB.A00(creditCard.mVerifyFields)) {
                                PaymentsDecoratorParams paymentsDecoratorParams = pickerScreenCommonConfig.styleParams.paymentsDecoratorParams;
                                PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParams.paymentsTitleBarStyle;
                                PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
                                String str = paymentsDecoratorParams.paymentsTitleBarButtonText;
                                Optional optional = paymentsDecoratorParams.A00;
                                boolean z = paymentsDecoratorParams.isFullScreenModal;
                                String str2 = paymentsDecoratorParams.paymentsPayBarButtonText;
                                PaymentsDecoratorParams paymentsDecoratorParams2 = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str2 != null ? str2 : null, str, z);
                                PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                                new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
                                CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(paymentsDecoratorParams2, null, null, false, false, false, false, false);
                                CardFormStyle cardFormStyle = CardFormStyle.SIMPLE;
                                PaymentsFlowStep paymentsFlowStep2 = PaymentsFlowStep.A2R;
                                PickerScreenAnalyticsParams pickerScreenAnalyticsParams = pickerScreenCommonConfig.analyticsParams;
                                CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(paymentsFlowStep2, pickerScreenAnalyticsParams.paymentsLoggingSessionData, pickerScreenAnalyticsParams.trigger);
                                PaymentItemType paymentItemType2 = pickerScreenCommonConfig.paymentItemType;
                                new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
                                Parcelable.Creator creator = Country.CREATOR;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Country country2 = paymentMethodsInfo.A00;
                                if (country2 == null) {
                                    country2 = Country.A01;
                                }
                                ImmutableList immutableList2 = paymentMethodsInfo.A02;
                                if (immutableList2 == null) {
                                    Preconditions.checkNotNull(immutableList2);
                                    throw C0RU.createAndThrow();
                                }
                                CardFormCommonParams cardFormCommonParams = new CardFormCommonParams(country2, paymentItemType2, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, creditCard, (NewCreditCardOption) AbstractC53412Zr.A09(AbstractC53412Zr.A00(new Predicates.InstanceOfPredicate(NewCreditCardOption.class), immutableList2), null), false, false, false);
                                Context context2 = this.A00;
                                Preconditions.checkNotNull(context2);
                                intentA0E = C18N.A0E(context2, CardFormActivity.class);
                                intentA0E.putExtra("card_form_params", cardFormCommonParams);
                                i = 4;
                            }
                            if (creditCard.BRL()) {
                                string = this.A00.getString(2132034964);
                                zEquals = false;
                            }
                        }
                        NxM nxM = new NxM();
                        nxM.A03 = paymentMethod;
                        nxM.A06 = zEquals;
                        nxM.A01 = intentA0E;
                        nxM.A00 = i;
                        Preconditions.checkNotNull(paymentsLoggingSessionData);
                        nxM.A02 = paymentsLoggingSessionData;
                        nxM.A04 = string;
                        nxM.A05 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) nxM);
                    }
                }
                return;
            case SELECT_PAYMENT_METHOD_EXCLUDING_MONEY_TRANSFER_DISABLED:
                paymentMethodsInfo = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00;
                PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig2 = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                immutableList = paymentMethodsPickerScreenConfig2.A01;
                pickerScreenCommonConfig = paymentMethodsPickerScreenConfig2.A00;
                obj = paymentMethodsPickerRunTimeData.A03.get(MLH.SELECT_PAYMENT_METHOD);
                immutableListA02 = paymentMethodsInfo.A02();
                it = immutableListA02.iterator();
                while (it.hasNext()) {
                }
                return;
            case SINGLE_ROW_DIVIDER:
                nxO = new NxO();
                builder.add(nxO);
                return;
            case NEW_PAYMENT_OPTION:
                PaymentMethodsInfo paymentMethodsInfo2 = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00;
                PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig3 = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                C4GG it2 = paymentMethodsInfo2.A02.iterator();
                while (it2.hasNext()) {
                    NewPaymentOption newPaymentOption = (NewPaymentOption) it2.next();
                    if (!paymentMethodsPickerScreenConfig3.A01.contains(newPaymentOption.A01())) {
                        A01(newPaymentOption, paymentMethodsInfo2, paymentMethodsPickerScreenConfig3.A00, builder);
                    }
                }
                return;
            case SECURITY_FOOTER:
                Context context3 = this.A00;
                String string2 = context3.getString(2132030187);
                C0M4 c0m4 = this.A01;
                if (NOr.A04(c0m4)) {
                    c0m4.get();
                    string2 = context3.getString(NOr.A03() ? 2132026864 : 2132022702);
                }
                Integer num = C0RG.A0C;
                NxH nxH = new NxH();
                AbstractC44814L6t.A1P(string2);
                nxH.A01 = string2;
                Preconditions.checkNotNull(num);
                nxH.A00 = num;
                obj2 = nxH;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nxO = obj2;
                builder.add(nxO);
                return;
            case PAYMENT_METHODS_WITH_MONEY_TRANSFER_DISABLED:
                PickerScreenConfig pickerScreenConfig = paymentMethodsPickerRunTimeData.A01;
                PaymentMethodsInfo paymentMethodsInfo3 = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00;
                PickerScreenCommonConfig pickerScreenCommonConfigB5Y = pickerScreenConfig.B5Y();
                if (pickerScreenCommonConfigB5Y == null || pickerScreenCommonConfigB5Y.analyticsParams == null) {
                    return;
                }
                Preconditions.checkState(!paymentMethodsInfo3.A01().isEmpty());
                String string3 = this.A00.getString(2132030186);
                NxE nxE = new NxE();
                AbstractC44814L6t.A1P(string3);
                nxE.A00 = string3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) nxE);
                C4GG it3 = paymentMethodsInfo3.A01().iterator();
                while (it3.hasNext()) {
                    PaymentMethod paymentMethod2 = (PaymentMethod) it3.next();
                    PaymentsLoggingSessionData paymentsLoggingSessionData3 = pickerScreenConfig.B5Y().analyticsParams.paymentsLoggingSessionData;
                    NxM nxM2 = new NxM();
                    Preconditions.checkNotNull(paymentMethod2);
                    nxM2.A03 = paymentMethod2;
                    nxM2.A06 = false;
                    nxM2.A01 = null;
                    nxM2.A00 = -1;
                    Preconditions.checkNotNull(paymentsLoggingSessionData3);
                    nxM2.A02 = paymentsLoggingSessionData3;
                    nxM2.A04 = null;
                    nxM2.A05 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) nxM2);
                }
                return;
            default:
                throw AnonymousClass002.A05(mlh, "Unhandled section type ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OUS
    public /* bridge */ /* synthetic */ ImmutableList BBM(PickerRunTimeData pickerRunTimeData, ImmutableList immutableList) {
        PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData = (PaymentMethodsPickerRunTimeData) pickerRunTimeData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            A02(paymentMethodsPickerRunTimeData, (MLH) it.next(), builderA0x);
        }
        return builderA0x.build();
    }
}
