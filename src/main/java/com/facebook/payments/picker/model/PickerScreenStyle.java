package com.facebook.payments.picker.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum PickerScreenStyle {
    CONTACT_INFORMATION,
    FB_PAYMENT_SETTINGS,
    MESSENGER_COMMERCE_PAYMENT_METHODS,
    PAYMENT_HISTORY,
    FBPAY_STARS_HISTORY,
    FBPAY_SUBSCRIPTIONS_HISTORY,
    PAYMENT_METHODS,
    P2P_PAYMENT_METHODS,
    PAYMENTS_OPTIONS_PICKER,
    SIMPLE,
    SIMPLE_SHIPPING_OPTION_PICKER,
    SIMPLE_SHIPPING_ADDRESS;

    @JsonCreator
    public static PickerScreenStyle forValue(String str) {
        return (PickerScreenStyle) AbstractC44814L6t.A0h(PickerScreenStyle.class, SIMPLE, str);
    }
}
