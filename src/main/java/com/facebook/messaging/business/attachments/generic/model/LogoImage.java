package com.facebook.messaging.business.attachments.generic.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class LogoImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(57);
    public int A00;
    public int A01;
    public Uri A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
