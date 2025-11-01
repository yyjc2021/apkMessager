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
@JsonDeserialize(using = NeoUserStatusTagDeserializer.class)
@JsonSerialize(using = NeoUserStatusTagSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes5.dex */
public class NeoUserStatusTag implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(72);

    @JsonProperty("emoji")
    public String emoji;

    /* renamed from: id */
    @JsonProperty("id")
    public String f3829id;

    public NeoUserStatusTag(String str, String str2) {
        this.f3829id = str;
        this.emoji = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NeoUserStatusTag) {
                NeoUserStatusTag neoUserStatusTag = (NeoUserStatusTag) obj;
                if (!Objects.equal(this.f3829id, neoUserStatusTag.f3829id) || !Objects.equal(this.emoji, neoUserStatusTag.emoji)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.f3829id, this.emoji);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3829id);
        parcel.writeString(this.emoji);
    }

    public NeoUserStatusTag() {
        this.f3829id = "";
        this.emoji = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
