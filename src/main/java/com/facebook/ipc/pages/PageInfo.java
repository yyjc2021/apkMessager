package com.facebook.ipc.pages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes8.dex */
public final class PageInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(0);

    @JsonProperty("page_id")
    public long pageId = 0;

    @JsonProperty("name")
    public String pageName = null;

    @JsonProperty("access_token")
    public String accessToken = null;

    @JsonProperty("square_pic_url")
    public String squareProfilePicUrl = null;

    @JsonProperty("page_url")
    public String pageUrl = null;

    public PageInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.pageId);
        parcel.writeString(this.pageName);
        parcel.writeString(this.accessToken);
        parcel.writeString(this.squareProfilePicUrl);
        parcel.writeString(this.pageUrl);
    }
}
