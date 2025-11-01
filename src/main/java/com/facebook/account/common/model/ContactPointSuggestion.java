package com.facebook.account.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.C24750yX;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

@JsonFilter("sourceFilter")
@AutoGenJsonDeserializer
@JsonDeserialize(using = ContactPointSuggestionDeserializer.class)
/* loaded from: classes9.dex */
public final class ContactPointSuggestion implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(51);

    @JsonProperty("type")
    public String contactPointTypeString = null;

    @JsonProperty("value")
    public String contactPoint = null;

    @JsonProperty(Property.SYMBOL_Z_ORDER_SOURCE)
    public String source = null;

    public ContactPointSuggestion() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.contactPointTypeString);
        parcel.writeString(this.contactPoint);
        parcel.writeString(this.source);
    }
}
