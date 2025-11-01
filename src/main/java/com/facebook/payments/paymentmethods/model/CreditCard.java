package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.locale.Country;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentDefaultInfo;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC47324MgC;
import p000X.C44888LAh;
import p000X.C51T;
import p000X.ML4;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CreditCardDeserializer.class)
/* loaded from: classes9.dex */
public class CreditCard implements FbPaymentCard {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(13);

    @JsonProperty("id")
    public String mId = "";

    @JsonProperty("expiry_month")
    public String mExpiryMonth = "";

    @JsonProperty("expiry_year")
    public String mExpiryYear = "";

    @JsonProperty("last_four_digits")
    public String mLastFour = "";

    @JsonProperty("cardholder_name")
    public String mCardholderName = null;

    @JsonProperty("card_type")
    public FbPaymentCardType mFbPaymentCardType = FbPaymentCardType.A06;

    @JsonProperty("card_association_image_url")
    public String mCardAssociationImageURL = null;

    @JsonProperty("billing_address")
    public BillingAddress mAddress = null;

    @JsonProperty("saved_with_auth")
    public boolean mIsSavedWithAuth = false;

    @JsonProperty("verify_fields")
    public ImmutableList<VerifyField> mVerifyFields = ImmutableList.m410of();
    public String A01 = null;
    public FbPayPaymentDefaultInfo A00 = null;
    public boolean A05 = false;
    public boolean A03 = false;
    public boolean A04 = true;
    public boolean A02 = false;

    public CreditCard() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public Country AbT() {
        BillingAddress billingAddress = this.mAddress;
        if (billingAddress == null) {
            return null;
        }
        return billingAddress.A00;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AbU() {
        BillingAddress billingAddress = this.mAddress;
        if (billingAddress == null) {
            return null;
        }
        return billingAddress.mZip;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AeE() {
        return this.mCardholderName;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return AbstractC47324MgC.A00(this);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return context.getDrawable(this.mFbPaymentCardType.mRectangularDrawableResourceIdModern);
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AnM() {
        String str = this.mExpiryMonth;
        return str.length() < 2 ? AbstractC10760Rg.A0Z(ConstantsKt.CAMERA_ID_FRONT, str) : str;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AnN() {
        return this.mExpiryYear;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public Integer Ao1() {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public FbPaymentCardType Ao2() {
        return this.mFbPaymentCardType;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AvQ() {
        return this.mLastFour;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A03;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public ImmutableList BN0() {
        return this.mVerifyFields;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean BRL() {
        return this.mVerifyFields.contains(VerifyField.EXP);
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean BbK() {
        return this.A05;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean Bck() {
        return !this.mVerifyFields.contains(VerifyField.ZIP);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.mId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mExpiryMonth);
        parcel.writeString(this.mExpiryYear);
        parcel.writeString(this.mLastFour);
        parcel.writeString(this.mCardholderName);
        C51T.A0F(parcel, this.mFbPaymentCardType);
        parcel.writeString(this.mCardAssociationImageURL);
        parcel.writeParcelable(this.mAddress, i);
        parcel.writeInt(this.mIsSavedWithAuth ? 1 : 0);
        C51T.A09(parcel, this.mVerifyFields);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
