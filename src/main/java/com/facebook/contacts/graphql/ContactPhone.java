package com.facebook.contacts.graphql;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC10760Rg;
import p000X.C51270Op4;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = ContactPhoneDeserializer.class)
@JsonSerialize(using = ContactPhoneSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class ContactPhone implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(34);

    @JsonProperty("id")
    public String mId = null;

    @JsonProperty("label")
    public String mLabel = null;

    @JsonProperty("displayNumber")
    public String mDisplayNumber = null;

    @JsonProperty("universalNumber")
    public String mUniversalNumber = null;

    @JsonProperty("isVerified")
    public boolean mIsVerified = false;

    public ContactPhone() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return AbstractC10760Rg.A18("ContactPhone<", this.mId, ":", this.mLabel, "> ", this.mUniversalNumber, " (", this.mDisplayNumber, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mLabel);
        parcel.writeString(this.mDisplayNumber);
        parcel.writeString(this.mUniversalNumber);
        parcel.writeInt(this.mIsVerified ? 1 : 0);
    }
}
