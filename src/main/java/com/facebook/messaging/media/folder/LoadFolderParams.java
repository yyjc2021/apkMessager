package com.facebook.messaging.media.folder;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class LoadFolderParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(91);
    public boolean A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
