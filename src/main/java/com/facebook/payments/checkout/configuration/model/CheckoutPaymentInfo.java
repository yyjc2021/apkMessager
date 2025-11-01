package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.model.PaymentItemType;
import p000X.AbstractC44814L6t;
import p000X.C2L6;
import p000X.C51T;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutPaymentInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(73);
    public PaymentItemType A00;
    public C2L6 A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(AbstractC44814L6t.A0r(this.A01));
    }
}
