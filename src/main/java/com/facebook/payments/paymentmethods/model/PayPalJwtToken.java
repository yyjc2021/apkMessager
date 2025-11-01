package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$drawable.C01892;
import p000X.C44888LAh;
import p000X.ML4;

/* loaded from: classes9.dex */
public final class PayPalJwtToken implements PaymentMethod {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(20);
    public String A00;

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return resources.getString(2132030291);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return context.getDrawable(C01892.rectangular_paypal);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
