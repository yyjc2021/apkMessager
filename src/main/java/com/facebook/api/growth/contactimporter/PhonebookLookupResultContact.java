package com.facebook.api.growth.contactimporter;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes9.dex */
public class PhonebookLookupResultContact implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(99);

    @JsonProperty("name")
    public String name = null;

    @JsonProperty("record_id")
    public long recordId = -1;

    @JsonProperty("email")
    public String email = null;

    @JsonProperty("cell")
    public String phone = null;

    @JsonProperty("uid")
    public long userId = -1;

    @JsonProperty("is_friend")
    public boolean isFriend = false;

    @JsonProperty("pic_square_with_logo")
    public String profilePic = null;

    @JsonProperty("ordinal")
    public long ordinal = 0;

    @JsonProperty("native_name")
    public String nativeName = null;

    @JsonProperty("mutual_friends")
    public int mutualFriends = 0;

    public PhonebookLookupResultContact() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeLong(this.recordId);
        parcel.writeString(this.email);
        parcel.writeString(this.phone);
        parcel.writeLong(this.userId);
        parcel.writeByte(this.isFriend ? (byte) 1 : (byte) 0);
        parcel.writeString(this.profilePic);
        parcel.writeLong(this.ordinal);
        parcel.writeString(this.nativeName);
        parcel.writeInt(this.mutualFriends);
    }
}
