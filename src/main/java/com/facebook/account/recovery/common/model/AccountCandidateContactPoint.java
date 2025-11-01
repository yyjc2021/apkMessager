package com.facebook.account.recovery.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AccountCandidateContactPointDeserializer.class)
/* loaded from: classes9.dex */
public class AccountCandidateContactPoint implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(56);

    /* renamed from: id */
    @JsonProperty("id")
    public String f3497id = null;

    @JsonProperty("display")
    public String displayContactInfo = null;

    @JsonProperty("type")
    public String contactType = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3497id);
        parcel.writeString(this.displayContactInfo);
        parcel.writeString(this.contactType);
    }
}
