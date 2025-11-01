package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.L85;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PreviouslyAuthenticatedNonceFacebookCredentialsDeserializer.class)
/* loaded from: classes9.dex */
public class PreviouslyAuthenticatedNonceFacebookCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(23);

    @JsonProperty("nonce")
    public String mNonce;

    @JsonProperty("time")
    public int mTime;

    @JsonProperty("id")
    public String mUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mNonce);
        parcel.writeString(this.mUserId);
        parcel.writeInt(this.mTime);
    }
}
