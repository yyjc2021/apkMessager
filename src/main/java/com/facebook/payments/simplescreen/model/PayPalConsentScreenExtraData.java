package com.facebook.payments.simplescreen.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class PayPalConsentScreenExtraData implements SimpleScreenExtraData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(49);
    public PayPalBillingAgreement A00;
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
