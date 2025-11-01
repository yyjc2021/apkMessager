package com.facebook.payments.auth.pin.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FbpayPin implements Parcelable {
    public static final FbpayPin A01 = new FbpayPin();
    public static final Parcelable.Creator CREATOR = L8J.A00(48);
    public String A00 = null;

    public FbpayPin() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
