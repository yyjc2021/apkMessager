package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC10760Rg;
import p000X.C54143QqF;
import p000X.InterfaceC39491no;

@AutoGenJsonSerializer
@JsonDeserialize(using = FacebookProfileDeserializer.class)
@JsonSerialize(using = FacebookProfileSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class FacebookProfile implements Parcelable, InterfaceC39491no {
    public static final Parcelable.Creator CREATOR = new C54143QqF(95);
    public int A00;
    public final String A01;
    public final String A02;

    @JsonProperty("name")
    public final String mDisplayName;

    @JsonProperty("id")
    public final long mId;

    @JsonProperty("pic_square")
    public final String mImageUrl;

    @JsonProperty("type")
    public String mTypeString;

    public FacebookProfile(Parcel parcel) {
        this.mId = parcel.readLong();
        this.mDisplayName = parcel.readString();
        this.mImageUrl = parcel.readString();
        this.A00 = parcel.readInt();
        this.A01 = parcel.readString();
        this.A02 = parcel.readString();
    }

    @Override // p000X.InterfaceC39491no
    public /* bridge */ /* synthetic */ void Ci1() {
        int i;
        String str = this.mTypeString;
        if (str != null) {
            if (str.equals("page")) {
                i = 1;
            } else if (str.equals("group")) {
                i = 3;
            } else if (str.equals("event")) {
                i = 4;
            }
            this.A00 = i;
        }
        this.mTypeString = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FacebookProfile) && this.mId == ((FacebookProfile) obj).mId;
    }

    public int hashCode() {
        return (int) this.mId;
    }

    public String toString() {
        return AbstractC10760Rg.A11("FacebookProfile(", this.mDisplayName, " (id=", "))", this.mId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mId);
        parcel.writeString(this.mDisplayName);
        parcel.writeString(this.mImageUrl);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }

    public FacebookProfile() {
        this.mId = -1L;
        this.mDisplayName = null;
        this.mImageUrl = null;
        this.A00 = 0;
        this.A01 = null;
        this.A02 = null;
    }
}
