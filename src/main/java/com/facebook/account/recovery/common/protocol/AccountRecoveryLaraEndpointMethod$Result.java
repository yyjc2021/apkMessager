package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class AccountRecoveryLaraEndpointMethod$Result implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(62);

    @JsonProperty("lara_decision")
    public String mLaraDecision = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mLaraDecision);
    }
}
