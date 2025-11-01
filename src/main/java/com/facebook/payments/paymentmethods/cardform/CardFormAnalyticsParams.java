package com.facebook.payments.paymentmethods.cardform;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C44888LAh;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CardFormAnalyticsParamsDeserializer.class)
/* loaded from: classes9.dex */
public final class CardFormAnalyticsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(1);

    @Deprecated
    public String A00;

    @JsonProperty("payments_flow_step")
    public PaymentsFlowStep paymentsFlowStep;

    @JsonProperty("payments_logging_session_data")
    public PaymentsLoggingSessionData paymentsLoggingSessionData;

    @JsonIgnore
    public CardFormAnalyticsParams() {
        this.A00 = "";
        this.paymentsLoggingSessionData = null;
        this.paymentsFlowStep = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CardFormAnalyticsParams(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, String str) {
        this.A00 = str;
        this.paymentsLoggingSessionData = paymentsLoggingSessionData;
        this.paymentsFlowStep = paymentsFlowStep;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeParcelable(this.paymentsLoggingSessionData, i);
        C51T.A0F(parcel, this.paymentsFlowStep);
    }
}
