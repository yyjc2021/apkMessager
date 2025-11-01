package com.facebook.secure.file;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC16970jQ;
import p000X.C24750yX;
import p000X.C271217v;

/* loaded from: classes.dex */
public final class FileLocationScopeParcelable extends AbstractC16970jQ implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271217v(5);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
