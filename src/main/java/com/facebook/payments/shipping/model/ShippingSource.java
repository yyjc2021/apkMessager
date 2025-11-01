package com.facebook.payments.shipping.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum ShippingSource {
    CHECKOUT,
    OTHERS;

    @JsonCreator
    public static ShippingSource forValue(String str) {
        return (ShippingSource) AbstractC44814L6t.A0h(ShippingSource.class, OTHERS, str);
    }
}
