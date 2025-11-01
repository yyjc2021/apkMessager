package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Objects;
import p000X.C0CV;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = AlohaUserDeserializer.class)
@JsonSerialize(using = AlohaUserSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class AlohaUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(68);

    @JsonProperty("fbId")
    public String fbId;

    @JsonProperty("name")
    public Name name;

    public AlohaUser(Name name, String str) {
        this.fbId = str;
        this.name = name;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                AlohaUser alohaUser = (AlohaUser) obj;
                if (!Objects.equal(this.fbId, alohaUser.fbId) || !Objects.equal(this.name, alohaUser.name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.fbId, this.name);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.fbId);
        parcel.writeParcelable(this.name, i);
    }

    public AlohaUser() {
        this.fbId = "";
        this.name = new Name(null, null, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
