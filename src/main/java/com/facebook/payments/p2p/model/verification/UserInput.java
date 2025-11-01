package com.facebook.payments.p2p.model.verification;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

@AutoGenJsonSerializer
@JsonDeserialize(using = UserInputDeserializer.class)
@JsonSerialize(using = UserInputSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class UserInput implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(57);

    @JsonProperty("card_first_six")
    public String mCardFirstSix;

    @JsonProperty("dob_day")
    public String mDobDay;

    @JsonProperty("dob_month")
    public String mDobMonth;

    @JsonProperty("dob_year")
    public String mDobYear;

    @JsonProperty("first_name")
    public String mFirstName;

    @JsonProperty("last_name")
    public String mLastName;

    @JsonProperty("ssn_last_four")
    public String mSsnLastFour;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("first_name", this.mFirstName);
        stringHelper.add("last_name", this.mLastName);
        stringHelper.add("card_first_six", this.mCardFirstSix);
        stringHelper.add("dob_year", this.mDobYear);
        stringHelper.add("dob_month", this.mDobMonth);
        stringHelper.add("dob_day", this.mDobDay);
        return AbstractC44813L6s.A0e(stringHelper, this.mSsnLastFour, "ssn_last_four");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mFirstName);
        parcel.writeString(this.mLastName);
        parcel.writeString(this.mCardFirstSix);
        parcel.writeString(this.mDobYear);
        parcel.writeString(this.mDobMonth);
        parcel.writeString(this.mDobDay);
        parcel.writeString(this.mSsnLastFour);
    }
}
