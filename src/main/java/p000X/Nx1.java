package p000X;

import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Nx1 implements OUT {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0031  */
    @Override // p000X.OUT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ ImmutableList B3Z(PickerRunTimeData pickerRunTimeData) {
        PaymentMethodsInfo paymentMethodsInfo;
        PickerScreenCommonConfig pickerScreenCommonConfig;
        MLH mlh;
        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) pickerRunTimeData;
        PaymentMethodsCoreClientData paymentMethodsCoreClientData = (PaymentMethodsCoreClientData) simplePickerRunTimeData.A00;
        PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) simplePickerRunTimeData.A01;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (paymentMethodsCoreClientData != null && (paymentMethodsInfo = paymentMethodsCoreClientData.A00) != null && (pickerScreenCommonConfig = paymentMethodsPickerScreenConfig.A00) != null) {
            boolean z = pickerScreenCommonConfig.A01;
            if (!z && !paymentMethodsInfo.A03.isEmpty()) {
                mlh = MLH.SELECT_PAYMENT_METHOD;
            } else if (!z || paymentMethodsInfo.A02().isEmpty()) {
                if (paymentMethodsPickerScreenConfig.A04) {
                    builderA0x.add((Object) MLH.COUNTRY_SELECTOR);
                    mlh = MLH.SINGLE_ROW_DIVIDER;
                }
                if (!paymentMethodsInfo.A02.isEmpty()) {
                    builderA0x.add((Object) MLH.NEW_PAYMENT_OPTION);
                    builderA0x.add((Object) MLH.SINGLE_ROW_DIVIDER);
                }
                if (z && !paymentMethodsInfo.A01().isEmpty()) {
                    builderA0x.add((Object) MLH.PAYMENT_METHODS_WITH_MONEY_TRANSFER_DISABLED);
                    builderA0x.add((Object) MLH.SINGLE_ROW_DIVIDER);
                }
                builderA0x.add((Object) MLH.SECURITY_FOOTER);
            } else {
                mlh = MLH.SELECT_PAYMENT_METHOD_EXCLUDING_MONEY_TRANSFER_DISABLED;
            }
            builderA0x.add((Object) mlh);
            if (!paymentMethodsInfo.A02.isEmpty()) {
            }
            if (z) {
                builderA0x.add((Object) MLH.PAYMENT_METHODS_WITH_MONEY_TRANSFER_DISABLED);
                builderA0x.add((Object) MLH.SINGLE_ROW_DIVIDER);
            }
            builderA0x.add((Object) MLH.SECURITY_FOOTER);
        }
        return builderA0x.build();
    }
}
