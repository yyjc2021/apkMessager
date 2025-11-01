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
@JsonDeserialize(using = NeoUserStatusSettingDeserializer.class)
@JsonSerialize(using = NeoUserStatusSettingSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes5.dex */
public class NeoUserStatusSetting implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(71);

    @JsonProperty("expirationTime")
    public int expirationTime;

    @JsonProperty("neoUserStatusTag")
    public NeoUserStatusTag neoUserStatusTag;

    @JsonProperty("updateTime")
    public int updateTime;

    public NeoUserStatusSetting(NeoUserStatusTag neoUserStatusTag, int i, int i2) {
        this.neoUserStatusTag = neoUserStatusTag;
        this.expirationTime = i;
        this.updateTime = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NeoUserStatusSetting) {
                NeoUserStatusSetting neoUserStatusSetting = (NeoUserStatusSetting) obj;
                if (!Objects.equal(this.neoUserStatusTag, neoUserStatusSetting.neoUserStatusTag) || !Objects.equal(Integer.valueOf(this.expirationTime), Integer.valueOf(neoUserStatusSetting.expirationTime)) || !Objects.equal(Integer.valueOf(this.updateTime), Integer.valueOf(neoUserStatusSetting.updateTime))) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A01(this.neoUserStatusTag, Integer.valueOf(this.expirationTime), Integer.valueOf(this.updateTime));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.neoUserStatusTag, i);
        parcel.writeInt(this.expirationTime);
        parcel.writeInt(this.updateTime);
    }

    public NeoUserStatusSetting() {
        this.neoUserStatusTag = new NeoUserStatusTag(null, null);
        this.expirationTime = 0;
        this.updateTime = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
