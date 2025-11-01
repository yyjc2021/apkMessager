package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import p000X.C0CV;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = AlohaProxyUserDeserializer.class)
@JsonSerialize(using = AlohaProxyUserSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class AlohaProxyUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(67);

    @JsonProperty("alohaUserName")
    public String alohaUserName;

    @JsonProperty("fbId")
    public String fbId;

    public AlohaProxyUser(String str, String str2) {
        this.fbId = str;
        this.alohaUserName = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                AlohaProxyUser alohaProxyUser = (AlohaProxyUser) obj;
                if (!Objects.equal(this.fbId, alohaProxyUser.fbId) || !Objects.equal(this.alohaUserName, alohaProxyUser.alohaUserName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.fbId, this.alohaUserName);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("fbId", this.fbId);
        stringHelper.add("alohaUserName", this.alohaUserName);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.fbId);
        parcel.writeString(this.alohaUserName);
    }

    public AlohaProxyUser() {
        this.fbId = "";
        this.alohaUserName = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
