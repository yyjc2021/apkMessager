package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class FetchMoreRecentMessagesParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(99);
    public int A00;
    public long A01;
    public ThreadKey A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(FetchMoreRecentMessagesParams.class);
        stringHelper.add("threadKey", this.A02);
        stringHelper.add("messageTimeMs", this.A01);
        stringHelper.add("messageId", this.A03);
        stringHelper.add("messageOfflineThreadingId", this.A04);
        stringHelper.add("maxToFetch", this.A00);
        stringHelper.add("isLoadingMoreMessagesContext", this.A05);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
