package com.facebookpay.paypal.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class LinkableTextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(23);
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A03);
    }
}
