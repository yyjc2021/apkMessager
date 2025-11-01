package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
@JsonDeserialize(using = FacebookUserCoverPhotoDeserializer.class)
/* loaded from: classes10.dex */
public class FacebookUserCoverPhoto implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(97);

    @JsonProperty("cover_id")
    public long coverID = -1;

    @JsonProperty(Property.SYMBOL_Z_ORDER_SOURCE)
    public String source = null;

    @JsonProperty("offset_x")
    public float offsetX = Float.NaN;

    @JsonProperty("offset_y")
    public float offsetY = Float.NaN;

    public FacebookUserCoverPhoto() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.coverID);
        parcel.writeString(this.source);
        parcel.writeFloat(this.offsetX);
        parcel.writeFloat(this.offsetY);
    }
}
