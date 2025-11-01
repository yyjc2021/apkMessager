package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AccountRecoveryLoginHelpNotifMethodResultDeserializer.class)
/* loaded from: classes9.dex */
public class AccountRecoveryLoginHelpNotifMethodResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(63);

    @JsonProperty("eligible")
    public boolean mEligible = false;

    @JsonProperty("account_id")
    public String mAccountId = "";

    @JsonProperty("name")
    public String mName = "";

    @JsonProperty("profile_pic_uri")
    public String mProfilePicUri = "";

    @JsonProperty("cp")
    public String mContactpoint = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mEligible ? 1 : 0);
        parcel.writeString(this.mAccountId);
        parcel.writeString(this.mName);
        parcel.writeString(this.mProfilePicUri);
        parcel.writeString(this.mContactpoint);
    }
}
