package com.facebook.payments.checkout.addcard;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.locale.Country;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import kotlin.Deprecated;
import p000X.AbstractC22357AkI;
import p000X.C0A7;
import p000X.C18N;
import p000X.C24750yX;
import p000X.LTH;
import p000X.Ly4;
import p000X.MHR;
import p000X.NDK;
import p000X.Nw4;
import p000X.Nw5;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AddCardActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    @Deprecated(message = "Deprecated in Java")
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof LTH) {
            LTH lth = (LTH) fragment;
            lth.A0D = new Nw5(this);
            lth.A0C = Nw4.A00;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e05d2);
        String string = getString(2132020049);
        ImmutableSet immutableSetA03 = ImmutableSet.A03(MHR.A01, MHR.A02);
        C24750yX.A0C(immutableSetA03);
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) FbPaymentCardType.A04, (Object) FbPaymentCardType.A03, (Object) FbPaymentCardType.A07);
        C24750yX.A0C(immutableListM413of);
        NewCreditCardOption newCreditCardOption = new NewCreditCardOption(null, null, immutableListM413of, immutableSetA03, null, string);
        PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = NDK.A00(PaymentsFlowName.CHECKOUT);
        PaymentItemType paymentItemType = PaymentItemType.A0R;
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, PaymentsTitleBarStyle.A05, PaymentsTitleBarTitleStyle.A03, null, null, null, false);
        Country countryA00 = Country.A00(null, "THA");
        CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(PaymentsFlowStep.A03, paymentsLoggingSessionDataA00, paymentItemType.mValue);
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParams.paymentsTitleBarStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
        String str = paymentsDecoratorParams.paymentsTitleBarButtonText;
        Optional optional = paymentsDecoratorParams.A00;
        boolean z = paymentsDecoratorParams.isFullScreenModal;
        String str2 = paymentsDecoratorParams.paymentsPayBarButtonText;
        CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(new PaymentsDecoratorParams(paymentsDecoratorAnimation, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str2 != null ? str2 : null, str, z), null, null, true, true, true, true, false);
        CardFormStyle cardFormStyle = CardFormStyle.SIMPLE;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (countryA00 == null) {
            countryA00 = Country.A01;
        }
        CardFormCommonParams cardFormCommonParams = new CardFormCommonParams(countryA00, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, null, newCreditCardOption, false, false, true);
        Ly4 ly4 = new Ly4();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("card_form_params", cardFormCommonParams);
        ly4.setArguments(bundleA0G);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0T(ly4, "checkout_fragment", R.id._name_removed__res_0x7f0b03f8);
        c0a7A0F.A06();
    }
}
