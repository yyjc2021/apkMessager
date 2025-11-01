package com.facebook.payments.paymentmethods.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.orca.R$drawable.C01892;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.MIA;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FbPaymentCardTypeDeserializer.class)
/* loaded from: classes9.dex */
public enum FbPaymentCardType {
    A06(0, C01892.rectangular_placeholder, C01892.rectangular_placeholder, C01892.rectangular_placeholder),
    A01(1, C01892.rectangular_amex, C01892.checkout_acceptance_amex, C01892.payment_amex_sq),
    A02(2, C01892.rectangular_discover, C01892.checkout_acceptance_discover, C01892.payment_discover_sq),
    A03(3, C01892.rectangular_jcb, C01892.checkout_acceptance_jcb, C01892.payment_jcb_sq),
    A04(4, C01892.rectangular_mastercard, C01892.checkout_acceptance_mastercard, C01892.payment_mastercard_sq),
    A05(5, C01892.rectangular_rupay, C01892.checkout_acceptance_rupay, C01892.payment_rupay_sq),
    A07(6, C01892.rectangular_visa, C01892.checkout_acceptance_visa, C01892.payment_visa_sq);

    public final MIA mPaymentCardType;
    public final int mRectangularDrawableResourceIdClassic;
    public final int mRectangularDrawableResourceIdModern;
    public final int mSquareDrawableResourceId;

    FbPaymentCardType(int i, int i2, int i3, int i4) {
        this.mPaymentCardType = mia;
        this.mRectangularDrawableResourceIdClassic = i2;
        this.mRectangularDrawableResourceIdModern = i3;
        this.mSquareDrawableResourceId = i4;
    }

    @JsonCreator
    public static FbPaymentCardType forValue(String str) {
        for (FbPaymentCardType fbPaymentCardType : values()) {
            String str2 = fbPaymentCardType.mPaymentCardType.association;
            if (str2 == null) {
                if (str == null) {
                    return fbPaymentCardType;
                }
            } else if (str != null && str2.replaceAll("[^a-zA-Z]", "").equalsIgnoreCase(str.replaceAll("[^a-zA-Z]", ""))) {
                return fbPaymentCardType;
            }
        }
        return A06;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mPaymentCardType.humanReadableName;
    }
}
