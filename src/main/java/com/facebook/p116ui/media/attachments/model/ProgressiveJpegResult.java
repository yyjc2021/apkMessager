package com.facebook.p116ui.media.attachments.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class ProgressiveJpegResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(62);
    public int A00;
    public int A01;
    public Uri A02;
    public Uri A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
