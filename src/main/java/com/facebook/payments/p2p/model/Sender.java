package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.C48759NRt;
import p000X.InterfaceC39491no;
import p000X.InterfaceC44529KyB;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = SenderDeserializer.class)
/* loaded from: classes9.dex */
public class Sender implements Parcelable, InterfaceC44529KyB, InterfaceC39491no {
    public static final Sender A00 = new Sender(ConstantsKt.CAMERA_ID_FRONT, "", false);
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(54);

    @JsonProperty("id")
    public String mId;

    @JsonProperty("is_messenger_user")
    public boolean mIsMessengerUser;

    @JsonProperty("name")
    public String mName;

    @JsonProperty("thumbnail_res")
    public int mThumbnailResId;

    public Sender(String str, String str2, boolean z) {
        this.mId = str;
        this.mName = str2;
        this.mIsMessengerUser = z;
        this.mThumbnailResId = 0;
        this.mId = str == null ? ConstantsKt.CAMERA_ID_FRONT : str;
        this.mName = str2 == null ? "" : str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44529KyB
    public int BJU() {
        return this.mThumbnailResId;
    }

    @Override // p000X.InterfaceC39491no
    public /* bridge */ /* synthetic */ void Ci1() {
        String str = this.mId;
        if (str == null) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        }
        this.mId = str;
        String str2 = this.mName;
        if (str2 == null) {
            str2 = "";
        }
        this.mName = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p000X.InterfaceC44529KyB
    public String getId() {
        return this.mId;
    }

    @Override // p000X.InterfaceC44529KyB
    public String getName() {
        return this.mName;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.mId);
        stringHelper.add("name", this.mName);
        stringHelper.add("is_messenger_user", this.mIsMessengerUser);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mIsMessengerUser ? 1 : 0);
        parcel.writeInt(this.mThumbnailResId);
    }

    public Sender() {
        this.mId = null;
        this.mName = null;
        this.mIsMessengerUser = false;
        this.mThumbnailResId = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
