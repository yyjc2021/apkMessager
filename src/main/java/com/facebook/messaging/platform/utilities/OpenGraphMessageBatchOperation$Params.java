package com.facebook.messaging.platform.utilities;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareItem;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class OpenGraphMessageBatchOperation$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(13);
    public Bundle A00;
    public ShareItem A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeBundle(this.A00);
        parcel.writeString(this.A02);
    }
}
