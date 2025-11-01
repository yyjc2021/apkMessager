package com.facebook.payments.paymentmethods.cardform;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CardFormStyleDeserializer.class)
/* loaded from: classes9.dex */
public enum CardFormStyle {
    P2P_PAY_ADD,
    P2P_PAY_EDIT,
    CONFIRM_CSC,
    SIMPLE,
    TXN_HUB;

    @JsonCreator
    public static CardFormStyle forValue(String str) {
        return (CardFormStyle) AbstractC44814L6t.A0h(CardFormStyle.class, SIMPLE, str);
    }
}
