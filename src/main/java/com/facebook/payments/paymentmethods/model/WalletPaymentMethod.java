package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import com.facebook.payments.currency.CurrencyAmount;
import p000X.ML4;

/* loaded from: classes9.dex */
public final class WalletPaymentMethod implements PaymentMethodWithBalance {
    public StoredValueAccountPaymentMethod A00;
    public String A01;

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethodWithBalance
    public CurrencyAmount Ab3() {
        return this.A00.A00;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return this.A01;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.A00.describeContents();
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.A00.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, 0);
        parcel.writeString(this.A01);
    }
}
