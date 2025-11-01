package com.facebook.graphql.executor.cachekey;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C51270Op4;

@AutoGenJsonDeserializer
@JsonDeserialize(using = JsonPathValueDeserializer.class)
/* loaded from: classes4.dex */
public class JsonPathValue implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(92);

    @JsonProperty("value")
    public String mValue;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.mValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mValue);
    }
}
