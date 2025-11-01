package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class DeliveredReceiptParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(86);
    public long A00;
    public long A01;
    public ThreadKey A02;
    public UserKey A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03.A04());
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
    }
}
