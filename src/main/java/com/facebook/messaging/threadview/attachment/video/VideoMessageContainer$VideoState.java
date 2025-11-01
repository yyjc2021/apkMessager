package com.facebook.messaging.threadview.attachment.video;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class VideoMessageContainer$VideoState implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(76);
    public int A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
