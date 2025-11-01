package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.common.locale.Country;
import com.facebook.inject.FbInjector;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;
import com.facebook.payments.picker.PickerScreenActivity;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenStyle;
import com.facebook.payments.picker.model.PickerScreenStyleParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ND2 {
    public final Context A00 = FbInjector.A00();
    public final C6UO A01 = AbstractC36440HSv.A0Q();

    public static Intent A00(Context context, Country country, ND2 nd2, String str, String str2, boolean z) throws JSONException, Resources.NotFoundException {
        PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A1z;
        PaymentsLoggingSessionData paymentsLoggingSessionDataA00 = AbstractC47321Mg9.A00(nd2.A01.A00, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PickerScreenAnalyticsParams pickerScreenAnalyticsParams = new PickerScreenAnalyticsParams();
        pickerScreenAnalyticsParams.paymentsFlowStep = paymentsFlowStep;
        pickerScreenAnalyticsParams.paymentsLoggingSessionData = paymentsLoggingSessionDataA00;
        pickerScreenAnalyticsParams.trigger = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("is_p2p_receiver", z);
            jSONObjectA15.put("is_paypal_enabled", true);
        } catch (JSONException unused) {
        }
        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = new PaymentMethodsPickerScreenFetcherParams(country, null, jSONObjectA15);
        PaymentsDecoratorParams paymentsDecoratorParamsA00 = PaymentsDecoratorParams.A00();
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = paymentsDecoratorParamsA00.paymentsDecoratorAnimation;
        PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParamsA00.paymentsTitleBarStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParamsA00.paymentsTitleBarTitleStyle;
        String str3 = paymentsDecoratorParamsA00.paymentsTitleBarButtonText;
        Optional optional = paymentsDecoratorParamsA00.A00;
        String str4 = paymentsDecoratorParamsA00.paymentsPayBarButtonText;
        PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(paymentsDecoratorAnimation, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str4 != null ? str4 : null, str3, false);
        PaymentsDecoratorParams.A01();
        ImmutableMap immutableMapM424of = RegularImmutableMap.A03;
        if (str != null) {
            immutableMapM424of = ImmutableMap.m424of((Object) MLH.SELECT_PAYMENT_METHOD, (Object) str);
        }
        PaymentsDecoratorParams.A01();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PaymentsCountdownTimerParams paymentsCountdownTimerParams = new PaymentsCountdownTimerParams();
        paymentsCountdownTimerParams.A00 = 0L;
        paymentsCountdownTimerParams.A05 = false;
        paymentsCountdownTimerParams.A06 = false;
        paymentsCountdownTimerParams.A02 = "%02d:%02d";
        paymentsCountdownTimerParams.A01 = 600000L;
        paymentsCountdownTimerParams.A03 = null;
        paymentsCountdownTimerParams.A04 = "[[countdown_timer]]";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PickerScreenStyle pickerScreenStyle = PickerScreenStyle.P2P_PAYMENT_METHODS;
        PaymentItemType paymentItemType = PaymentItemType.A0C;
        String string = nd2.A00.getResources().getString(2132020063);
        PickerScreenStyleParams pickerScreenStyleParams = new PickerScreenStyleParams();
        pickerScreenStyleParams.paymentsDecoratorParams = paymentsDecoratorParams;
        pickerScreenStyleParams.A00 = immutableMapM424of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PickerScreenCommonConfig pickerScreenCommonConfig = new PickerScreenCommonConfig();
        pickerScreenCommonConfig.styleParams = pickerScreenStyleParams;
        pickerScreenCommonConfig.analyticsParams = pickerScreenAnalyticsParams;
        pickerScreenCommonConfig.pickerScreenStyle = pickerScreenStyle;
        pickerScreenCommonConfig.paymentItemType = paymentItemType;
        Preconditions.checkNotNull(string);
        pickerScreenCommonConfig.title = string;
        pickerScreenCommonConfig.pickerScreenFetcherParams = paymentMethodsPickerScreenFetcherParams;
        pickerScreenCommonConfig.A00 = paymentsCountdownTimerParams;
        pickerScreenCommonConfig.A02 = false;
        pickerScreenCommonConfig.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = new PaymentMethodsPickerScreenConfig();
        paymentMethodsPickerScreenConfig.A00 = pickerScreenCommonConfig;
        Preconditions.checkNotNull(immutableListM410of);
        paymentMethodsPickerScreenConfig.A01 = immutableListM410of;
        paymentMethodsPickerScreenConfig.A04 = false;
        N6H.A00(pickerScreenCommonConfig.paymentItemType, ConstantsKt.CAMERA_ID_FRONT);
        paymentMethodsPickerScreenConfig.A02 = ConstantsKt.CAMERA_ID_FRONT;
        paymentMethodsPickerScreenConfig.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Preconditions.checkNotNull(context);
        Intent intentA0E = C18N.A0E(context, PickerScreenActivity.class);
        intentA0E.putExtra("extra_picker_screen_config", paymentMethodsPickerScreenConfig);
        return intentA0E;
    }
}
