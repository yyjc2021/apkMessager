package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import p000X.C24750yX;
import p000X.InterfaceC55756Ro0;

/* loaded from: classes10.dex */
public final class OffsitePaymentDetailsTypeAdapterFactory implements InterfaceC55756Ro0 {
    public final String fulfillmentType;

    public OffsitePaymentDetailsTypeAdapterFactory(String str) {
        this.fulfillmentType = str;
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        C24750yX.A0I(gson, typeToken);
        if (PaymentDetails.class.isAssignableFrom(typeToken.rawType)) {
            return new OffsitePaymentDetailsTypeAdapter(gson, this.fulfillmentType);
        }
        if (PaymentDetailsUpdatedError.class.isAssignableFrom(typeToken.rawType)) {
            return new OffsiteJSONErrorTypeAdapter(gson);
        }
        return null;
    }

    public final String getFulfillmentType() {
        return this.fulfillmentType;
    }
}
