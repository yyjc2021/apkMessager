package com.facebook.messaging.media.download.params.response;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC33147Fkk;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class DownloadedMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(89);
    public final Uri A00;
    public final Integer A01;

    public DownloadedMedia(Uri uri, Integer num) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = uri;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(AbstractC33147Fkk.A00(this.A01));
        parcel.writeParcelable(this.A00, i);
    }
}
