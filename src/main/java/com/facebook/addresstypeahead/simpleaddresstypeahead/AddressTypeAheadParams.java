package com.facebook.addresstypeahead.simpleaddresstypeahead;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class AddressTypeAheadParams implements Parcelable {
    public static AddressTypeAheadParams A02;
    public static final Parcelable.Creator CREATOR;
    public Bundle A00;
    public String A01;

    static {
        AddressTypeAheadParams addressTypeAheadParams = new AddressTypeAheadParams();
        addressTypeAheadParams.A01 = null;
        addressTypeAheadParams.A00 = null;
        A02 = addressTypeAheadParams;
        CREATOR = C48760NRu.A00(86);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeBundle(this.A00);
    }
}
