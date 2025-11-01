package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutCustomOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(64);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeList(this.A00);
        parcel.writeString(this.A02);
    }
}
