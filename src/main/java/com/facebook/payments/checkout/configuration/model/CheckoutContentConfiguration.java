package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutContentConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(63);
    public CheckoutConfigPrice A00;
    public CheckoutEntity A01;
    public CheckoutPayActionContent A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A04);
        parcel.writeList(this.A03);
        parcel.writeList(this.A05);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A00, i);
    }
}
