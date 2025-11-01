package com.facebook.messaging.media.upload.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class EncryptedPhotoUploadResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(2);
    public Uri A00;
    public Integer A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public byte[] A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeString(this.A00.toString());
        parcel.writeString(1 - this.A01.intValue() != 0 ? "Success" : "Failure");
        parcel.writeString(this.A03);
        parcel.writeValue(this.A06);
        parcel.writeString(this.A04);
        parcel.writeValue(this.A02);
    }
}
