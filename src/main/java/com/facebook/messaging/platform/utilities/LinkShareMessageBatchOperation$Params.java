package com.facebook.messaging.platform.utilities;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareItem;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class LinkShareMessageBatchOperation$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(12);
    public ShareItem A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
