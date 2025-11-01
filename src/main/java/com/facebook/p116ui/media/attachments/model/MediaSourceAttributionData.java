package com.facebook.p116ui.media.attachments.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class MediaSourceAttributionData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(60);
    public Uri A00;
    public Uri A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
    }
}
