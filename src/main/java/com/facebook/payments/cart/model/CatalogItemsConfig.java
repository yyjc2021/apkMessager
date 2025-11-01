package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CatalogItemsConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(55);
    public boolean A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
