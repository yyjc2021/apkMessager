package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = FacebookUserDeserializer.class)
@Deprecated
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class FacebookUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54143QqF(96);

    @JsonProperty("uid")
    public long mUserId = -1;

    @JsonProperty("first_name")
    public String mFirstName = null;

    @JsonProperty("last_name")
    public String mLastName = null;

    @JsonProperty("name")
    public String mDisplayName = null;

    @JsonProperty("pic_square")
    public String mImageUrl = null;

    @JsonProperty("pic_cover")
    public FacebookUserCoverPhoto mCoverPhoto = null;

    public FacebookUser() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper((Class) getClass());
        stringHelper.add("display name", this.mDisplayName);
        stringHelper.add("uid", this.mUserId);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mUserId);
        parcel.writeString(this.mFirstName);
        parcel.writeString(this.mLastName);
        parcel.writeString(this.mDisplayName);
        parcel.writeString(this.mImageUrl);
        parcel.writeParcelable(this.mCoverPhoto, i);
    }
}
