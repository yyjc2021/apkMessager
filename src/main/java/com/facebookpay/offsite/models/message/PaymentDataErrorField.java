package com.facebookpay.offsite.models.message;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* loaded from: classes9.dex */
public final class PaymentDataErrorField extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaymentDataErrorField[] $VALUES;
    public static final PaymentDataErrorField city = new PaymentDataErrorField(ServerW3CShippingAddressConstants.CITY, 0);
    public static final PaymentDataErrorField country = new PaymentDataErrorField("country", 1);
    public static final PaymentDataErrorField dependentLocality = new PaymentDataErrorField("dependentLocality", 2);
    public static final PaymentDataErrorField organization = new PaymentDataErrorField("organization", 3);
    public static final PaymentDataErrorField postalCode = new PaymentDataErrorField("postalCode", 4);
    public static final PaymentDataErrorField recipient = new PaymentDataErrorField("recipient", 5);
    public static final PaymentDataErrorField region = new PaymentDataErrorField(ServerW3CShippingAddressConstants.REGION, 6);
    public static final PaymentDataErrorField sortingCode = new PaymentDataErrorField("sortingCode", 7);
    public static final PaymentDataErrorField addressLine = new PaymentDataErrorField("addressLine", 8);
    public static final PaymentDataErrorField payerPhone = new PaymentDataErrorField("payerPhone", 9);
    public static final PaymentDataErrorField payerEmail = new PaymentDataErrorField("payerEmail", 10);
    public static final PaymentDataErrorField offers = new PaymentDataErrorField("offers", 11);
    public static final PaymentDataErrorField shippingOptionId = new PaymentDataErrorField("shippingOptionId", 12);
    public static final PaymentDataErrorField unknown = new PaymentDataErrorField(XplatRemoteAsset.UNKNOWN, 13);

    public static final /* synthetic */ PaymentDataErrorField[] $values() {
        return new PaymentDataErrorField[]{city, country, dependentLocality, organization, postalCode, recipient, region, sortingCode, addressLine, payerPhone, payerEmail, offers, shippingOptionId, unknown};
    }

    static {
        PaymentDataErrorField[] paymentDataErrorFieldArr$values = $values();
        $VALUES = paymentDataErrorFieldArr$values;
        $ENTRIES = AbstractC269016z.A00(paymentDataErrorFieldArr$values);
    }

    public PaymentDataErrorField(String str, int i) {
        super(str, i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PaymentDataErrorField valueOf(String str) {
        return (PaymentDataErrorField) Enum.valueOf(PaymentDataErrorField.class, str);
    }

    public static PaymentDataErrorField[] values() {
        return (PaymentDataErrorField[]) $VALUES.clone();
    }
}
