package com.facebookpay.offsite.models.message;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import p000X.C24750yX;
import p000X.InterfaceC55756Ro0;

/* loaded from: classes10.dex */
public final class OffsiteTypeAdapterFactory implements InterfaceC55756Ro0 {
    public final String fulfillmentType;

    public OffsiteTypeAdapterFactory(String str) {
        this.fulfillmentType = str;
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        C24750yX.A0I(gson, typeToken);
        if (PaymentRequestContent.class.isAssignableFrom(typeToken.rawType)) {
            return new OffsitePaymentRequestTypeAdapter(gson);
        }
        if (PaymentDetailsUpdatedResponse.class.isAssignableFrom(typeToken.rawType)) {
            return new OffsitePaymentDetailsUpdatedResponseTypeAdapter(gson, this.fulfillmentType);
        }
        return null;
    }

    public final String getFulfillmentType() {
        return this.fulfillmentType;
    }
}
