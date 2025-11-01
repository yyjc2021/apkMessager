package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class InvoiceConfirmationCreationConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(57);
    public CurrencyAmount A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
