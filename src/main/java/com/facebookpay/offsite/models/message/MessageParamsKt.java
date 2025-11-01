package com.facebookpay.offsite.models.message;

import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C17700kr;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public abstract class MessageParamsKt {
    public static final String formatCurrency(PaymentCurrencyAmount paymentCurrencyAmount) {
        C24750yX.A0G(paymentCurrencyAmount, 0);
        return AbstractC10760Rg.A0Z(Currency.getInstance(paymentCurrencyAmount.currency).getSymbol(), paymentCurrencyAmount.value);
    }

    public static final List getErrors(PaymentDetailsUpdate paymentDetailsUpdate) {
        C24750yX.A0G(paymentDetailsUpdate, 0);
        List<PaymentDataError> list = paymentDetailsUpdate.errors;
        if (list == null) {
            List listMapKeyToErrorField = mapKeyToErrorField(paymentDetailsUpdate.shippingAddressErrors);
            List listMapKeyToErrorField2 = mapKeyToErrorField(paymentDetailsUpdate.offerCodeErrors);
            if (listMapKeyToErrorField == null) {
                return listMapKeyToErrorField2;
            }
            if (listMapKeyToErrorField2 == null) {
                listMapKeyToErrorField2 = C17700kr.A00;
            }
            return AbstractC12100Xa.A0e(listMapKeyToErrorField2, listMapKeyToErrorField);
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (PaymentDataError paymentDataError : list) {
            if (!AbstractC061004r.A0I(paymentDataError.reason, PaymentDataErrorReason.values())) {
                paymentDataError = new PaymentDataError(PaymentDataErrorReason.OTHER_ERROR, paymentDataError.field, paymentDataError.message);
            }
            arrayListA1R.add(paymentDataError);
        }
        return arrayListA1R;
    }

    public static final List mapKeyToErrorField(PaymentDetailsUpdatedError paymentDetailsUpdatedError) {
        int i;
        PaymentDataErrorField paymentDataErrorField;
        if (paymentDetailsUpdatedError == null) {
            return null;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(paymentDetailsUpdatedError.size());
        Iterator itA10 = AnonymousClass001.A10(paymentDetailsUpdatedError);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            PaymentDataErrorReason paymentDataErrorReason = AbstractC061004r.A0I(((PaymentDataError) entryA13.getValue()).reason, PaymentDataErrorReason.values()) ? ((PaymentDataError) entryA13.getValue()).reason : PaymentDataErrorReason.OTHER_ERROR;
            PaymentDataErrorField[] paymentDataErrorFieldArrValues = PaymentDataErrorField.values();
            int length = paymentDataErrorFieldArrValues.length;
            while (true) {
                if (i >= length) {
                    paymentDataErrorField = PaymentDataErrorField.unknown;
                    break;
                }
                paymentDataErrorField = paymentDataErrorFieldArrValues[i];
                i = C24750yX.areEqual(paymentDataErrorField.name(), entryA13.getKey()) ? 0 : i + 1;
            }
            arrayListA0u.add(new PaymentDataError(paymentDataErrorReason, paymentDataErrorField, ((PaymentDataError) entryA13.getValue()).message));
        }
        return AbstractC12100Xa.A0m(arrayListA0u);
    }
}
