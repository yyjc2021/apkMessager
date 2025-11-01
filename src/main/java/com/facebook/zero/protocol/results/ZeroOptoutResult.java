package com.facebook.zero.protocol.results;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ZeroOptoutResultDeserializer.class)
/* loaded from: classes8.dex */
public class ZeroOptoutResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48761NRv(1);

    @JsonProperty("status")
    public String mStatus = null;

    public ZeroOptoutResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mStatus);
    }
}
