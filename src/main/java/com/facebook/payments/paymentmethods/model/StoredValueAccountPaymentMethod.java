package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import p000X.C44888LAh;
import p000X.ML4;

/* loaded from: classes9.dex */
public final class StoredValueAccountPaymentMethod implements PaymentMethodWithBalance {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(23);
    public CurrencyAmount A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethodWithBalance
    public CurrencyAmount Ab3() {
        return this.A00;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return resources.getString(2132033573, this.A03, this.A01);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, 0);
    }
}
