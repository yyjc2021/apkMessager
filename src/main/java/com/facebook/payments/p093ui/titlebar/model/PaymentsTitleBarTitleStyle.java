package com.facebook.payments.p093ui.titlebar.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C48233Mwq;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentsTitleBarTitleStyleDeserializer.class)
/* loaded from: classes9.dex */
public final class PaymentsTitleBarTitleStyle extends Enum {
    public static final C48233Mwq A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PaymentsTitleBarTitleStyle[] A02;
    public static final PaymentsTitleBarTitleStyle A03;
    public static final PaymentsTitleBarTitleStyle A04;

    static {
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = new PaymentsTitleBarTitleStyle("DEFAULT", 0);
        A04 = paymentsTitleBarTitleStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle2 = new PaymentsTitleBarTitleStyle("CENTER_ALIGNED", 1);
        A03 = paymentsTitleBarTitleStyle2;
        PaymentsTitleBarTitleStyle[] paymentsTitleBarTitleStyleArr = {paymentsTitleBarTitleStyle, paymentsTitleBarTitleStyle2, new PaymentsTitleBarTitleStyle("LEFT_ALIGNED", 2)};
        A02 = paymentsTitleBarTitleStyleArr;
        A01 = AbstractC269016z.A00(paymentsTitleBarTitleStyleArr);
        A00 = new C48233Mwq();
    }

    public PaymentsTitleBarTitleStyle(String str, int i) {
        super(str, i);
    }

    @JsonCreator
    public static final PaymentsTitleBarTitleStyle forValue(String str) {
        return A00.forValue(str);
    }

    public static PaymentsTitleBarTitleStyle valueOf(String str) {
        return (PaymentsTitleBarTitleStyle) Enum.valueOf(PaymentsTitleBarTitleStyle.class, str);
    }

    public static PaymentsTitleBarTitleStyle[] values() {
        return (PaymentsTitleBarTitleStyle[]) A02.clone();
    }
}
