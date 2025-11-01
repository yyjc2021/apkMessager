package com.facebook.payments.p093ui.titlebar.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C48232Mwp;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentsTitleBarStyleDeserializer.class)
/* loaded from: classes9.dex */
public final class PaymentsTitleBarStyle extends Enum {
    public static final C48232Mwp A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PaymentsTitleBarStyle[] A02;
    public static final PaymentsTitleBarStyle A03;
    public static final PaymentsTitleBarStyle A04;
    public static final PaymentsTitleBarStyle A05;

    static {
        PaymentsTitleBarStyle paymentsTitleBarStyle = new PaymentsTitleBarStyle("DEFAULT", 0);
        A03 = paymentsTitleBarStyle;
        PaymentsTitleBarStyle paymentsTitleBarStyle2 = new PaymentsTitleBarStyle("PAYMENTS_WHITE", 1);
        A05 = paymentsTitleBarStyle2;
        PaymentsTitleBarStyle paymentsTitleBarStyle3 = new PaymentsTitleBarStyle("FB_BLUE", 2);
        A04 = paymentsTitleBarStyle3;
        PaymentsTitleBarStyle[] paymentsTitleBarStyleArr = {paymentsTitleBarStyle, paymentsTitleBarStyle2, paymentsTitleBarStyle3};
        A02 = paymentsTitleBarStyleArr;
        A01 = AbstractC269016z.A00(paymentsTitleBarStyleArr);
        A00 = new C48232Mwp();
    }

    public PaymentsTitleBarStyle(String str, int i) {
        super(str, i);
    }

    @JsonCreator
    public static final PaymentsTitleBarStyle forValue(String str) {
        return A00.forValue(str);
    }

    public static PaymentsTitleBarStyle valueOf(String str) {
        return (PaymentsTitleBarStyle) Enum.valueOf(PaymentsTitleBarStyle.class, str);
    }

    public static PaymentsTitleBarStyle[] values() {
        return (PaymentsTitleBarStyle[]) A02.clone();
    }
}
