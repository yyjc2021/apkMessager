package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class SimpleCartScreenConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(60);
    public int A00;
    public Parcelable A01;
    public CatalogItemsConfig A02;
    public CustomItemsConfig A03;
    public InvoiceConfirmationCreationConfig A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A01, i);
    }
}
