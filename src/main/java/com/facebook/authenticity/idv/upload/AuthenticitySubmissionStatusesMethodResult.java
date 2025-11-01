package com.facebook.authenticity.idv.upload;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C24750yX;
import p000X.L85;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AuthenticitySubmissionStatusesMethodResultDeserializer.class)
/* loaded from: classes9.dex */
public final class AuthenticitySubmissionStatusesMethodResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(48);

    @JsonProperty("status")
    public String status = null;

    @JsonProperty("message")
    public String message = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(this.status);
        parcel.writeValue(this.message);
    }
}
