package com.facebook.payments.paymentmethods.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class AltpayPaymentOption extends NewPaymentOption {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(9);
    public Uri A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
