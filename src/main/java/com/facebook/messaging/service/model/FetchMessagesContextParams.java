package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class FetchMessagesContextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(95);
    public int A00;
    public int A01;
    public long A02;
    public ThreadKey A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("threadKey", this.A03);
        stringHelper.add("messageId", this.A04);
        stringHelper.add("maxToFetchBefore", this.A01);
        stringHelper.add("maxToFetchAfter", this.A00);
        stringHelper.add("timestampOfMessageToFetch", this.A02);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
    }
}
