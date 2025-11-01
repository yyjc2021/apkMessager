package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class NewNetBankingOption extends NewPaymentOption {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(16);
    public ImmutableList A00;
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
        parcel.writeList(this.A00);
    }
}
