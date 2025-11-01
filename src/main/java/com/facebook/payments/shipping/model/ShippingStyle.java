package com.facebook.payments.shipping.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum ShippingStyle {
    SIMPLE,
    SIMPLE_V2,
    TXN_HUB;

    @JsonCreator
    public static ShippingStyle forValue(String str) {
        return (ShippingStyle) AbstractC44814L6t.A0h(ShippingStyle.class, SIMPLE, str);
    }
}
