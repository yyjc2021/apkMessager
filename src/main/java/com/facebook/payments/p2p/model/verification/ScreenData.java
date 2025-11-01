package com.facebook.payments.p2p.model.verification;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ScreenDataDeserializer.class)
/* loaded from: classes9.dex */
public class ScreenData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(56);

    @JsonProperty("intro_reason")
    public String mIntroReason = null;

    @JsonProperty("first_name")
    public String mFirstName = null;

    @JsonProperty("last_name")
    public String mLastName = null;

    @JsonProperty("sender_short_name")
    public String mSenderShortName = null;

    @JsonProperty("card_issuer")
    public String mCardIssuer = null;

    @JsonProperty("card_last_four")
    public String mCardLastFour = null;

    @JsonProperty("error_message")
    public String mErrorMessage = null;

    @JsonProperty("dob_year")
    public int mDobYear = 0;

    @JsonProperty("dob_month")
    public int mDobMonth = 0;

    @JsonProperty("dob_day")
    public int mDobDay = 0;

    @JsonProperty("is_sender")
    public boolean mIsSender = false;

    @JsonProperty("previous_attempt_failed")
    public boolean mPreviousAttemptFailed = false;

    @JsonProperty("has_thrown_exception")
    public boolean mHasThrownException = false;

    @JsonProperty("verification_succeeded")
    public boolean mVerificationSucceeded = false;

    public ScreenData() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("intro_reason", this.mIntroReason);
        stringHelper.add("first_name", this.mFirstName);
        stringHelper.add("last_name", this.mLastName);
        stringHelper.add("sender_short_name", this.mSenderShortName);
        stringHelper.add("card_issuer", this.mCardIssuer);
        stringHelper.add("card_last_four", this.mCardLastFour);
        stringHelper.add("error_message", this.mErrorMessage);
        stringHelper.add("dob_year", this.mDobYear);
        stringHelper.add("dob_month", this.mDobMonth);
        stringHelper.add("dob_day", this.mDobDay);
        stringHelper.add("is_sender", this.mIsSender);
        stringHelper.add("previous_attempt_failed", this.mPreviousAttemptFailed);
        stringHelper.add("has_thrown_exception", this.mHasThrownException);
        stringHelper.add("verification_succeeded", this.mVerificationSucceeded);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mIntroReason);
        parcel.writeString(this.mFirstName);
        parcel.writeString(this.mLastName);
        parcel.writeString(this.mSenderShortName);
        parcel.writeString(this.mCardIssuer);
        parcel.writeString(this.mCardLastFour);
        parcel.writeString(this.mErrorMessage);
        parcel.writeInt(this.mDobYear);
        parcel.writeInt(this.mDobMonth);
        parcel.writeInt(this.mDobDay);
        parcel.writeInt(this.mIsSender ? 1 : 0);
        parcel.writeInt(this.mPreviousAttemptFailed ? 1 : 0);
        parcel.writeInt(this.mHasThrownException ? 1 : 0);
        parcel.writeInt(this.mVerificationSucceeded ? 1 : 0);
    }
}
