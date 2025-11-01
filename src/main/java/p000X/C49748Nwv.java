package p000X;

import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nwv */
/* loaded from: classes9.dex */
public final class C49748Nwv implements OUS {
    public C49750Nwx A00;

    @Override // p000X.OUS
    public /* bridge */ /* synthetic */ ImmutableList BBM(PickerRunTimeData pickerRunTimeData, ImmutableList immutableList) {
        CoreClientData coreClientData;
        PaymentMethodsPickerRunTimeData paymentMethodsPickerRunTimeData = (PaymentMethodsPickerRunTimeData) pickerRunTimeData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MLH mlh = (MLH) it.next();
            if (mlh.ordinal() != 4) {
                this.A00.A02(paymentMethodsPickerRunTimeData, mlh, builderA0x);
            } else {
                CoreClientData coreClientData2 = paymentMethodsPickerRunTimeData.A00;
                if (coreClientData2 != null) {
                    PaymentMethodsInfo paymentMethodsInfo = ((PaymentMethodsCoreClientData) coreClientData2).A00;
                    PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = (PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01;
                    C4GG it2 = paymentMethodsInfo.A02.iterator();
                    while (it2.hasNext()) {
                        NewPaymentOption newPaymentOption = (NewPaymentOption) it2.next();
                        if (!paymentMethodsPickerScreenConfig.A01.contains(newPaymentOption.A01()) && (coreClientData = paymentMethodsPickerRunTimeData.A00) != null) {
                            this.A00.A01(newPaymentOption, ((PaymentMethodsCoreClientData) coreClientData).A00, ((PaymentMethodsPickerScreenConfig) paymentMethodsPickerRunTimeData.A01).A00, builderA0x);
                        }
                    }
                }
            }
        }
        return builderA0x.build();
    }
}
