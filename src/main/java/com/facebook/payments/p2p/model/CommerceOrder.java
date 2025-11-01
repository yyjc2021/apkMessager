package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CommerceOrderDeserializer.class)
/* loaded from: classes9.dex */
public class CommerceOrder implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(44);

    @JsonProperty("id")
    public String mId = null;

    @JsonProperty("name")
    public String mName = null;

    @JsonProperty("description")
    public String mDescription = null;

    @JsonProperty("seller_info")
    public String mSellerInfo = null;

    @JsonProperty("image_url")
    public String mImageUrl = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.mId);
        stringHelper.add("name", this.mName);
        stringHelper.add("description", this.mDescription);
        stringHelper.add("sellerInfo", this.mSellerInfo);
        return AbstractC44813L6s.A0e(stringHelper, this.mImageUrl, "imageUrl");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mName);
        parcel.writeString(this.mDescription);
        parcel.writeString(this.mSellerInfo);
        parcel.writeString(this.mImageUrl);
    }
}
