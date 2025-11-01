package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.NewPayPalOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nww */
/* loaded from: classes9.dex */
public final class C49749Nww implements OUS {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public C49750Nwx A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OUS
    public /* bridge */ /* synthetic */ ImmutableList BBM(PickerRunTimeData pickerRunTimeData, ImmutableList immutableList) {
        NxL nxL;
        PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData = (PaymentMethodsPickerRunTimeData) pickerRunTimeData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MLH mlh = (MLH) it.next();
            if (mlh.ordinal() != 4) {
                this.A03.A02(paymentMethodsPickerRunTimeData, mlh, builderA0x);
            } else {
                PaymentMethodsInfo paymentMethodsInfo = ((PaymentMethodsCoreClientData) paymentMethodsPickerRunTimeData.A00).A00;
                PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                C4GG it2 = paymentMethodsInfo.A02.iterator();
                while (it2.hasNext()) {
                    NewPaymentOption newPaymentOption = (NewPaymentOption) it2.next();
                    ImmutableList immutableList2 = paymentMethodsPickerScreenConfig.A01;
                    ML8 ml8A01 = newPaymentOption.A01();
                    if (!immutableList2.contains(ml8A01)) {
                        PickerScreenCommonConfig pickerScreenCommonConfig = paymentMethodsPickerScreenConfig.A00;
                        int iOrdinal = ml8A01.ordinal();
                        if (iOrdinal == 3) {
                            NewCreditCardOption newCreditCardOption = (NewCreditCardOption) newPaymentOption;
                            PaymentsDecoratorParams paymentsDecoratorParams = pickerScreenCommonConfig.styleParams.paymentsDecoratorParams;
                            PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
                            String str = paymentsDecoratorParams.paymentsTitleBarButtonText;
                            Optional optional = paymentsDecoratorParams.A00;
                            boolean z = paymentsDecoratorParams.isFullScreenModal;
                            String str2 = paymentsDecoratorParams.paymentsPayBarButtonText;
                            String str3 = str2 != null ? str2 : null;
                            PaymentsTitleBarStyle paymentsTitleBarStyle = PaymentsTitleBarStyle.A04;
                            PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                            PaymentsDecoratorParams paymentsDecoratorParams2 = new PaymentsDecoratorParams(paymentsDecoratorAnimation, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str3, str, z);
                            new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
                            CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(paymentsDecoratorParams2, null, newCreditCardOption.mTitle, false, false, false, false, false);
                            CardFormStyle cardFormStyle = CardFormStyle.P2P_PAY_ADD;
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
                            P2pCardFormParams p2pCardFormParams = new P2pCardFormParams(new CardFormCommonParams(country, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, null, newCreditCardOption, true, false, false), null, false, false, false, false);
                            Context context = this.A00;
                            Preconditions.checkNotNull(context);
                            Intent intentA0E = C18N.A0E(context, CardFormActivity.class);
                            intentA0E.putExtra("card_form_params", p2pCardFormParams);
                            String str4 = newCreditCardOption.mTitle;
                            ImmutableList<FbPaymentCardType> immutableList3 = newCreditCardOption.mAvailableFbPaymentCardTypes;
                            NxK nxK = new NxK();
                            nxK.A01 = intentA0E;
                            nxK.A02 = immutableList3;
                            nxK.A00 = 1;
                            nxK.A03 = str4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) nxK);
                            if (C18N.A1V(C1DO.A0A, AbstractC36439HSu.A0X(this.A01), 36312651413067142L)) {
                                ImmutableList<FbPaymentCardType> immutableList4 = newCreditCardOption.mAvailableFbPaymentCardTypes;
                                NxJ nxJ = new NxJ();
                                nxJ.A01 = intentA0E;
                                nxJ.A02 = immutableList4;
                                nxJ.A00 = 1;
                                nxL = nxJ;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builderA0x.add((Object) nxL);
                            }
                        } else if (iOrdinal != 6) {
                            this.A03.A01(newPaymentOption, paymentMethodsInfo, pickerScreenCommonConfig, builderA0x);
                        } else {
                            NewPayPalOption newPayPalOption = (NewPayPalOption) newPaymentOption;
                            String str5 = newPayPalOption.A02;
                            Intent intentA00 = this.A03.A00(newPayPalOption, pickerScreenCommonConfig);
                            PaymentItemType paymentItemType2 = pickerScreenCommonConfig.paymentItemType;
                            PaymentsLoggingSessionData paymentsLoggingSessionData = pickerScreenCommonConfig.analyticsParams.paymentsLoggingSessionData;
                            NxL nxL2 = new NxL();
                            nxL2.A01 = intentA00;
                            nxL2.A04 = str5;
                            nxL2.A03 = paymentItemType2;
                            nxL2.A02 = paymentsLoggingSessionData;
                            nxL2.A00 = 2;
                            nxL = nxL2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) nxL);
                        }
                    }
                }
            }
        }
        return builderA0x.build();
    }
}
