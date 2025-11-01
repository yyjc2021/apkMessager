package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.orca.R$drawable.C01892;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentDefaultInfo;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47124Mck;
import p000X.C44888LAh;
import p000X.C51T;
import p000X.InterfaceC50449OTe;
import p000X.ML4;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PayPalBillingAgreementDeserializer.class)
/* loaded from: classes9.dex */
public class PayPalBillingAgreement implements PaymentMethod {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(19);

    /* renamed from: id */
    @JsonProperty("id")
    public String f3805id = null;

    @JsonProperty("email")
    public String emailId = null;

    @JsonProperty("ba_type")
    public Type baType = Type.UNKNOWN;

    @JsonProperty("cib_consent_text")
    public String cibConsentText = null;

    @JsonProperty("cib_terms_url")
    public String cibTermsUrl = null;

    @JsonProperty("cib_conversion_needed")
    public boolean isCibConversionNeeded = false;
    public String A01 = null;
    public String A03 = null;
    public boolean A04 = false;
    public FbPayPaymentDefaultInfo A00 = null;
    public boolean A05 = false;
    public String A02 = null;

    @AutoGenJsonDeserializer
    public enum Type implements InterfaceC50449OTe {
        UNKNOWN,
        MIB,
        /* JADX INFO: Fake field, exist only in values array */
        CIB;


        /* renamed from: EF25 */
        Type CIB;

        @JsonCreator
        public static Type forValue(String str) {
            InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str, values());
            Type type = UNKNOWN;
            if (interfaceC50449OTeA00 == null) {
                interfaceC50449OTeA00 = type;
            }
            return (Type) interfaceC50449OTeA00;
        }

        @Override // p000X.InterfaceC50449OTe
        public /* bridge */ /* synthetic */ Object getValue() {
            return AbstractC44814L6t.A0p(this);
        }

        @Override // java.lang.Enum
        public String toString() {
            return AbstractC44814L6t.A0p(this);
        }
    }

    @JsonIgnore
    public PayPalBillingAgreement() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        String str = this.A03;
        return TextUtils.isEmpty(str) ? resources.getString(2132030291) : str;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return context.getDrawable(C01892.rectangular_paypal);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.f3805id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3805id);
        parcel.writeString(this.emailId);
        C51T.A0F(parcel, this.baType);
        parcel.writeString(this.cibConsentText);
        parcel.writeString(this.cibTermsUrl);
        parcel.writeInt(this.isCibConversionNeeded ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A02);
    }
}
