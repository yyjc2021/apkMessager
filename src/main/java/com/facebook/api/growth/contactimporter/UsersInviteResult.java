package com.facebook.api.growth.contactimporter;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.L85;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class UsersInviteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(0);

    @JsonProperty("email")
    public String email = null;

    @JsonProperty("invite_status")
    public String inviteStatus = null;

    @JsonProperty("normalized_id")
    public String normalizedId = null;

    @JsonProperty("uid")
    public long userId = -1;

    public UsersInviteResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.email);
        parcel.writeString(this.inviteStatus);
        parcel.writeString(this.normalizedId);
        parcel.writeLong(this.userId);
    }
}
