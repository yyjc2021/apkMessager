package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = SendPaymentMessageResultDeserializer.class)
/* loaded from: classes9.dex */
public class SendPaymentMessageResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(95);

    /* renamed from: id */
    @JsonProperty("id")
    public String f3803id = null;

    @JsonProperty("risk_result")
    public String riskResult = null;

    @JsonProperty("verification_url")
    public String verificationUrl = null;

    @JsonProperty("webview_data")
    public OpenWebviewData mOpenWebviewData = null;

    @JsonProperty("dynamic_authentication")
    public DynamicAuthentication mDynamicAuthentication = null;

    @JsonProperty("post_transaction_screen_data")
    public PostTransactionScreenData mPostTransactionScreenData = null;

    @AutoGenJsonDeserializer
    public class DynamicAuthentication implements Parcelable {
        public static final Parcelable.Creator CREATOR = C48759NRt.A00(96);

        /* renamed from: id */
        @JsonProperty("id")
        public String f3804id = null;

        @JsonProperty("auth_type")
        public String authType = null;

        @JsonProperty(TraceFieldType.ErrorCode)
        public String errorCode = null;

        @JsonProperty("credential_id")
        public String credentialId = null;

        @JsonProperty("card_association")
        public String cardAssociation = null;

        @JsonProperty("card_last4")
        public String cardLastFour = null;

        @JsonProperty("card_association_image_url")
        public String cardAssociationImageUrl = null;

        @JsonProperty("card_expiry_month")
        public String expirationMonth = null;

        @JsonProperty("card_expiry_year")
        public String expirationYear = null;

        @JsonProperty("flow_step")
        public String flowStep = null;

        @JsonProperty("auth_currency")
        public String authCurrency = null;

        @JsonProperty("auth_amount")
        public String authAmount = null;

        @JsonProperty("descriptor_prefix")
        public String descriptorPrefix = null;

        @JsonProperty("dynamic_descriptor_resolution_status")
        public String dynamicDescriptorResolutionStatus = null;

        public DynamicAuthentication() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f3804id);
            parcel.writeString(this.authType);
            parcel.writeString(this.errorCode);
            parcel.writeString(this.credentialId);
            parcel.writeString(this.cardAssociation);
            parcel.writeString(this.cardAssociationImageUrl);
            parcel.writeString(this.cardLastFour);
            parcel.writeString(this.expirationMonth);
            parcel.writeString(this.expirationYear);
            parcel.writeString(this.flowStep);
            parcel.writeString(this.authCurrency);
            parcel.writeString(this.authAmount);
            parcel.writeString(this.descriptorPrefix);
            parcel.writeString(this.dynamicDescriptorResolutionStatus);
        }
    }

    @AutoGenJsonDeserializer
    public class OpenWebviewData implements Parcelable {
        public static final Parcelable.Creator CREATOR = C48759NRt.A00(97);

        @JsonProperty("data")
        public String params = null;

        @JsonProperty("redirect_url")
        public String webviewUrl = null;

        @JsonProperty("success_dismiss_url")
        public String successUrl = null;

        @JsonProperty("failure_dismiss_url")
        public String failUrl = null;

        @JsonProperty(TraceFieldType.HTTPMethod)
        public String httpMethod = null;

        public OpenWebviewData() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.params);
            parcel.writeString(this.webviewUrl);
            parcel.writeString(this.successUrl);
            parcel.writeString(this.failUrl);
            parcel.writeString(this.httpMethod);
        }
    }

    public SendPaymentMessageResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3803id);
        parcel.writeString(this.riskResult);
        parcel.writeString(this.verificationUrl);
        parcel.writeParcelable(this.mOpenWebviewData, i);
        parcel.writeParcelable(this.mDynamicAuthentication, i);
        parcel.writeParcelable(this.mPostTransactionScreenData, i);
    }
}
