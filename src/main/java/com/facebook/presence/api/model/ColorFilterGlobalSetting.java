package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class ColorFilterGlobalSetting extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(94);
    public int A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
    }
}
