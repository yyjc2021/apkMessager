package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

@Deprecated
/* loaded from: classes9.dex */
public final class CheckoutEntity implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(65);
    public PaymentParticipant A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
