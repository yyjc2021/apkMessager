package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C51T;
import p000X.L8J;
import p000X.ML5;

/* loaded from: classes9.dex */
public final class CheckoutConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(62);
    public CheckoutContentConfiguration A00;
    public CheckoutPaymentInfo A01;
    public ML5 A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        C51T.A0F(parcel, this.A02);
        parcel.writeParcelable(this.A00, i);
    }
}
