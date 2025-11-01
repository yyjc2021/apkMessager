package com.facebook.messaging.media.folder;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class LocalMediaFolderResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(92);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeTypedList(this.A00);
    }
}
