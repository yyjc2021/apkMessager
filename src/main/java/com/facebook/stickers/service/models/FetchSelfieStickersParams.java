package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C2N6;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class FetchSelfieStickersParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(12);
    public boolean A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof FetchSelfieStickersParams) && this.A00 == ((FetchSelfieStickersParams) obj).A00);
    }

    public int hashCode() {
        return C2N6.A05(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
