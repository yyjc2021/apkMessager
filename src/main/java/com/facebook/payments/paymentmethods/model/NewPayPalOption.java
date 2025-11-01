package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NewPayPalOption extends NewPaymentOption {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(17);
    public String A02 = null;
    public String A01 = null;
    public String A00 = null;

    public NewPayPalOption() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
