package com.facebook.account.simplerecovery.flashcall.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FlashCallCliFilterDeserializer.class)
/* loaded from: classes9.dex */
public class FlashCallCliFilter implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(78);

    @JsonProperty("cli_filter")
    public String mCliFilter = "";

    @JsonProperty("encrypted_phone_number")
    public String mEncryptedPhoneNumber = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCliFilter);
        parcel.writeString(this.mEncryptedPhoneNumber);
    }
}
