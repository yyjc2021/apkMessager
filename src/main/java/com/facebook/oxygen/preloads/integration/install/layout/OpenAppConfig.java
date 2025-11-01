package com.facebook.oxygen.preloads.integration.install.layout;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L8J;

/* loaded from: classes6.dex */
public final class OpenAppConfig extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(26);
    public int A00;
    public long A01;
    public long A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
    }
}
